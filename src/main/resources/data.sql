INSERT INTO users (username, email, password_hash, role, created_at)
SELECT 'admin', 'admin@blogsite.com', 'password', 'ADMIN', NOW()
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin');

INSERT INTO blogs (blog_name, category, article, author_id, author_name, created_timestamp)
SELECT
  'Getting Started with Spring Boot Framework',
  'Technology and Programming Tutorials',
  'Spring Boot is a framework built on top of the Spring Framework that simplifies the setup and development of new Spring applications. It removes the need for complex XML configuration by providing sensible defaults and auto-configuration. With Spring Boot, developers can get a REST API running in just a few minutes. The framework uses embedded servers like Tomcat so you do not need to deploy WAR files to an external server. Spring Boot also provides a starter dependency system where you simply add a starter like spring-boot-starter-web to your pom.xml and all required libraries are downloaded automatically. The actuator module gives production-ready features such as health checks and metrics out of the box. Spring Boot is widely adopted in enterprise Java development and is the foundation for microservices architectures. Whether you are building a simple CRUD application or a complex distributed system, Spring Boot provides the tools to do it efficiently.',
  (SELECT id FROM users WHERE username = 'admin'),
  'admin',
  NOW()
WHERE NOT EXISTS (SELECT 1 FROM blogs WHERE blog_name = 'Getting Started with Spring Boot Framework');

INSERT INTO blogs (blog_name, category, article, author_id, author_name, created_timestamp)
SELECT
  'Understanding REST APIs and HTTP Methods Guide',
  'Web Development and Backend Design',
  'REST stands for Representational State Transfer. It is an architectural style for designing networked applications that rely on stateless communication and standard HTTP methods. The four most commonly used HTTP methods in REST are GET, POST, PUT, and DELETE. GET is used to retrieve data and should not modify any server state. POST is used to create a new resource. PUT is used to update an existing resource or create it if it does not exist. DELETE removes a resource from the server. A well-designed REST API uses meaningful URLs that represent resources, for example /users or /blogs/123. HTTP status codes communicate the result of each request. A 200 means success, 201 means a resource was created, 404 means not found, and 400 means the client sent a bad request. REST APIs are stateless, which means the server does not store session information between requests. Each request must contain all the information needed to process it. This makes REST APIs easy to scale horizontally across multiple servers.',
  (SELECT id FROM users WHERE username = 'admin'),
  'admin',
  NOW()
WHERE NOT EXISTS (SELECT 1 FROM blogs WHERE blog_name = 'Understanding REST APIs and HTTP Methods Guide');

INSERT INTO blogs (blog_name, category, article, author_id, author_name, created_timestamp)
SELECT
  'Introduction to Java Programming Language Basics',
  'Java Programming and Software Development',
  'Java is a high-level, object-oriented programming language developed by Sun Microsystems in 1995 and now maintained by Oracle. One of Java most important features is its platform independence. Java code is compiled into bytecode which runs on the Java Virtual Machine. This means the same compiled program can run on Windows, macOS, or Linux without recompilation. Java enforces strong typing which helps catch errors at compile time rather than at runtime. Everything in Java is organized into classes. A class is a blueprint for creating objects that hold both data and behavior. Java supports inheritance, allowing one class to extend another and reuse its code. The language also supports interfaces, which define a contract that classes can implement. Java memory management is handled automatically by the garbage collector, which frees memory occupied by objects that are no longer referenced. The Java ecosystem is very mature with thousands of open source libraries available via Maven or Gradle. Popular frameworks like Spring, Hibernate, and Jakarta EE are all built on Java and are used extensively in enterprise software development around the world.',
  (SELECT id FROM users WHERE username = 'admin'),
  'admin',
  NOW()
WHERE NOT EXISTS (SELECT 1 FROM blogs WHERE blog_name = 'Introduction to Java Programming Language Basics');
