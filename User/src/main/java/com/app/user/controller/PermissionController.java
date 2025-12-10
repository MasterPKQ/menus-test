package com.app.user.controller;

import com.app.user.dto.ApiResponse;
import com.app.user.dto.ResponseStatus;
import com.app.user.entity.Permission;
import com.app.user.service.PermissionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/users/permissions")
public class PermissionController {
    private final PermissionService service;

    public PermissionController(PermissionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Permission>> create(@Valid @RequestBody Permission body) {
        Permission created = service.create(body);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of(ResponseStatus.SUCCESS, ResponseStatus.SUCCESS.getLabel(), created));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Permission>>> list() {
        List<Permission> data = service.findAll();
        return ResponseEntity.ok(ApiResponse.list(ResponseStatus.SUCCESS, ResponseStatus.SUCCESS.getLabel(), data, 0, 0));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Permission>> get(@PathVariable String id) {
        Permission found = service.findById(id);
        if (found == null) return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.list(ResponseStatus.NOT_FOUND, ResponseStatus.NOT_FOUND.getLabel(), null, 0, 0));
        return ResponseEntity.ok(ApiResponse.list(ResponseStatus.SUCCESS, ResponseStatus.SUCCESS.getLabel(), found, 0, 0));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Permission>> update(@PathVariable String id, @Valid @RequestBody Permission update) {
        Permission updated = service.update(id, update);
        if (updated == null) return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.of(ResponseStatus.NOT_FOUND, ResponseStatus.NOT_FOUND.getLabel(), null));
        return ResponseEntity.ok(ApiResponse.of(ResponseStatus.SUCCESS, ResponseStatus.SUCCESS.getLabel(), updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable String id) {
        boolean deleted = service.delete(id);
        if (!deleted) return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.of(ResponseStatus.NOT_FOUND, ResponseStatus.NOT_FOUND.getLabel(), null));
        return ResponseEntity.ok(ApiResponse.of(ResponseStatus.SUCCESS, ResponseStatus.SUCCESS.getLabel(), null));
    }
}
