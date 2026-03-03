package com.blogsite.blog;

import com.blogsite.exception.ForbiddenException;
import com.blogsite.exception.ResourceNotFoundException;
import com.blogsite.user.Role;
import com.blogsite.user.User;
import com.blogsite.user.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class BlogCommandService {

    private final BlogRepository blogRepository;
    private final UserRepository userRepository;

    public BlogCommandService(BlogRepository blogRepository, UserRepository userRepository) {
        this.blogRepository = blogRepository;
        this.userRepository = userRepository;
    }

    public Blog addBlog(String blogName, BlogCreateRequest request, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));

        if (user.getRole() != Role.ADMIN) {
            throw new ForbiddenException("Only admin users can add blogs.");
        }

        if (blogName == null || blogName.length() < 20) {
            throw new IllegalArgumentException(
                    "blogName must be at least 20 characters but was: "
                    + (blogName == null ? 0 : blogName.length()));
        }

        int wordCount = request.getArticle().trim().split("\\s+").length;
        if (wordCount < 1000) {
            throw new IllegalArgumentException(
                    "Article must have at least 1000 words but has: " + wordCount);
        }

        Blog blog = Blog.builder()
                .blogName(blogName)
                .category(request.getCategory())
                .article(request.getArticle())
                .authorId(user.getId())
                .authorName(request.getAuthorName())
                .build();

        return blogRepository.save(blog);
    }

    public void deleteBlog(String blogName, String username) {
        Blog blog = blogRepository.findByBlogName(blogName)
                .orElseThrow(() -> new ResourceNotFoundException("Blog not found: " + blogName));

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));

        if (!blog.getAuthorId().equals(user.getId())) {
            throw new ForbiddenException("You can only delete your own blogs.");
        }

        blogRepository.delete(blog);
    }
}