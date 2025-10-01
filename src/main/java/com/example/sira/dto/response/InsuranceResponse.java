package com.example.sira.dto.response;

import lombok.Value;

@Value
public class InsuranceResponse{

    private String vechicle_number;
    private String expire_date;
    private Boolean status;
    private String type;
    private String system_time;
    private String reference;
}
