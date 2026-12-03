package com.example.demo.model.dto;

// 권한 변경 요청 DTO : 본문 {"role": "ADMIN"} 수신
public record RoleRequest(String role) {
}