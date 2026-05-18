# PHẦN 1: LÝ THUYẾT & PHÂN TÍCH

## 1. So sánh nhanh @PathVariable và @RequestParam

| Tiêu chí             | @PathVariable                                                                                           | @RequestParam                                                                                                |
|:---------------------|:--------------------------------------------------------------------------------------------------------|:-------------------------------------------------------------------------------------------------------------|
| **Vị trí trên URL**  | Nằm **trực tiếp trong đường dẫn** đại diện cho một phân đoạn (segment) của URL (ví dụ: `/movies/M001`). | Nằm ở **cuối URL**, bắt đầu sau dấu `?` và phân tách bằng dấu `&` (Query Parameter, ví dụ: `?genre=Sci-Fi`). |
| **Mục đích chính**   | Định vị, xác định **một tài nguyên duy nhất** và cụ thể trong hệ thống.                                 | **Lọc, tìm kiếm, phân trang** hoặc sắp xếp danh sách tài nguyên hiện có.                                     |
| **Bản chất RESTful** | Coi tham số là **một phần cấu trúc** tạo nên danh tính của tài nguyên.                                  | Coi tham số là **tùy chọn mở rộng** để thay đổi cách hiển thị của danh sách tài nguyên.                      |

---

## 2. Tại sao không thể hoán đổi? Thiết kế nào chuẩn RESTful hơn?

* **Lý do không hoán đổi:**
    * Nếu dùng `@RequestParam` để lấy chi tiết phim (`/movies?id=M001`), URL này ám chỉ việc "lọc danh sách phim có id là M001" chứ không phải định vị đích danh thực thể.
    * Nếu dùng `@PathVariable` để lọc thể loại (`/movies/Sci-Fi`), hệ thống sẽ hiểu lầm `Sci-Fi` là một ID của một bộ phim cụ thể, gây lỗi logic và phá vỡ cấu trúc phân cấp dữ liệu.
* **Chuẩn RESTful:** Thiết kế URL như đề bài (`/movies/M001` để xem chi tiết và `/movies?genre=Sci-Fi` để lọc) là **hoàn toàn chuẩn xác theo thiết kế RESTful**. URL phải đại diện cho danh từ (tài nguyên), hành động filter/query phải dùng tham số truy vấn.