package com.blogsite.blog;

import com.blogsite.exception.ResourceNotFoundException;
import com.blogsite.user.User;
import com.blogsite.user.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlogQueryService {

    private final BlogRepository blogRepository;
    private final UserRepository userRepository;

    public BlogQueryService(BlogRepository blogRepository, UserRepository userRepository) {
        this.blogRepository = blogRepository;
        this.userRepository = userRepository;
    }

    public List<Blog> getMyBlogs(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
        return blogRepository.findByAuthorId(user.getId());
    }

    public List<Blog> getByCategory(String category) {
        return blogRepository.findByCategoryIgnoreCase(category);
    }

    public List<BlogSearchResponse> getByCategoryAndDateRange(
            String category, LocalDate from, LocalDate to) {

        LocalDateTime fromDt = from.atStartOfDay();
        LocalDateTime toDt   = to.atTime(23, 59, 59);

        List<Blog> blogs = blogRepository
                .findByCategoryIgnoreCaseAndCreatedTimestampBetween(category, fromDt, toDt);

        return blogs.stream()
                .map(blog -> BlogSearchResponse.builder()
                        .id(blog.getId())
                        .blogName(blog.getBlogName())
                        .category(blog.getCategory())
                        .article(blog.getArticle())
                        .authorId(blog.getAuthorId())
                        .authorName(blog.getAuthorName())
                        .createdTimestamp(blog.getCreatedTimestamp())
                        .build())
                .collect(Collectors.toList());
    }
}