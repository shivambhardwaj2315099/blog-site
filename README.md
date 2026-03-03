# Blog Site

## Prerequisites

| Tool | Required Version |
|------|-----------------|
| Java | 11 |
| Maven | 3.6+ |
| MySQL | 8.0+ |

---

## 1. Database Setup

Create the database (or let Spring Boot create it automatically on first run):

```sql
CREATE DATABASE IF NOT EXISTS blogsite_db;
```

Update the credentials in `src/main/resources/application.properties` if your MySQL setup differs:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/blogsite_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=pass@word1
```

> On first startup, `data.sql` seeds one **admin** user and three sample blogs automatically.

---

## 2. Run the Application

```bash
# From the project root directory
mvn spring-boot:run
```

The server starts on **http://localhost:8080**

### Other useful commands

```bash
# Run tests
mvn test

# Build a JAR
mvn clean package

# Run the JAR
java -jar target/blog-site-0.0.1-SNAPSHOT.jar
```

---

## 3. Seeded Data (ready to use)

| Field    | Value                  |
|----------|------------------------|
| Username | `admin`                |
| Password | `password`             |
| Role     | `ADMIN`                |
| Email    | `admin@blogsite.com`   |

---

## 4. API Endpoints

**Base URL:** `http://localhost:8080/api/v1.0/blogsite`

### US_01 – User Registration & Login

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/user/register` | Register a new user account |
| POST | `/user/login` | Login and get your username + role back |

---

### US_02 – Add a Blog

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/user/blogs/add/{blogname}?username={username}` | Create a new blog (ADMIN only) |

---

### US_03 – Delete a Blog / View My Blogs

| Method | Endpoint | Description |
|--------|----------|-------------|
| DELETE | `/user/delete/{blogname}?username={username}` | Delete a blog (owner only) |
| GET | `/user/getall?username={username}` | Get all blogs belonging to the logged-in user |

---

### US_04 – Search Blogs

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/blogs/info/{category}` | Get all blogs in a category |
| GET | `/blogs/get/{category}/{from}/{to}` | Get blogs in a category within a date range |

---

## 5. Sample Requests

### Register a new user

```bash
curl -X POST http://localhost:8080/api/v1.0/blogsite/user/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "alice",
    "email": "alice@example.com",
    "password": "alice123"
  }'
```

**Response (201 Created):**
```
User registered successfully.
```

**Validation rules:**
- `email` must contain `@` and end with `.com`
- `password` must be alphanumeric and at least 8 characters

---

### Login

```bash
curl -X POST http://localhost:8080/api/v1.0/blogsite/user/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "password"
  }'
```

**Response (200 OK):**
```json
{
  "username": "admin",
  "role": "ADMIN",
  "message": "Login successful. Pass your username in requests that need identity."
}
```

---

### Add a blog (ADMIN only)

> `blogname` in the URL must be **at least 20 characters**.  
> `category` in the body must be **at least 20 characters**.  
> `article` must contain **at least 1000 words**.

```bash
curl -X POST "http://localhost:8080/api/v1.0/blogsite/user/blogs/add/My%20First%20Blog%20Post%20About%20Java?username=admin" \
  -H "Content-Type: application/json" \
  -d '{
    "category": "Technology and Programming Tutorials",
    "authorName": "admin",
    "article": "Java is a high-level programming language... (1000+ words)"
  }'
```

**Response (201 Created):**
```json
{
  "id": 4,
  "blogName": "My First Blog Post About Java",
  "category": "Technology and Programming Tutorials",
  "article": "Java is a high-level programming language...",
  "authorId": 1,
  "authorName": "admin",
  "createdTimestamp": "2026-03-02T10:30:00"
}
```

---

### Delete a blog

```bash
curl -X DELETE "http://localhost:8080/api/v1.0/blogsite/user/delete/Getting%20Started%20with%20Spring%20Boot%20Framework?username=admin"
```

**Response (200 OK):**
```
Blog deleted successfully.
```

---

### Get all blogs by current user

```bash
curl "http://localhost:8080/api/v1.0/blogsite/user/getall?username=admin"
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "blogName": "Getting Started with Spring Boot Framework",
    "category": "Technology and Programming Tutorials",
    "article": "...",
    "authorId": 1,
    "authorName": "admin",
    "createdTimestamp": "2026-03-02T10:00:00"
  }
]
```

---

### Get all blogs in a category

```bash
curl "http://localhost:8080/api/v1.0/blogsite/blogs/info/Technology%20and%20Programming%20Tutorials"
```

**Response (200 OK):** array of blog objects (same structure as above)

---

### Get blogs by category and date range

```bash
curl "http://localhost:8080/api/v1.0/blogsite/blogs/get/Technology%20and%20Programming%20Tutorials/2026-01-01/2026-12-31"
```

> Date format: `yyyy-MM-dd`

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "blogName": "Getting Started with Spring Boot Framework",
    "category": "Technology and Programming Tutorials",
    "article": "...",
    "authorId": 1,
    "authorName": "admin",
    "createdTimestamp": "2026-03-02 10:00:00"
  }
]
```

---

## 6. Error Responses

All errors return a consistent JSON body:

```json
{
  "status": 400,
  "message": "Description of what went wrong"
}
```

| HTTP Status | Cause |
|-------------|-------|
| `400 Bad Request` | Validation failed (e.g. short password, article under 1000 words) |
| `401 Unauthorized` | Wrong password |
| `403 Forbidden` | Non-admin trying to add a blog, or deleting someone else's blog |
| `404 Not Found` | User or blog does not exist |
| `500 Internal Server Error` | Unexpected server-side error |

---

## 7. Authentication Model

This app uses **no JWT tokens**. After logging in, pass your `username` as a query parameter on any request that requires identity:

```
?username=admin
```

The server looks up the user from the database and checks their role or ownership on each request.
