package com.hireconnect.websitecontroller.client;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "profile-service", url = "http://localhost:8082")
public interface ProfileClient {

}