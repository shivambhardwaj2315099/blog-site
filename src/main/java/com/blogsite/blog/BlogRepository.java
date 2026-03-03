package com.blogsite.blog;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface BlogRepository extends JpaRepository<Blog, Long> {

    List<Blog> findByAuthorId(Long authorId);

    List<Blog> findByCategoryIgnoreCase(String category);

    List<Blog> findByCategoryIgnoreCaseAndCreatedTimestampBetween(
            String category, LocalDateTime from, LocalDateTime to);

    Optional<Blog> findByBlogName(String blogName);
}
