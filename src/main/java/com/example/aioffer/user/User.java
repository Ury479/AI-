package com.example.aioffer.user;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String username;

    @Column(nullable = false, unique = true, length = 200)
    private String email;

    @Column(nullable = false)
    private String password;   // 存加密后的密码（BCrypt）

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    // 是否启用
    @Column(nullable = false)
    private boolean enabled = true;

    // 新增字段 -----------------------------------------

    // 手机号（可选）
    @Column(length = 20)
    private String phone;

    // 头像 URL（可选）
    @Column(length = 500)
    private String avatarUrl;

    // 创建时间（自动填充）
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // 更新时间（自动更新）
    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;
}
