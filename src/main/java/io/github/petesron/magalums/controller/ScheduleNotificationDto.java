package io.github.petesron.magalums.controller;

import io.github.petesron.magalums.entity.Channel;
import io.github.petesron.magalums.entity.Notification;
import io.github.petesron.magalums.entity.Status;

import java.time.LocalDateTime;

public record ScheduleNotificationDto(
        LocalDateTime dateTime,
        String destination,
        String message,
        Channel.Values channel
) {

    public Notification toNotification(){
        return new Notification(
                dateTime,
                destination,
                message,
                channel.toChannel(),
                Status.Values.PENDING.toStatus()
        );
    }

}
