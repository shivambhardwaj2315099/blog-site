package com.blogsite.blog;

import com.blogsite.exception.ForbiddenException;
import com.blogsite.exception.ResourceNotFoundException;
import com.blogsite.user.Role;
import com.blogsite.user.User;
import com.blogsite.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BlogCommandServiceTest {

    @Mock private BlogRepository blogRepository;
    @Mock private UserRepository userRepository;

    @InjectMocks
    private BlogCommandService blogCommandService;

    private User adminUser;
    private User regularUser;
    private Blog sampleBlog;

    private static final String VALID_ARTICLE =
            "The quick brown fox jumps over the lazy dog again end. ".repeat(100).trim();

    @BeforeEach
    void setUp() {
        adminUser = User.builder()
                .id(1L).username("admin")
                .email("admin@blogsite.com").passwordHash("password")
                .role(Role.ADMIN).build();

        regularUser = User.builder()
                .id(2L).username("alice")
                .email("alice@example.com").passwordHash("alice123")
                .role(Role.USER).build();

        sampleBlog = Blog.builder()
                .id(10L)
                .blogName("MyBlogNameIsLongEnoughXYZ")
                .category("Technology and Software Engineering Trends")
                .article(VALID_ARTICLE)
                .authorId(1L)
                .authorName("admin")
                .build();
    }

    @Test
    void addBlog_adminUser_savesBlog() {
        BlogCreateRequest req = new BlogCreateRequest();
        req.setCategory("Technology and Software Engineering Trends");
        req.setArticle(VALID_ARTICLE);
        req.setAuthorName("admin");

        when(userRepository.findByUsername("admin")).thenReturn(Optional.of(adminUser));
        when(blogRepository.save(any(Blog.class))).thenReturn(sampleBlog);

        Blog result = blogCommandService.addBlog("MyBlogNameIsLongEnoughXYZ", req, "admin");

        assertNotNull(result);
        verify(blogRepository, times(1)).save(any(Blog.class));
    }

    @Test
    void addBlog_nonAdminUser_throwsForbidden() {
        BlogCreateRequest req = new BlogCreateRequest();
        req.setCategory("Technology and Software Engineering Trends");
        req.setArticle(VALID_ARTICLE);
        req.setAuthorName("alice");

        when(userRepository.findByUsername("alice")).thenReturn(Optional.of(regularUser));

        assertThrows(ForbiddenException.class,
                () -> blogCommandService.addBlog("MyBlogNameIsLongEnoughXYZ", req, "alice"));
    }

    @Test
    void addBlog_shortBlogName_throwsError() {
        BlogCreateRequest req = new BlogCreateRequest();
        req.setCategory("Technology and Software Engineering Trends");
        req.setArticle(VALID_ARTICLE);
        req.setAuthorName("admin");

        when(userRepository.findByUsername("admin")).thenReturn(Optional.of(adminUser));

        assertThrows(IllegalArgumentException.class,
                () -> blogCommandService.addBlog("short", req, "admin"));
    }

    @Test
    void addBlog_tooFewWords_throwsError() {
        BlogCreateRequest req = new BlogCreateRequest();
        req.setCategory("Technology and Software Engineering Trends");
        req.setArticle("only fifty words ".repeat(3).trim());
        req.setAuthorName("admin");

        when(userRepository.findByUsername("admin")).thenReturn(Optional.of(adminUser));

        assertThrows(IllegalArgumentException.class,
                () -> blogCommandService.addBlog("MyBlogNameIsLongEnoughXYZ", req, "admin"));
    }

    @Test
    void deleteBlog_ownerDeletes_success() {
        when(blogRepository.findByBlogName("MyBlogNameIsLongEnoughXYZ"))
                .thenReturn(Optional.of(sampleBlog));
        when(userRepository.findByUsername("admin"))
                .thenReturn(Optional.of(adminUser));

        blogCommandService.deleteBlog("MyBlogNameIsLongEnoughXYZ", "admin");

        verify(blogRepository, times(1)).delete(sampleBlog);
    }

    @Test
    void deleteBlog_nonOwner_throwsForbidden() {
        when(blogRepository.findByBlogName("MyBlogNameIsLongEnoughXYZ"))
                .thenReturn(Optional.of(sampleBlog));
        when(userRepository.findByUsername("alice"))
                .thenReturn(Optional.of(regularUser));

        assertThrows(ForbiddenException.class,
                () -> blogCommandService.deleteBlog("MyBlogNameIsLongEnoughXYZ", "alice"));
    }

    @Test
    void deleteBlog_blogNotFound_throwsNotFound() {
        when(blogRepository.findByBlogName("nonExistentBlog"))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> blogCommandService.deleteBlog("nonExistentBlog", "admin"));
    }
}