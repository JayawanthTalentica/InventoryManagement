package com.inventory.service;

import com.inventory.dto.SkuCreateRequest;
import com.inventory.dto.SkuUpdateRequest;
import com.inventory.dto.SkuResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

public interface SkuService {
    SkuResponse createSku(UUID productId, SkuCreateRequest request);
    Page<SkuResponse> listSkus(UUID productId, Pageable pageable);
    SkuResponse updateSku(UUID productId, UUID skuId, SkuUpdateRequest request);
    void deleteSku(UUID productId, UUID skuId);
}
