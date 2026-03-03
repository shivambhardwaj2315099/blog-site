package com.blogsite.blog;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
public class BlogQueryController {

    private final BlogQueryService blogQueryService;

    public BlogQueryController(BlogQueryService blogQueryService) {
        this.blogQueryService = blogQueryService;
    }

    @GetMapping("/api/v1.0/blogsite/user/getall")
    public ResponseEntity<List<Blog>> getMyBlogs(@RequestParam String username) {
        List<Blog> blogs = blogQueryService.getMyBlogs(username);
        return ResponseEntity.ok(blogs);
    }

    @GetMapping("/api/v1.0/blogsite/blogs/info/{category}")
    public ResponseEntity<List<Blog>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(blogQueryService.getByCategory(category));
    }

    @GetMapping("/api/v1.0/blogsite/blogs/get/{category}/{durationFromRange}/{durationToRange}")
    public ResponseEntity<List<BlogSearchResponse>> getByCategoryAndDuration(
            @PathVariable String category,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate durationFromRange,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate durationToRange) {

        List<BlogSearchResponse> results =
                blogQueryService.getByCategoryAndDateRange(category, durationFromRange, durationToRange);
        return ResponseEntity.ok(results);
    }
}
