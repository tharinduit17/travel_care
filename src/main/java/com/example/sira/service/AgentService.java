package com.example.sira.service;

import com.example.sira.dto.request.agent.AgentRequest;
import com.example.sira.dto.request.agent.AgentUpdateRequest;
import com.example.sira.dto.response.AgentResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AgentService {
    AgentResponse save(AgentRequest request);
    AgentResponse update(Long id, AgentUpdateRequest request);
    AgentResponse getById(Long id);
    Page<AgentResponse> getAllAgent(int page, int size, String sortBy, String direction);
//    List<AgentResponse> getAllAgent();

}
