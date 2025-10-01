package com.example.sira.controller;

import com.example.sira.dto.request.zone.ZoneRequest;
import com.example.sira.dto.request.zone.ZoneUpdateRequest;
import com.example.sira.dto.request.zone.ZoneResponse;
import com.example.sira.service.ZoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.net.URI;

@RestController
@RequestMapping("/api/zone")
public class ZoneController {

    @Autowired
    private ZoneService service;

    @GetMapping
    public ResponseEntity<Page<ZoneResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Page<ZoneResponse> users = service.getAllObject(page, size, sortBy, direction);
        return ResponseEntity.ok(users);
    }

    @GetMapping("{id}")
    public ResponseEntity<ZoneResponse> getAllAgentSort(@PathVariable("id") @NotBlank long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<ZoneResponse> save(@RequestBody ZoneRequest request){
        ZoneResponse createdObj = service.save(request);
        return ResponseEntity
                .created(URI.create("/Zone/" + request.getId()))
                .body(createdObj);
    }

    @PutMapping
    public ResponseEntity<ZoneResponse> update(@RequestBody ZoneUpdateRequest request){
        ZoneResponse updateObj = service.update(request.getId(),request);
        return ResponseEntity
                .created(URI.create("/Zone/" + updateObj.getId()))
                .body(updateObj);
    }

}
