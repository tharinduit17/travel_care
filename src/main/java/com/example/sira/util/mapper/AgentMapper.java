package com.example.sira.util.mapper;

import com.example.sira.dto.request.agent.AgentRequest;
import com.example.sira.dto.request.agent.AgentUpdateRequest;
import com.example.sira.dto.response.AgentResponse;
import com.example.sira.entity.Agent;
import com.example.sira.enums.Deleted;
import com.example.sira.enums.Status;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public class AgentMapper {

//    Agent toEntity(AgentRequest agentRequest) {
//        Agent agent = new Agent();
//        agent.setId(agentRequest.getId());
//        agent.setAgentCode(agentRequest.getAgentCode());
//        agent.setAgentName(agentRequest.getAgentName());
//        agent.setStatus(Status.ACTIVE);
//        agent.setIsDeleted(Deleted.NO);
//
//        return agent;
//    }

    public AgentResponse toDTO(Agent agent) {
        if (agent == null) {
            return null;
        }
        return new AgentResponse(agent.getId(), agent.getAgentName(), agent.getAgentCode(),agent.getCreatedBy(),
                agent.getCreatedDate(), agent.getModifiedBy(),agent.getModifiedDate(), agent.getStatus(), agent.getInactiveReason(),agent.getIsDeleted());

    }

    public Agent updateEntityFromDTO(AgentUpdateRequest updateRequest, Agent agent) {
        agent.setAgentCode(updateRequest.getAgentCode());
        agent.setAgentName(updateRequest.getAgentName());
        agent.setStatus(updateRequest.getStatus());
        agent.setInactiveReason(updateRequest.getInactiveReason());
        agent.setIsDeleted(Deleted.NO);

        return agent;
    }


    public Agent toEntitySave(AgentRequest agentRequest) {
        Agent agent = new Agent();
        agent.setAgentCode(agentRequest.getAgentCode());
        agent.setAgentName(agentRequest.getAgentName());
        agent.setStatus(Status.ACTIVE);
        agent.setIsDeleted(Deleted.NO);

        return agent;
    }
}
