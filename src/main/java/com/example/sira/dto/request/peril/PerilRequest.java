package com.example.sira.dto.request.peril;

import lombok.Data;

@Data
public class PerilRequest {
    private long id;
    private String perilName;
    private String perilCode;
    private String perilDescription;
    private String perilDesOne;
    private String perilDesTwo;
}
