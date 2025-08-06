package com.tejait.api;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.FeignClientProperties.FeignClientConfiguration;
import org.springframework.web.bind.annotation.PostMapping;

import com.tejait.dto.PanRequestDto;
import com.tejait.dto.PanResponseDto;

import feign.Headers;


@FeignClient(url="https://kyc-api.aadhaarkyc.io",
name="Pan-Lite",
configuration=FeignClientConfiguration .class)
public interface PANServerClient {

	
	@PostMapping("/api/v1/pan/pan")
	@Headers({
		"Content-Type: application/json",
	    "Accept: application/json"   
	})
	public PanResponseDto getPanDetails(PanRequestDto request);
	
}
