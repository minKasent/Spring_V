package org.example.final_project.specification;

import jakarta.persistence.criteria.Predicate;
import org.example.final_project.entity.Post;
import org.example.final_project.form.PostFilterForm;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalTime;
import java.util.ArrayList;

public class PostSpecification {
    public static Specification<Post> buildSpec(PostFilterForm postFilterForm) {
        return (root, query, builder) -> {
            if (postFilterForm == null) {
                return builder.conjunction();// conjunction = true (ko có điều kiện lọc)
            }
            var predicates = new ArrayList<Predicate>();
            String search = postFilterForm.getSearch();
            if (search != null && !search.trim().isEmpty()) { // trim() : loại bỏ khoảng trắng đầu và cuối chuỗi và null != chuỗi rỗng
                // title like %...% : ... chứa từ khóa cần tìm ví dụ "Java" -> "Learn Java Programming"
                var predicate = builder.like(root.get("title"), "%" + search.trim() + "%");
                predicates.add(predicate);
            }
            var minCreatedDate = postFilterForm.getMinCreatedDate();
            var maxCreatedDate = postFilterForm.getMaxCreatedDate();

            if (minCreatedDate != null) {
                predicates.add(builder.greaterThanOrEqualTo(root.get("createdAt"),
                        minCreatedDate.atStartOfDay()));
            }
            if (maxCreatedDate != null) {
                predicates.add(builder.lessThanOrEqualTo(root.get("createdAt"),
                        maxCreatedDate.atTime(LocalTime.MAX)));
            }
            return predicates.isEmpty() ? builder.conjunction() : builder.and(predicates.toArray(new Predicate[0]));
        };
    }
}