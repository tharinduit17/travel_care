package com.example.sira.dto.request.agent;

import com.example.sira.enums.Status;
import lombok.Data;

@Data
public class AgentUpdateRequest {
    private long id;
    private String agentName;
    private String agentCode;
    private Status status;
    private String inactiveReason;
}
