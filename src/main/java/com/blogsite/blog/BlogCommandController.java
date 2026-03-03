package com.blogsite.blog;

import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1.0/blogsite/user")
public class BlogCommandController {

    private final BlogCommandService blogCommandService;

    public BlogCommandController(BlogCommandService blogCommandService) {
        this.blogCommandService = blogCommandService;
    }

    @PostMapping("/blogs/add/{blogname}")
    public ResponseEntity<Blog> addBlog(
            @PathVariable("blogname") String blogName,
            @Valid @RequestBody BlogCreateRequest request,
            @RequestParam String username) {

        Blog created = blogCommandService.addBlog(blogName, request, username);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/delete/{blogname}")
    public ResponseEntity<String> deleteBlog(
            @PathVariable("blogname") String blogName,
            @RequestParam String username) {

        blogCommandService.deleteBlog(blogName, username);
        return ResponseEntity.ok("Blog deleted successfully.");
    }
}

