package com.example.sira.dto.response;

import lombok.Value;

import java.util.List;

@Value
public class DetailsResponse {
private List<InsuranceResponse> data;
}
