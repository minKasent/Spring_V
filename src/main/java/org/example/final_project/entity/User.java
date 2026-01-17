package org.example.final_project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name="user")
public class User {
    @Id // primary key
    @Column(name="id") // column name
    @GeneratedValue(strategy = GenerationType.IDENTITY)// auto increment
    private Long id;
    @Column(name = "name",length = 50, nullable = false)
    private String name;
    @Column(name="username",length = 50, nullable = false, unique = true)
    private String username;
    @Column(name="email",length = 100, nullable = false, unique = true)
    private String email;
    @Column(name="password",length = 100, nullable = false)
    private String password;
    @Column(name="created_at",nullable = false,updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;
    @Column(name="updated_at",nullable = false)
    @UpdateTimestamp
    private LocalDateTime updatedAt;
//    @Column(name="role",nullable = false)
    //@Enumerated(EnumType.ORDINAL ) // lưu theo index của enum
    @Enumerated(EnumType.STRING)
    private Role role;
    public enum Role{
        ADMIN, // index 0
        EMPLOYEE, // index 1
        MANAGER // index 2
    }
}