package com.tejait.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Setter
@Getter
public class DLResponseDto {
	@JsonProperty("data")
    private Data data;

    @JsonProperty("status_code")
    private int statusCode;

    @JsonProperty("success")
    private boolean success;

    @JsonProperty("message")
    private String message;

    @JsonProperty("message_code")
    private String messageCode;

    // Getters and setters (or lombok annotations) for the above fields

    public static class Data {
        @JsonProperty("client_id")
        private String clientId;

        @JsonProperty("license_number")
        private String licenseNumber;

        @JsonProperty("state")
        private String state;

        @JsonProperty("name")
        private String name;

        @JsonProperty("permanent_address")
        private String permanentAddress;

        @JsonProperty("permanent_zip")
        private String permanentZip;

        @JsonProperty("temporary_address")
        private String temporaryAddress;

        @JsonProperty("temporary_zip")
        private String temporaryZip;

        @JsonProperty("citizenship")
        private String citizenship;

        @JsonProperty("ola_name")
        private String olaName;

        @JsonProperty("ola_code")
        private String olaCode;

        @JsonProperty("gender")
        private String gender;

        @JsonProperty("father_or_husband_name")
        private String fatherOrHusbandName;

       // @JsonProperty("dob")
       // private String dob;

        @JsonProperty("doe")
        private String doe;

        @JsonProperty("transport_doe")
        private String transportDoe;

        @JsonProperty("doi")
        private String doi;

        @JsonProperty("transport_doi")
        private String transportDoi;

        @JsonProperty("profile_image")
        private String profileImage;

        @JsonProperty("has_image")
        private boolean hasImage;

        @JsonProperty("blood_group")
        private String bloodGroup;

        @JsonProperty("vehicle_classes")
        private List<String> vehicleClasses;

        @JsonProperty("less_info")
        private boolean lessInfo;

        @JsonProperty("additional_check")
        private List<Object> additionalCheck;

        @JsonProperty("initial_doi")
        private String initialDoi;

}
}
