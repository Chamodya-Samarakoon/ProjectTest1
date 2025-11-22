package com.example.HighwayBusManagementSystem.Service.Impl;

import com.example.HighwayBusManagementSystem.Model.*;
import com.example.HighwayBusManagementSystem.Repository.*;
import org.springframework.stereotype.Service;
import com.example.HighwayBusManagementSystem.Service.PublicUserService;
import java.util.List;

@Service
public class PublicUserServiceImpl implements PublicUserService {

    private final AnnouncementRepository announcementRepository;
    private final ScheduleRepository scheduleRepository;
    private final RouteRepository routeRepository;
    private final TicketPriceRepository ticketPriceRepository;

    public PublicUserServiceImpl(AnnouncementRepository announcementRepository,
                                 ScheduleRepository scheduleRepository,
                                 RouteRepository routeRepository,
                                 TicketPriceRepository ticketPriceRepository) {
        this.announcementRepository = announcementRepository;
        this.scheduleRepository = scheduleRepository;
        this.routeRepository = routeRepository;
        this.ticketPriceRepository = ticketPriceRepository;
    }

    @Override
    public List<Announcement> viewAnnouncements() {
        return announcementRepository.findAll();
    }

    @Override
    public List<Schedule> viewSchedules() {
        return scheduleRepository.findAll();
    }

    @Override
    public List<Route> viewRoutes() {
        return routeRepository.findAll();
    }

    @Override
    public List<TicketPrice> viewTicketPrices() {
        return ticketPriceRepository.findAll();
    }
}
