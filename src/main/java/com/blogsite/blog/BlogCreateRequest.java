package com.blogsite.blog;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class BlogCreateRequest {

    @NotBlank(message = "Category is required")
    @Size(min = 20, message = "Category must be at least 20 characters")
    private String category;

    @NotBlank(message = "Article is required")
    private String article;

    @NotBlank(message = "Author name is required")
    private String authorName;

    public String getCategory()   { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getArticle()    { return article; }
    public void setArticle(String article) { this.article = article; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
}
