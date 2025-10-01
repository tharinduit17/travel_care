package com.example.sira.dto.request.peril;

import com.example.sira.enums.Status;
import lombok.Data;

@Data
public class PerilUpdateRequest {
    private long id;
    private String perilName;
    private String perilCode;
    private String perilDescription;
    private String perilDesOne;
    private String perilDesTwo;
    private Status status;
    private String inactiveReason;
}
