package com.tejait;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Component
@Data
@RequiredArgsConstructor
public class FeignClientInterceptor implements RequestInterceptor {

	 @Value("${api.token}")
	private String token;
	 
    final HttpServletRequest request;
    
    @Override
    public void apply(RequestTemplate requestTemplate) {
      // String reqAuthInput1= request.getHeader("authorization");
     String  reqAuthInput=token;
     System.out.println("token ="+reqAuthInput);
        if (reqAuthInput!= null) {
            requestTemplate.header("authorization",reqAuthInput);
        }
    }
}