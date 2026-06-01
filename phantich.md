1. @RestController
Vai trò: Đây là sự kết hợp giữa hai annotation @Controller và @ResponseBody.

Cơ chế xử lý JSON: Trong các ứng dụng Web truyền thống, @Controller sẽ tìm kiếm và trả về một tên trang HTML (như Thymeleaf hoặc JSP) để hiển thị giao diện. Tuy nhiên, khi gắn @RestController, Spring Boot sẽ hiểu đây là một API thuần túy. Tất cả dữ liệu trả về từ các hàm (Object, List, String...) sẽ được bộ thư viện Jackson tự động chuyển đổi  thành chuỗi dữ liệu dạng JSON và ghi thẳng vào thân của HTTP Response gửi về cho Client di động.

2. @RequestBody
Vai trò: Đón nhận dữ liệu từ phía Client gửi lên.

Cơ chế xử lý JSON: Khi ứng dụng di động gửi một yêu cầu POST với phần thân (Body) chứa chuỗi JSON, @RequestBody sẽ kích hoạt Jackson để giải mã chuỗi JSON đó, tự động ánh xạ các trường dữ liệu vào đúng các thuộc tính tương ứng của một đối tượng Java. Nếu không có annotation này, Spring sẽ tìm dữ liệu ở dạng Form Data truyền thống và các thuộc tính trong DTO của bạn sẽ bị null.

3. ResponseEntity
Vai trò: Đại diện cho toàn bộ phản hồi HTTP (bao gồm cả Http Headers, HTTP Status Code, và Response Body).

Kiểm soát HTTP Status Code: Đối với một API chuyên nghiệp, việc chỉ trả về dữ liệu thô là chưa đủ, ta cần trả về đúng trạng thái kỹ thuật của request thông qua hệ thống mã lỗi HTTP. ResponseEntity cho phép ta cấu hình linh hoạt điều này bằng code.

Khi đăng ký thành công, ta dùng ResponseEntity.status(HttpStatus.CREATED) để trả về mã 201 Created.

Khi tài khoản đã tồn tại, ta dùng ResponseEntity.status(HttpStatus.CONFLICT) để trả về mã 409 Conflict.

Khi sai mật khẩu, ta trả về mã 401 Unauthorized.
Điều này giúp Client di động dễ dàng bắt lỗi và đưa ra thông báo phù hợp cho người dùng.