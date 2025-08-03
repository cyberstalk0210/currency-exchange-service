package com.example.currentexchange.service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Service;
import java.util.concurrent.ScheduledFuture;


@Service
@RequiredArgsConstructor
public class DynamicSchedulerService {

    private final TaskScheduler taskScheduler;
    private final CurrencyService currencyService;

    private ScheduledFuture<?> scheduledTask;

    public void startScheduler(String cron) {
        stopScheduler();

        scheduledTask = taskScheduler.schedule(
                () -> currencyService.fetchExchangeRates(),
                new CronTrigger(cron)
        );
    }

    public void stopScheduler() {
        if (scheduledTask != null && !scheduledTask.isCancelled()) {
            scheduledTask.cancel(true);
        }
    }
}