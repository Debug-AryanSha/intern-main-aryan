package com.example.taskmanagment.service;

import com.example.taskmanagment.dto.NotifyRequestDTO;

public interface NotificationClient {
    void notifySms(NotifyRequestDTO request);
    void notifyPush(NotifyRequestDTO request);
}
