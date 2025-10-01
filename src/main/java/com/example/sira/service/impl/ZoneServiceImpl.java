package com.example.sira.service.impl;

import com.example.sira.dto.request.zone.ZoneRequest;
import com.example.sira.dto.request.zone.ZoneUpdateRequest;
import com.example.sira.dto.response.AgentResponse;
import com.example.sira.dto.request.zone.ZoneResponse;
import com.example.sira.entity.Agent;
import com.example.sira.entity.Zone;
import com.example.sira.enums.Status;
import com.example.sira.exception.ResourceNotFoundException;
import com.example.sira.repository.ZoneRepository;
import com.example.sira.service.ZoneService;
import com.example.sira.util.mapper.ZoneMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service
@Transactional
public class ZoneServiceImpl implements ZoneService {
    @Autowired
    private ZoneRepository repository;

    @Autowired
    private ZoneMapper mapper;

    @Override
    public ZoneResponse save(ZoneRequest request) {
        if (repository.existsByZoneName(request.getZoneName())) {
            return  null;
//            throw new DuplicateResourceException("Zone with name '" + request.getZoneName() + "' already exists");
        }
        Zone saveObj = mapper.toEntitySave(request) ;
        Zone saved = repository.save(saveObj);
        return mapper.toDTO(saved);
    }

    @Override
    public ZoneResponse update(Long id, ZoneUpdateRequest request) {
        return repository.findById((int) (long) id)
                .map(existingItem -> {
                    // Check if name is being changed and if it conflicts
                    if (!existingItem.getZoneName().equals(request.getZoneName())) {
                        return  null;
//                        throw new DuplicateResourceException("Agent with name '" + request.getZoneName() + "' already exists");
                    }

                    mapper.updateEntityFromDTO(request, existingItem);

                    Zone update = repository.save(existingItem);
                    return mapper.toDTO(update);
                })
                .orElseThrow(() -> new ResourceNotFoundException("Zone not found with id: " + id));
    }

    @Override
    public ZoneResponse getById(Long id) {
        return repository.findById((int) (long) id)
                .map(object -> {
                    return mapper.toDTO(object);
                })
                .orElseThrow(() -> new ResourceNotFoundException("Zone not found with id: " + id));
    }

    @Override
    public Page<ZoneResponse> getAllObject(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return repository.findByActiveStatusAndIsDeleted(Status.ACTIVE,pageable).map(zone -> mapper.toDTO(zone));
    }


    public static AgentResponse convert(Agent agent){
        if (agent == null) {
            return null;
        }
        return new AgentResponse(agent.getId(), agent.getAgentName(), agent.getAgentCode(),agent.getCreatedBy(),
                agent.getCreatedDate(), agent.getModifiedBy(),agent.getModifiedDate(), agent.getStatus(), agent.getInactiveReason(),agent.getIsDeleted());

    }
}
