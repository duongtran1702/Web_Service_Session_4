# PHẦN 1: PHÂN TÍCH LOGIC

## 1. Nguyên nhân gốc rễ
Lỗi xuất phát từ dòng lệnh: `return movies.toString();`

* **Cơ chế Java:** Khi gọi `.toString()` trên một `List`, Java sẽ duyệt qua các phần tử và gọi hàm `.toString()` của từng phần tử đó.
* **Hành vi mặc định:** Lớp `Movie` chưa được ghi đè (override) phương thức `toString()`, nên nó sử dụng hàm mặc định của lớp `Object` theo cấu trúc:
  $$\text{Tên\_Class} + \text{"@"} + \text{Mã\_Băm\_Hexadecimal}$$
* **Kết quả:** Trả về một chuỗi văn bản thuần túy (Plain Text) mô tả định danh vùng nhớ, không phải dữ liệu JSON.

---

## 2. Tại sao Frontend không thể parse dữ liệu?
* **Sai Content-Type:** Kiểu trả về là `String` khiến Spring Boot thiết lập HTTP Header `Content-Type: text/plain` thay vì `application/json`, làm client không nhận diện được cấu trúc dữ liệu.
* **Sai cú pháp JSON:** Chuỗi `[Movie@3a1b2c3d, ...]` vi phạm hoàn toàn cú pháp JSON (thiếu dấu ngoặc nhọn `{}`, ngoặc kép `""`, dấu hai chấm `:`). Khi frontend dùng `JSON.parse()`, hệ thống sẽ ném lỗi cú pháp (Syntax Error) và không thể hiển thị lên màn hình.