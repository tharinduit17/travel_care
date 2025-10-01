package com.example.sira.controller;

import com.example.sira.dto.request.agent.AgentRequest;
import com.example.sira.dto.request.agent.AgentUpdateRequest;
import com.example.sira.dto.response.AgentResponse;
import com.example.sira.service.AgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/agent")
public class AgentController {

    @Autowired
    private AgentService agentService;

    @GetMapping
    public ResponseEntity<Page<AgentResponse>> getAllAgent(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Page<AgentResponse> agents = agentService.getAllAgent(page, size, sortBy, direction);
        return ResponseEntity.ok(agents);
    }

//    @GetMapping
//    public ResponseEntity<List<AgentResponse>> getAllAgent() {
//
//        List<AgentResponse> agents = agentService.getAllAgent();
//        System.out.println(agents);
//        return ResponseEntity.ok(agents);
//    }

    @GetMapping("{id}")
    public ResponseEntity<AgentResponse> getAllAgentSort(@PathVariable("id") @NotBlank long id) {
        return ResponseEntity.ok(agentService.getById(id));
    }

    @PostMapping
    public ResponseEntity<AgentResponse> save(@RequestBody AgentRequest request){
        AgentResponse createdAgent = agentService.save(request);
        return ResponseEntity
                .created(URI.create("/agent/" + createdAgent.getId()))
                .body(createdAgent);
    }

    @PutMapping
    public ResponseEntity<AgentResponse> update(@RequestBody AgentUpdateRequest request){
        AgentResponse createdAgent = agentService.update(request.getId(),request);
        return ResponseEntity
                .created(URI.create("/agent/" + createdAgent.getId()))
                .body(createdAgent);
    }

}
