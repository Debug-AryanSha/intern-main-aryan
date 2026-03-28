package com.example.taskmanagment.service.impl;


import com.example.taskmanagment.dto.NotifyRequestDTO;
import com.example.taskmanagment.service.NotificationClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationClientImpl implements NotificationClient {

    @Value("${notification.push.url}")
    private String pushUrl;

    @Value("${notification.sms.url}")
    private String smsUrl;

    private final RestTemplate restTemplate;

    @Override
    public void notifySms(NotifyRequestDTO request) {
        restTemplate.postForObject(smsUrl, request,void.class);
    }

    @Override
    public void notifyPush(NotifyRequestDTO request) {
        restTemplate.postForObject(pushUrl, request,void.class);
    }
}
