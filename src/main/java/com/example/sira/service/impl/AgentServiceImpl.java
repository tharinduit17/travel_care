package com.example.sira.service.impl;

import com.example.sira.dto.request.agent.AgentRequest;
import com.example.sira.dto.request.agent.AgentUpdateRequest;
import com.example.sira.dto.response.AgentResponse;
import com.example.sira.entity.Agent;
import com.example.sira.enums.Status;
import com.example.sira.exception.DuplicateResourceException;
import com.example.sira.exception.ResourceNotFoundException;
import com.example.sira.repository.AgentRepository;
import com.example.sira.service.AgentService;
import com.example.sira.util.mapper.AgentMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AgentServiceImpl implements AgentService {
    @Autowired
    private AgentRepository agentRepository;

    @Autowired
    private AgentMapper agentMapper;


    @Override
    @Transactional
    public AgentResponse save(AgentRequest saveRequest) {
        long startTime = System.currentTimeMillis();

        try {
            if (checkAgentExistence(saveRequest)) {
                throw new DuplicateResourceException(
                        String.format("Agent with name '%s' already exists", saveRequest.getAgentName())
                );
            }

            Agent agent = agentMapper.toEntitySave(saveRequest);
            Agent saved = agentRepository.save(agent);

            log.debug("Agent saved successfully in {} ms", System.currentTimeMillis() - startTime);
            return agentMapper.toDTO(saved);
        } catch (DuplicateResourceException e) {
            log.warn("Duplicate agent creation attempt: {}", saveRequest.getAgentName());
            throw e;
        } catch (Exception e) {
            log.error("Failed to save agent: {}", saveRequest.getAgentName(), e);
            throw new RuntimeException("Failed to save agent", e);
        }
    }

    @Override
    public AgentResponse update(Long id, AgentUpdateRequest request) {
        long startTime = System.currentTimeMillis();

        try {
//            Agent existingAgent = agentRepository.findById((int) (long) id)
//                    .map(existingItem -> {
//                        // Check if name is being changed and if it conflicts
//                        if (!existingItem.getAgentName().equals(request.getAgentName()) &&
//                                existingItem.getAgentCode().equals(request.getAgentCode())) {
//                            throw new DuplicateResourceException("Agent with name '" + request.getAgentName() + "' already exists");
//                        }
//                        return existingItem;
//                    }).orElseThrow(() -> new ResourceNotFoundException("Agent not found with id: " + id));

            Agent existingAgent = agentRepository.findById(id.intValue())
                    .orElseThrow(() -> new ResourceNotFoundException("Agent not found with id: " + id));

            if (existingAgent.getAgentName().equals(request.getAgentName()) || existingAgent.getAgentCode().equals(request.getAgentCode())) {
                throw new DuplicateResourceException("Agent with name '" + request.getAgentName() + "' already exists");
            }

            // Update the existing entity from the DTO
            agentMapper.updateEntityFromDTO(request, existingAgent);

            // Save the updated entity
            Agent updatedAgent = agentRepository.save(existingAgent);

            log.debug("Agent update successfully in {} ms", System.currentTimeMillis() - startTime);
            return agentMapper.toDTO(updatedAgent);
        } catch (DuplicateResourceException e) {
            log.warn("Duplicate agent creation attempt: {}", request.getAgentName());
            throw e;
        } catch (ResourceNotFoundException e) {
            log.warn("Resource Not Found: {}", request.getAgentName());
            throw new ResourceNotFoundException("Agent not found with id: " + id);
        } catch (Exception e) {
            log.error("Failed to save agent: {}", request.getAgentName(), e);
            throw new RuntimeException("Failed to update agent", e);
        }
    }

    @Override
    public AgentResponse getById(Long id) {
        return agentRepository.findById((int) (long) id)
                .map(agent -> {
                    return agentMapper.toDTO(agent);
                })
                .orElseThrow(() -> new ResourceNotFoundException("Agent not found with id: " + id));
//        return agentMapper.toDTO(agentRepository.findById((int) (long) id).stream().findFirst().orElse(null));
    }

    public Page<AgentResponse> getAllAgent(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return agentRepository.findByActiveStatus(Status.ACTIVE, pageable).map(agent -> this.convert(agent));
    }

    // Alternative with default sorting
//    public List<AgentResponse> getAllAgent() {
//       return agentRepository.findByActiveStatus(Status.ACTIVE)
//               .stream().map(AgentServiceImpl::convert).collect(Collectors.toList());
//    }


    public static AgentResponse convert(Agent agent) {
        if (agent == null) {
            return null;
        }
        return new AgentResponse(agent.getId(), agent.getAgentName(), agent.getAgentCode(), agent.getCreatedBy(),
                agent.getCreatedDate(), agent.getModifiedBy(), agent.getModifiedDate(), agent.getStatus(), agent.getInactiveReason(), agent.getIsDeleted());

    }

    private boolean checkAgentExistence(AgentRequest agentRequest) {
        boolean exists = agentRepository.existsByAgentIgnoreCase(agentRequest.getAgentCode(), agentRequest.getAgentName());
//        if (exists) {
//            log.warn("Duplicate agent creation attempt: {}", agentRequest.getAgentName());
//
//            throw new DuplicateResourceException(
//                    String.format("Agent with name '%s' already exists", agentRequest.getAgentName())
//            );
//        }
        return exists;
    }

    private void clearAgentCache() {
        // If you're using Spring Cache, clear relevant caches
        // cacheManager.getCache("agents").clear();
    }
}
