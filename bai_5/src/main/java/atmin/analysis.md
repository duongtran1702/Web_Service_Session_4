# PHẦN 1: THIẾT KẾ API SPEC

| HTTP Method | Endpoint URL                 | Mô tả nghiệp vụ               | Request Body / Param                                        | Response (Thành công)         |
|:------------|:-----------------------------|:------------------------------|:------------------------------------------------------------|:------------------------------|
| `GET`       | `/api/v1/trips`              | Lấy tất cả chuyến xe          | Không                                                       | `200 OK` + List Trips         |
| `GET`       | `/api/v1/trips/{tripId}`     | Xem chi tiết 1 chuyến xe      | `@PathVariable` `tripId`                                    | `200 OK` + Trip Object        |
| `GET`       | `/api/v1/trips/search`       | Tìm chuyến theo tuyến đường   | `@RequestParam` `from`, `to`                                | `200 OK` + List Trips         |
| `POST`      | `/api/v1/tickets`            | Đặt vé mới                    | `@RequestBody` Ticket Data                                  | `201 Created` + Ticket Object |
| `DELETE`    | `/api/v1/tickets/{ticketId}` | Hủy vé đã đặt                 | `@PathVariable` `ticketId`                                  | `200 OK` + Message/Status     |
| `PATCH`     | `/api/v1/tickets/{ticketId}` | Cập nhật thông tin hành khách | `@PathVariable` `ticketId`<br>`@RequestBody` Passenger Data | `200 OK` + Updated Ticket     |

---

# PHẦN 2: GIẢI THÍCH QUYẾT ĐỊNH THIẾT KẾ

### 1. Lý do chọn HTTP Method cho từng Endpoint
* **`GET` (Xem/Tìm kiếm chuyến xe):** Dùng để truy vấn dữ liệu, tuân thủ đặc tính An toàn (Safe) và Đồng nhất (Idempotent) – không làm thay đổi hay phá hủy dữ liệu hệ thống.
* **`POST` (Đặt vé):** Tạo mới hoàn toàn một tài nguyên vé (`Ticket`) và giao quyền sinh ID định danh cho Server quản lý.
* **`DELETE` (Hủy vé):** Đại diện cho hành động loại bỏ quyền sở hữu hoặc hủy bỏ hiệu lực của tài nguyên vé khỏi hệ thống một cách tường minh.
* **`PATCH` (Cập nhật khách hàng):** Thực hiện thay đổi cục bộ (Partial Update) một vài trường thông tin mà không cần ghi đè toàn bộ cấu trúc chiếc vé.

### 2. Điểm phân vân và Quyết định thiết kế
* **Cập nhật thông tin vé (`PUT` vs `PATCH`):**
    * *Phân vân:* `PUT` thay thế toàn bộ tài nguyên, còn `PATCH` cập nhật một phần.
    * *Quyết định:* Chọn **`PATCH`** vì nghiệp vụ chỉ sửa đổi họ tên và số điện thoại của hành khách. Các thông tin cốt lõi khác của vé như `seatNumber` hay `tripId` cần giữ nguyên để tránh bị ghi đè dữ liệu trống từ Client.
* **Hủy vé (`DELETE` vs `PATCH`):**
    * *Phân vân:* Trong DB thực tế, hủy vé thường là chuyển đổi trạng thái (status = `CANCELLED`) bằng `PATCH`, chứ không xóa hẳn bản ghi.
    * *Quyết định:* Chọn **`DELETE`** đứng ở góc độ thiết kế hướng tài nguyên (Resource-oriented). Phương thức `DELETE` giúp truyền tải chính xác hành động "hủy bỏ" một cách ngắn gọn lên Endpoint định danh mà không cần ép Client gửi kèm Body thay đổi trạng thái phức tạp.