package com.tejait.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.FeignClientProperties.FeignClientConfiguration;
import org.springframework.web.bind.annotation.PostMapping;

import com.tejait.dto.DLRequestDto;
import com.tejait.dto.DLResponseDto;

import feign.Headers;

@FeignClient(url="https://kyc-api.aadhaarkyc.io",
name="DL-Verification",
configuration=FeignClientConfiguration .class)
public interface DLServerClient {

	@PostMapping("/api/v1/driving-license/driving-license")
	@Headers({
		"Content-Type: application/json",
	    "Accept: application/json"   
	})
	public DLResponseDto getDLVerifcation(DLRequestDto request);
}
