package org.example.final_project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
@Entity
@Getter
@Setter
@Table(name = "comment")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "name",length = 50,nullable = false)
    private String name;
    @Column(name = "email",length = 75,nullable = false)
    private String email;
    @Column(name = "body",length = 100,nullable = false)
    private String body;
    @Column(name = "created_at",nullable = false,updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;
    @Column(name = "updated_at",nullable = false)
    @UpdateTimestamp
    private LocalDateTime updatedAt;
//    boolean -> bit(sql)
   // @Formula() : tạo trường ảo, không lưu trong database mà được tính toán dựa trên biểu thức SQL
    // ví dụ : fullName = firstName + " " + lastName
//    @Formula("concat(first_name, ' ', last_name)") as fullName
    @ManyToOne
    @JoinColumn(name ="post_id",referencedColumnName = "id",nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Post post;
}
