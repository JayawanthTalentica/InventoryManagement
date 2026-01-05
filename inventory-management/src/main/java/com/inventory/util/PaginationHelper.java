package com.inventory.util;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.util.StringUtils;

import java.util.List;

public class PaginationHelper {
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int MAX_PAGE_SIZE = 100;

    private PaginationHelper() {}

    public static Pageable createPageRequest(Integer page, Integer pageSize, String sortBy, String sortDir, List<String> allowedSortFields, String defaultSortBy, String defaultSortDir) {
        int pageNum = (page != null && page >= 0) ? page : 0;
        int size = (pageSize != null && pageSize > 0) ? pageSize : DEFAULT_PAGE_SIZE;
        if (size > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException("pageSize must not exceed " + MAX_PAGE_SIZE);
        }
        String sortField = StringUtils.hasText(sortBy) && allowedSortFields.contains(sortBy) ? sortBy : defaultSortBy;
        Sort.Direction direction = "desc".equalsIgnoreCase(sortDir) ? Sort.Direction.DESC : Sort.Direction.ASC;
        if (defaultSortDir != null && !StringUtils.hasText(sortDir)) {
            direction = "desc".equalsIgnoreCase(defaultSortDir) ? Sort.Direction.DESC : Sort.Direction.ASC;
        }
        return PageRequest.of(pageNum, size, Sort.by(direction, sortField));
    }
}

