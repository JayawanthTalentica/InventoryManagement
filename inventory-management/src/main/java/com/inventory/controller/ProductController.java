package com.inventory.controller;

import com.inventory.dto.ProductCreateRequest;
import com.inventory.dto.ProductResponse;
import com.inventory.dto.ProductUpdateRequest;
import com.inventory.service.ProductService;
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

@Tag(name = "Product APIs", description = "CRUD, listing, search, and filtering for products.")
@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(summary = "Create a new product", description = "Creates a new product under a category.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Product created successfully", content = @Content(schema = @Schema(implementation = ProductResponse.class))),
        @ApiResponse(responseCode = "400", description = "Validation error", content = @Content),
        @ApiResponse(responseCode = "404", description = "Category not found", content = @Content)
    })
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Product create request", required = true, content = @Content(schema = @Schema(implementation = ProductCreateRequest.class))) @Valid @RequestBody ProductCreateRequest request) {
        ProductResponse response = productService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Get product by ID", description = "Retrieves a product by its UUID.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Product found", content = @Content(schema = @Schema(implementation = ProductResponse.class))),
        @ApiResponse(responseCode = "404", description = "Product not found", content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProduct(@Parameter(description = "Product UUID", required = true) @PathVariable UUID id) {
        ProductResponse response = productService.getProductById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update product", description = "Updates an existing product by UUID.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Product updated successfully", content = @Content(schema = @Schema(implementation = ProductResponse.class))),
        @ApiResponse(responseCode = "400", description = "Validation error", content = @Content),
        @ApiResponse(responseCode = "404", description = "Product or category not found", content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@Parameter(description = "Product UUID", required = true) @PathVariable UUID id, @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Product update request", required = true, content = @Content(schema = @Schema(implementation = ProductUpdateRequest.class))) @Valid @RequestBody ProductUpdateRequest request) {
        ProductResponse response = productService.updateProduct(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete product", description = "Soft deletes a product by UUID.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Product deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Product not found", content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@Parameter(description = "Product UUID", required = true) @PathVariable UUID id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "List products", description = "Lists products with pagination, sorting, search, and filtering.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "List of products", content = @Content(schema = @Schema(implementation = ProductResponse.class)))
    })
    @GetMapping
    public ResponseEntity<Page<ProductResponse>> listProducts(
            @Parameter(description = "Search by product name (case-insensitive, partial match)") @RequestParam(value = "search", required = false) String search,
            @Parameter(description = "Filter by category UUID") @RequestParam(value = "categoryId", required = false) UUID categoryId,
            @Parameter(description = "Pagination and sorting") @PageableDefault Pageable pageable) {
        Page<ProductResponse> page = productService.listProducts(search, categoryId, pageable);
        return ResponseEntity.ok(page);
    }
}
