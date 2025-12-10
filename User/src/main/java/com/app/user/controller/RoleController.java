package com.app.user.controller;

import com.app.user.dto.ApiResponse;
import com.app.user.dto.ResponseStatus;
import com.app.user.entity.Role;
import com.app.user.service.RoleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/users/roles")
public class RoleController {
    private final RoleService service;

    public RoleController(RoleService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Role>> create(@Valid @RequestBody Role body) {
        Role created = service.create(body);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of(ResponseStatus.SUCCESS, ResponseStatus.SUCCESS.getLabel(), created));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Role>>> list() {
        List<Role> data = service.findAll();
        return ResponseEntity.ok(ApiResponse.list(ResponseStatus.SUCCESS, ResponseStatus.SUCCESS.getLabel(), data, 0, 0));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Role>> get(@PathVariable String id) {
        Role found = service.findById(id);
        if (found == null) return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.list(ResponseStatus.NOT_FOUND, ResponseStatus.NOT_FOUND.getLabel(), null, 0, 0));
        return ResponseEntity.ok(ApiResponse.list(ResponseStatus.SUCCESS, ResponseStatus.SUCCESS.getLabel(), found, 0, 0));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Role>> update(@PathVariable String id, @Valid @RequestBody Role update) {
        Role updated = service.update(id, update);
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

