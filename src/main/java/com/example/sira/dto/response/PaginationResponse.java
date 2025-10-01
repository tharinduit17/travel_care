package com.example.sira.dto.response;

import com.example.sira.enums.Deleted;
import com.example.sira.enums.Status;
import lombok.Value;

import java.time.LocalDateTime;

@Value
public class PaginationResponse {
    private long id;
    private String agentName;
    private String agentCode;
    private String createdBy;
    private LocalDateTime createdDateTime;
    private String modifiedBy;
    private LocalDateTime modifiedDateTime;
    private Status status;
    private String inactiveReason;
    private Deleted isDeleted;
}
