# Blog Management REST API

A comprehensive RESTful API for managing blog posts, categories, and comments built using Spring Boot. This project demonstrates the implementation of REST APIs, Spring Data JPA, exception handling, validation, pagination, sorting, logging, and API documentation.

---

## 🚀 Features

* CRUD operations for Blog Posts
* CRUD operations for Categories
* CRUD operations for Comments
* RESTful API design
* Spring Data JPA with Hibernate
* Input validation using Bean Validation
* Global exception handling
* Pagination and sorting support
* Custom query methods
* Transaction management with `@Transactional`
* Logging using SLF4J and Logback
* API documentation using Swagger/OpenAPI
* H2 in-memory database support

---

## 🛠️ Technologies Used

* Java 17+
* Spring Boot 3.x
* Spring Web
* Spring Data JPA
* Hibernate
* H2 Database
* Maven
* Lombok
* Swagger/OpenAPI
* SLF4J & Logback

---

## 📂 Project Structure

```text
blog-api/
│── src/main/java/com/blogapi/
│   ├── BlogApiApplication.java
│   ├── controller/
│   │   ├── PostController.java
│   │   ├── CategoryController.java
│   │   └── CommentController.java
│   │
│   ├── service/
│   │   ├── PostService.java
│   │   ├── CategoryService.java
│   │   └── CommentService.java
│   │
│   ├── repository/
│   │   ├── PostRepository.java
│   │   ├── CategoryRepository.java
│   │   └── CommentRepository.java
│   │
│   ├── model/
│   │   ├── entity/
│   │   │   ├── Post.java
│   │   │   ├── Category.java
│   │   │   └── Comment.java
│   │   │
│   │   └── dto/
│   │       ├── PostRequest.java
│   │       ├── PostResponse.java
│   │       └── ApiResponse.java
│   │
│   ├── exception/
│   │   ├── ResourceNotFoundException.java
│   │   └── GlobalExceptionHandler.java
│   │
│   └── config/
│       └── SwaggerConfig.java
│
│── src/main/resources/
│   ├── application.properties
│   ├── application-dev.properties
│   └── application-prod.properties
│
│── src/test/java/com/blogapi/
│
│── docs/
│   └── postman_collection.json
│
│── pom.xml
│── README.md
└── .gitignore
```


---

## 📌 API Endpoints

### Category APIs

| Method | Endpoint               | Description        |
| ------ | ---------------------- | ------------------ |
| GET    | `/api/categories`      | Get all categories |
| GET    | `/api/categories/{id}` | Get category by ID |
| POST   | `/api/categories`      | Create a category  |
| PUT    | `/api/categories/{id}` | Update category    |
| DELETE | `/api/categories/{id}` | Delete category    |

### Post APIs

| Method | Endpoint                           | Description           |
| ------ | ---------------------------------- | --------------------- |
| GET    | `/api/posts`                       | Get all posts         |
| GET    | `/api/posts/{id}`                  | Get post by ID        |
| POST   | `/api/posts`                       | Create a post         |
| PUT    | `/api/posts/{id}`                  | Update post           |
| DELETE | `/api/posts/{id}`                  | Delete post           |
| GET    | `/api/posts/author/{author}`       | Get posts by author   |
| GET    | `/api/posts/category/{categoryId}` | Get posts by category |

### Comment APIs

| Method | Endpoint             | Description       |
| ------ | -------------------- | ----------------- |
| GET    | `/api/comments`      | Get all comments  |
| GET    | `/api/comments/{id}` | Get comment by ID |
| POST   | `/api/comments`      | Create a comment  |
| PUT    | `/api/comments/{id}` | Update comment    |
| DELETE | `/api/comments/{id}` | Delete comment    |

---

## 📖 Swagger Documentation

After running the application, access Swagger UI at:

```text
http://localhost:8081/swagger-ui/index.html
```

---

## 💾 H2 Database Console

Access H2 Console:

```text
http://localhost:8081/h2-console
```

### Database Configuration

```text
JDBC URL: jdbc:h2:mem:blogdb
Username: sa
Password:
```

---

## ▶️ Running the Application

### Clone the Repository

```bash
git clone https://github.com/your-username/blog-api.git
cd blog-api
```

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8081
```

---

## 🧪 Testing

API endpoints can be tested using:

* Postman
* Swagger UI
* cURL

Example:

```bash
curl -X GET http://localhost:8081/api/posts
```

---

## 📸 Sample Features Implemented

✔ CRUD Operations

✔ Validation using `@Valid`

✔ Global Exception Handling

✔ Pagination and Sorting

✔ Custom Queries

✔ Logging with SLF4J

✔ Transaction Management

✔ Swagger/OpenAPI Documentation

---

## 👩‍💻 Author

**Priyanka Solanki**

B.Tech CSE (AI & ML)


---

## 📄 License

This project is developed for educational and learning purposes.
