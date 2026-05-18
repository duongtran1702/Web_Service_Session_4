# PHẦN 1: LÝ THUYẾT & TRANH LUẬN

## 1. So sánh nhanh POST và PUT

| Tiêu chí         | POST                                                    | PUT                                                              |
|:-----------------|:--------------------------------------------------------|:-----------------------------------------------------------------|
| **Mục đích**     | **Tạo mới** tài nguyên. Server tự sinh ID.              | **Tạo mới hoặc Ghi đè** tài nguyên tại một URI/ID cố định.       |
| **Idempotent**   | **Không.** Gửi $N$ lần tạo ra $N$ tài nguyên trùng lặp. | **Có.** Gửi $N$ lần thì hệ thống vẫn chỉ lưu đúng tài nguyên đó. |
| **Khi nào dùng** | Khi Client **chưa biết ID** của tài nguyên.             | Khi Client **đã biết ID** và muốn thay thế tài nguyên đó.        |

---

## 2. Ai đúng? Tại sao?

> **Đồng nghiệp B ĐÚNG.**

**Giải thích ngắn gọn:**
* Nghiệp vụ yêu cầu **"Hệ thống tự sinh orderId"**, nghĩa là Client hoàn toàn không biết trước ID của đơn hàng khi nhấn đặt.
* Theo chuẩn RESTful API, khi tạo mới một tài nguyên mà Server chịu trách nhiệm sinh ID, ta bắt buộc phải dùng phương thức **POST** lên endpoint tập hợp (`/api/v1/orders`).
* **PUT** chỉ dùng khi client chủ động cung cấp một ID cụ thể (ví dụ: `/orders/123`), điều này sai với yêu cầu nghiệp vụ bài toán.