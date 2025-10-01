package com.example.sira.dto.request.zone;

import com.example.sira.enums.Status;
import lombok.Data;

@Data
public class ZoneUpdateRequest {
    private long id;
    private String zoneName;
    private String zoneDescription;
    private Status status;
    private String inactiveReason;
}
