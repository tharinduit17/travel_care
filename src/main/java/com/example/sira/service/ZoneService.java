package com.example.sira.service;

import com.example.sira.dto.request.zone.ZoneRequest;
import com.example.sira.dto.request.zone.ZoneUpdateRequest;
import com.example.sira.dto.request.zone.ZoneResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public interface ZoneService {
    ZoneResponse save(ZoneRequest request);
    ZoneResponse update(Long id, ZoneUpdateRequest request);
    ZoneResponse getById(Long id);
    Page<ZoneResponse> getAllObject(int page, int size, String sortBy, String direction);

}
