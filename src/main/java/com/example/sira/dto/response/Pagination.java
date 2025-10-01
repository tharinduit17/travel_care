package com.example.sira.dto.response;

import lombok.Value;

@Value
public class Pagination {
    private long page;
    private int pageSize;
    private int totalItems;
    private int totalPages;
}
