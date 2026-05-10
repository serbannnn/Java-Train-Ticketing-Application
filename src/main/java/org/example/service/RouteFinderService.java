package org.example.service;

import org.example.model.Schedule;
import org.example.model.ScheduleStop;
import org.example.model.TicketPart;
import org.example.repository.ScheduleRepository;

import java.time.LocalTime;
import java.util.*;

public class RouteFinderService {

    private final ScheduleRepository scheduleRepository;
    private static final int MAX_TRANSFERS = 2;

    public RouteFinderService(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    public List<List<TicketPart>> findRoutes(String fromStationId, String toStationId) {
        List<List<TicketPart>> routes = new ArrayList<>();
        List<Schedule> schedules = scheduleRepository.findAll();

        Queue<SearchState> queue = new LinkedList<>();
        queue.add(new SearchState(fromStationId, LocalTime.MIN, new ArrayList<>(), new HashSet<>()));

        while (!queue.isEmpty()) {
            SearchState current = queue.poll();

            if (current.parts.size() > MAX_TRANSFERS) {
                continue;
            }

            for (Schedule schedule : schedules) {
                if (current.usedScheduleIds.contains(schedule.getId())) {
                    continue;
                }

                int fromIndex = schedule.getStopIndex(current.stationId);

                if (fromIndex < 0) {
                    continue;
                }

                ScheduleStop fromStop = schedule.getStops().get(fromIndex);

                if (fromStop.getDepartureTime() == null) {
                    continue;
                }

                if (fromStop.getDepartureTime().isBefore(current.arrivalTime)) {
                    continue;
                }

                for (int i = fromIndex + 1; i < schedule.getStops().size(); i++) {
                    ScheduleStop toStop = schedule.getStops().get(i);

                    LocalTime arrivalTime = toStop.getArrivalTime();

                    if (arrivalTime == null) {
                        continue;
                    }

                    TicketPart part = new TicketPart(
                            schedule.getId(),
                            fromStop.getStationId(),
                            toStop.getStationId(),
                            fromStop.getDepartureTime(),
                            arrivalTime
                    );

                    List<TicketPart> newPath = new ArrayList<>(current.parts);
                    newPath.add(part);

                    if (toStop.getStationId().equals(toStationId)) {
                        routes.add(newPath);
                    } else if (current.parts.size() < MAX_TRANSFERS) {
                        Set<String> newUsedScheduleIds = new HashSet<>(current.usedScheduleIds);
                        newUsedScheduleIds.add(schedule.getId());

                        queue.add(new SearchState(
                                toStop.getStationId(),
                                arrivalTime,
                                newPath,
                                newUsedScheduleIds
                        ));
                    }
                }
            }
        }

        routes.sort((a, b) -> {
            if (a.size() != b.size()) {
                return Integer.compare(a.size(), b.size());
            }

            LocalTime endA = a.get(a.size() - 1).getArrivalTime();
            LocalTime endB = b.get(b.size() - 1).getArrivalTime();

            return endA.compareTo(endB);
        });

        return routes;
    }

    private static class SearchState {
        private final String stationId;
        private final LocalTime arrivalTime;
        private final List<TicketPart> parts;
        private final Set<String> usedScheduleIds;

        public SearchState(String stationId,
                           LocalTime arrivalTime,
                           List<TicketPart> parts,
                           Set<String> usedScheduleIds) {
            this.stationId = stationId;
            this.arrivalTime = arrivalTime;
            this.parts = parts;
            this.usedScheduleIds = usedScheduleIds;
        }
    }
}