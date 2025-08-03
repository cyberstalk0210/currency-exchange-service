package com.example.currentexchange.controller;

import com.example.currentexchange.service.DynamicSchedulerService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/scheduler")
@RequiredArgsConstructor
public class SchedulerController {

    private final DynamicSchedulerService schedulerService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/start")
    public String start(@RequestParam String cron) {
        schedulerService.startScheduler(cron);
        return "✅ Scheduler started with cron: " + cron;
    }

    @PostMapping("/stop")
    public String stop() {
        schedulerService.stopScheduler();
        return "Scheduler stopped.";
    }
}