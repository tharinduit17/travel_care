package com.example.sira.dto.request.peril;

import com.example.sira.enums.Deleted;
import com.example.sira.enums.Status;
import lombok.Value;

import java.time.LocalDateTime;

@Value
public class PerilResponse {
    private long id;
    private String perilName;
    private String perilCode;
    private String perilDescription;
    private String perilDesOne;
    private String perilDesTwo;
    private String createdBy;
    private LocalDateTime createdDateTime;
    private String modifiedBy;
    private LocalDateTime modifiedDateTime;
    private Status status;
    private String inactiveReason;
    private Deleted isDeleted;
}
