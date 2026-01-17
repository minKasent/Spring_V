package org.example.final_project.repository;

import org.example.final_project.entity.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


public interface CommentRepository extends JpaRepository<Comment, Long> , JpaSpecificationExecutor<Comment> {

    // 1.Method name
    // bắt dau bằng "findBy,deleteBy, ..." + Tên trường (Field) + "And" + Tên trường (Field)
    List<Comment> findByEmail(String email); // tương đương :  select * from comment where email = ?
//    void deleteByEmail(String email);
//    boolean existsByEmail(String email);
    List<Comment> findByIdGreaterThanEqualAndIdLessThanEqual(Long minId , Long maxId);
    Page<Comment> findByPostId(Long postId, Pageable pageable);

    //2.query custom ( @Query ) viết theo hibernate query (HQL)
//    @Modifying
//    @Query("delete from Comment c where c.post.id = :postId")
//    void deleteAllByPostId(@Param("postId") Long postId);
    //hoặc native query (SQL)
    @Modifying
    @Transactional
    @Query(value = "delete from comment where post_id = :postId", nativeQuery = true)
    void deleteAllByPostId(@Param("postId") Long postId);

}
