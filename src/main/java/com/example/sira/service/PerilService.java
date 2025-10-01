package com.example.sira.service;

import com.example.sira.dto.request.peril.PerilRequest;
import com.example.sira.dto.request.peril.PerilResponse;
import com.example.sira.dto.request.peril.PerilUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public interface PerilService {
    PerilResponse save(PerilRequest request);
    PerilResponse update(Long id, PerilUpdateRequest request);
    PerilResponse getById(Long id);
    Page<PerilResponse> getAllObject(int page, int size, String sortBy, String direction);
}
