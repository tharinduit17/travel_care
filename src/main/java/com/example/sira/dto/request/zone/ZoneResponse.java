package com.example.sira.dto.request.zone;

import com.example.sira.enums.Deleted;
import com.example.sira.enums.Status;
import lombok.Value;

import java.time.LocalDateTime;

@Value
public class ZoneResponse {
    private long id;
    private String zoneName;
    private String zoneDescription;
    private String createdBy;
    private LocalDateTime createdDateTime;
    private String modifiedBy;
    private LocalDateTime modifiedDateTime;
    private Status status;
    private String inactiveReason;
    private Deleted isDeleted;
}
