package org.example.final_project.specification;

import jakarta.persistence.criteria.Predicate;
import org.example.final_project.entity.Comment;
import org.example.final_project.form.CommentFilterForm;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;

public class CommentSpecification {
    public static Specification<Comment> builSpec(CommentFilterForm commentFilterForm){
        return commentFilterForm == null ? null : (Specification<Comment>) (root, query, builder) -> {
            var predicates = new ArrayList<Predicate>();
            var search = commentFilterForm.getSearch();
            if(search != null){
                // where name like %...% or email like %...%
                var hasNameLike = builder.like(root.get("name"),"%" + search.trim() + "%" );
                var hasEmailLike = builder.like(root.get("email"),"%" + search.trim() + "%");
                predicates.add(builder.or(hasNameLike,hasEmailLike));
            }
            var postId = commentFilterForm.getPostId();
            if(postId != null){
                predicates.add(builder.equal(root.get("post").get("id"),postId));
            }
            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
