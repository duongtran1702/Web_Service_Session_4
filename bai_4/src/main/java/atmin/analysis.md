# PHẦN 1: PHÂN TÍCH LỖI (JUNIOR DEV)

Đoạn mã của Junior dev mắc phải **2 lỗi nghiêm trọng** chống lại tiêu chuẩn thiết kế RESTful API:

1. **Sai HTTP Method (Bản chất hành động):**
    * *Lỗi:* Sử dụng `@PostMapping` kết hợp với ID tài nguyên cụ thể (`/{productId}`).
    * *Giải thích:* Theo chuẩn REST, `POST` dùng để tạo mới một tài nguyên và thường tác động lên một tập hợp (Collection path như `/products`). Việc cập nhật/thay thế toàn bộ dữ liệu của một tài nguyên đã biết ID bắt buộc phải sử dụng phương thức **`PUT`** (`@PutMapping`).

2. **Mập mờ và trùng lặp Endpoint:**
    * *Lỗi:* Sử dụng cấu trúc đường dẫn vừa chứa Path Variable vừa nhận Request Body để cập nhật.
    * *Giải thích:* Nếu dùng `POST /products/{productId}`, URL này sẽ phá vỡ tính đồng nhất của hệ thống API. Nó gây khó khăn cho Frontend khi phân biệt đâu là endpoint tạo mới, đâu là endpoint cập nhật và dễ dẫn đến xung đột định tuyến (Routing) trên server nếu cấu hình không chặt chẽ.