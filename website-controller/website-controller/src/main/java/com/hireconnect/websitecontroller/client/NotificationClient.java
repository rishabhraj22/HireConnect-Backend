package com.hireconnect.websitecontroller.client;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "notification-service", url = "http://localhost:8084")
public interface NotificationClient {

}