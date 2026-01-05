package com.inventory.controller;

import com.inventory.dto.SkuCreateRequest;
import com.inventory.dto.SkuResponse;
import com.inventory.dto.SkuUpdateRequest;
import com.inventory.service.SkuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(name = "SKU APIs", description = "CRUD and listing operations for SKUs under a product.")
@RestController
@RequestMapping("/products/{productId}/skus")
public class SkuController {
    private final SkuService skuService;

    public SkuController(SkuService skuService) {
        this.skuService = skuService;
    }

    @Operation(summary = "Create a new SKU", description = "Creates a new SKU for a product.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "SKU created successfully", content = @Content(schema = @Schema(implementation = SkuResponse.class))),
        @ApiResponse(responseCode = "400", description = "Validation error", content = @Content),
        @ApiResponse(responseCode = "404", description = "Product not found", content = @Content),
        @ApiResponse(responseCode = "409", description = "Duplicate skuCode", content = @Content)
    })
    @PostMapping
    public ResponseEntity<SkuResponse> createSku(@Parameter(description = "Product UUID", required = true) @PathVariable UUID productId, @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "SKU create request", required = true, content = @Content(schema = @Schema(implementation = SkuCreateRequest.class))) @Valid @RequestBody SkuCreateRequest request) {
        SkuResponse response = skuService.createSku(productId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "List SKUs for a product", description = "Lists SKUs for a product with pagination and sorting.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "List of SKUs", content = @Content(schema = @Schema(implementation = SkuResponse.class)))
    })
    @GetMapping
    public ResponseEntity<Page<SkuResponse>> listSkus(@Parameter(description = "Product UUID", required = true) @PathVariable UUID productId, @Parameter(description = "Pagination and sorting") @PageableDefault Pageable pageable) {
        Page<SkuResponse> page = skuService.listSkus(productId, pageable);
        return ResponseEntity.ok(page);
    }

    @Operation(summary = "Update SKU", description = "Updates an existing SKU for a product.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "SKU updated successfully", content = @Content(schema = @Schema(implementation = SkuResponse.class))),
        @ApiResponse(responseCode = "400", description = "Validation error", content = @Content),
        @ApiResponse(responseCode = "404", description = "SKU or product not found", content = @Content)
    })
    @PutMapping("/{skuId}")
    public ResponseEntity<SkuResponse> updateSku(@Parameter(description = "Product UUID", required = true) @PathVariable UUID productId, @Parameter(description = "SKU UUID", required = true) @PathVariable UUID skuId, @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "SKU update request", required = true, content = @Content(schema = @Schema(implementation = SkuUpdateRequest.class))) @Valid @RequestBody SkuUpdateRequest request) {
        SkuResponse response = skuService.updateSku(productId, skuId, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete SKU", description = "Soft deletes a SKU for a product.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "SKU deleted successfully"),
        @ApiResponse(responseCode = "404", description = "SKU or product not found", content = @Content)
    })
    @DeleteMapping("/{skuId}")
    public ResponseEntity<Void> deleteSku(@Parameter(description = "Product UUID", required = true) @PathVariable UUID productId, @Parameter(description = "SKU UUID", required = true) @PathVariable UUID skuId) {
        skuService.deleteSku(productId, skuId);
        return ResponseEntity.noContent().build();
    }
}
