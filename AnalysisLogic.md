# [Bài tập] Tra Cứu Lịch Sử Đơn Hàng

# Phần A - Báo cáo phân tích và thiết kế

# 1. Phân tích I/O

## Input (Query Parameters từ URL)

Ví dụ URL:

```text
/orders?page=1&size=10&status=DELIVERED&sortBy=createdAt&direction=desc
```

### Các tham số đầu vào

| Parameter | Ý nghĩa |
|---|---|
| page | Số trang hiện tại |
| size | Số lượng đơn hàng mỗi trang |
| status | Trạng thái đơn hàng |
| sortBy | Cột dùng để sắp xếp |
| direction | Kiểu sắp xếp asc/desc |

---

## Output (Dữ liệu trả về View)

Controller cần truyền xuống View:

| Attribute | Ý nghĩa |
|---|---|
| orders | Danh sách đơn hàng |
| currentPage | Trang hiện tại |
| totalPages | Tổng số trang |
| totalItems | Tổng số đơn hàng |
| status | Trạng thái lọc hiện tại |
| sortBy | Cột sắp xếp hiện tại |
| direction | Hướng sắp xếp |

---

# 2. Đề xuất giải pháp

## Sử dụng các thành phần của Spring Data JPA

### Pageable

Dùng để:

- Phân trang dữ liệu

Ví dụ:

```java
PageRequest.of(page, size)
```

---

### Page

Dùng để:

- Chứa dữ liệu phân trang
- Lấy:
  - tổng số trang
  - tổng số phần tử
  - dữ liệu từng trang

---

### Sort

Dùng để:

- Sắp xếp dữ liệu theo cột

Ví dụ:

```java
Sort.by("createdAt").descending()
```

---

# 3. Thiết kế luồng xử lý

## Bước 1

Trình duyệt gửi request:

```text
/orders?page=1&status=DELIVERED
```

---

## Bước 2

Controller nhận Query Parameters:

- page
- size
- status
- sortBy
- direction

---

## Bước 3

Service kiểm tra dữ liệu đầu vào:

### Kiểm tra page

- page < 0
  -> gán về 0

- page > totalPages
  -> gán về trang cuối

---

### Kiểm tra sortBy

Nếu sortBy không hợp lệ:

```text
cot_linh_tinh
```

thì dùng mặc định:

```text
createdAt
```

---

## Bước 4

Service tạo:

```java
Pageable pageable
```

---

## Bước 5

Repository truy vấn Database bằng Spring Data JPA

---

## Bước 6

Controller gắn dữ liệu vào Model

---

## Bước 7

View hiển thị danh sách đơn hàng

---

# 4. Xử lý bẫy dữ liệu

## Bẫy 1 - page âm hoặc vượt giới hạn

Ví dụ:

```text
?page=-5
?page=9999
```

Giải pháp:

- Nếu page < 0:
  ```text
  page = 0
  ```

- Nếu page > totalPages:
  ```text
  page = totalPages - 1
  ```

---

## Bẫy 2 - sortBy không tồn tại

Ví dụ:

```text
?sortBy=cot_linh_tinh
```

Giải pháp:

Dùng mặc định:

```text
createdAt
```

để tránh lỗi hệ thống.