package com.app.user.controller;

import com.app.user.dto.ApiResponse;
import com.app.user.dto.ResponseStatus;
import com.app.user.entity.User;
import com.app.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping("/test")
    public String testService() {
        return "User Service đã nhận được cuộc gọi!";
    }

    @PostMapping
    public ResponseEntity<ApiResponse<User>> create(@Valid @RequestBody User body) {
        User created = service.create(body);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of(ResponseStatus.SUCCESS, ResponseStatus.SUCCESS.getLabel(), created));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<User>>> list() {
        List<User> data = service.findAll();
        return ResponseEntity.ok(ApiResponse.list(ResponseStatus.SUCCESS, ResponseStatus.SUCCESS.getLabel(), data, 0, 0));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> get(@PathVariable String id) {
        User found = service.findById(id);
        if (found == null) return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.list(ResponseStatus.NOT_FOUND, ResponseStatus.NOT_FOUND.getLabel(), null, 0, 0));
        return ResponseEntity.ok(ApiResponse.list(ResponseStatus.SUCCESS, ResponseStatus.SUCCESS.getLabel(), found, 0, 0));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> update(@PathVariable String id, @Valid @RequestBody User update) {
        User updated = service.update(id, update);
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
