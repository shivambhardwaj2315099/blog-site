package com.blogsite.blog;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public class BlogSearchResponse {

    private Long   id;
    private String blogName;
    private String category;
    private String article;
    private Long   authorId;
    private String authorName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdTimestamp;

    private BlogSearchResponse() {}

    public Long   getId()               { return id; }
    public String getBlogName()         { return blogName; }
    public String getCategory()         { return category; }
    public String getArticle()          { return article; }
    public Long   getAuthorId()         { return authorId; }
    public String getAuthorName()       { return authorName; }
    public LocalDateTime getCreatedTimestamp() { return createdTimestamp; }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private final BlogSearchResponse obj = new BlogSearchResponse();

        public Builder id(Long id)                           { obj.id = id;           return this; }
        public Builder blogName(String blogName)             { obj.blogName = blogName; return this; }
        public Builder category(String category)             { obj.category = category; return this; }
        public Builder article(String article)               { obj.article = article;  return this; }
        public Builder authorId(Long authorId)               { obj.authorId = authorId; return this; }
        public Builder authorName(String authorName)         { obj.authorName = authorName; return this; }
        public Builder createdTimestamp(LocalDateTime ts)    { obj.createdTimestamp = ts; return this; }

        public BlogSearchResponse build() {
            return obj;
        }
    }
}