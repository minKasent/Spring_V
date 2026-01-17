package org.example.final_project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name="post")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="title",length = 50, nullable = false)
    private String title;
    @Column(name="content",length = 500, nullable = false)
    private String content;
    @Column(name="description",length = 200, nullable = false)
    private String description;
    @Column(name="created_at",length = 50, nullable = false,updatable = false)
    @CreationTimestamp  // auto set current time
    private LocalDateTime createdAt;
    @Column(name="updated_at",length = 50, nullable = false)
    @UpdateTimestamp  // auto set current time
    private LocalDateTime updatedAt;
    @OneToMany(mappedBy = "post")
    private List<Comment> comments;
}