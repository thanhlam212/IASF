# Exam Attendant Application
**IASF Module Test Practical | Spring Framework**

---

## Yêu cầu hệ thống
- Java 17+
- Maven 3.6+
- MySQL 8.0+

---

## Cách chạy

### Bước 1: Tạo database
Mở MySQL và chạy file SQL:
```sql
source src/main/resources/init.sql
```
Hoặc chỉ cần tạo database:
```sql
CREATE DATABASE exam_db;
```
*(Spring JPA sẽ tự tạo bảng khi chạy lần đầu)*

### Bước 2: Cấu hình database
Mở `src/main/resources/application.properties` và sửa:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### Bước 3: Build và chạy
```bash
mvn spring-boot:run
```

### Bước 4: Mở trình duyệt
Truy cập: http://localhost:8080

---

## Cấu trúc project
```
src/main/java/com/example/examattendant/
├── controller/
│   └── ExamController.java      # Xử lý request
├── model/
│   └── Exam.java                # Entity
├── repository/
│   └── ExamRepository.java      # Data access
├── service/
│   ├── ExamService.java         # Interface
│   └── ExamServiceImpl.java     # Implementation
└── ExamAttendantApplication.java

src/main/resources/
├── templates/
│   ├── home.html                # [2p]   Trang chủ
│   ├── exam-list.html           # [6.5p] Danh sách exam
│   ├── exam-detail.html         # [2.5p] Chi tiết exam
│   └── exam-form.html           # [11.5p] Form tạo mới
├── application.properties
└── init.sql
```

---

## Điểm số
| Chức năng | Điểm |
|---|---|
| Home Page (2 nav links + image) | 2p |
| View Exam Details (id, name, duration, desc, timestamps) | 2.5p |
| Delete Exam + redirect | 3p |
| Back Home link | 0.5p |
| Create New Exam link | 0.5p |
| Required fields validation (name + description) | 3p |
| Duration validation (required + positive) | 1p |
| Cancel button | 0.5p |
| Submit: unique name + auto ID + auto timestamps | 7p |
| **Tổng** | **20p** |
