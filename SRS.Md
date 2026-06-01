BÀI THỰC HÀNH: HIỆN THỰC HÓA USERDETAILSSERVICE
1. Mục tiêu bài học
   Kiến thức: Hiểu rõ cơ chế tự động truy xuất thông tin người dùng từ Cơ sở dữ liệu (Database) của Spring Security.
   Kỹ năng: * Tự triển khai (Implement) interface UserDetailsService.
   Xử lý ngoại lệ UsernameNotFoundException khi thông tin đăng nhập không hợp lệ.
   Thực hiện thao tác chuyển đổi dữ liệu từ Entity (User) sang định dạng chuẩn của hệ thống bảo mật (UserPrincipal / UserDetails).
2. Bối cảnh dự án
   Tiếp nối bài lab trước, chúng ta đã xây dựng xong bảng User dưới Database và tạo ra lớp đóng gói dữ liệu UserPrincipal. Tuy nhiên, khi một người dùng nhấn nút "Đăng nhập", Spring Security vẫn chưa biết phải chui vào Database bằng cách nào để lấy thông tin.

Nhiệm vụ của bạn trong bài Lab này là xây dựng một "trạm kiểm soát" mang tên UserDetailServiceCustom. Lớp này sẽ trực tiếp gọi xuống Repository để tìm kiếm người dùng trong Database, xử lý các tình huống tài khoản không tồn tại, và cuối cùng giao dữ liệu cho UserPrincipal đóng gói để báo cáo lại cho Spring Security.

3. Yêu cầu kỹ thuật
   Sinh viên thực hiện tuần tự các bước thiết lập mã nguồn sau:

Bước 1: Khởi tạo lớp Dịch vụ (Service)

Tạo class UserDetailServiceCustom nằm trong package security.
Class này bắt buộc phải implement interface UserDetailsService của Spring Security.
Đánh dấu class bằng annotation @Service để Spring Boot đưa vào Application Context và quản lý nó như một Bean.
Bước 2: Tiêm (Inject) Repository

Khai báo thuộc tính UserRepository (đã tạo ở bài trước).
Sử dụng Dependency Injection (thông qua Constructor hoặc @Autowired) để tiêm UserRepository vào lớp dịch vụ này.
Bước 3: Xử lý logic tìm kiếm và chuyển đổi dữ liệu (Mấu chốt)

Thực thi (Override) phương thức duy nhất của interface: loadUserByUsername(String username).
Bên trong phương thức này, thực hiện các bước:
Gọi hàm findByUsername(username) từ UserRepository để tìm người dùng.
Xử lý ngoại lệ: Nếu không tìm thấy người dùng (kết quả null hoặc rỗng), bắt buộc phải ném ra ngoại lệ UsernameNotFoundException kèm theo thông báo (ví dụ: "Không tìm thấy tài khoản: " + username).
Chuyển đổi quyền hạn: Nếu tìm thấy, lấy thuộc tính role của Entity User và chuyển đổi nó thành một đối tượng SimpleGrantedAuthority. Đưa đối tượng này vào một danh sách (List hoặc Set).
Đóng gói và trả về: Khởi tạo đối tượng UserPrincipal (truyền vào Entity User vừa tìm được và danh sách quyền hạn ở trên) rồi return đối tượng này.
4. Hướng dẫn & Lưu ý kỹ thuật
   Khi khởi tạo đối tượng SimpleGrantedAuthority, hãy nhớ lại kiến thức lý thuyết: Phương thức kiểm tra quyền mặc định của Spring Security (như hasRole()) sẽ tự động tìm kiếm tiền tố ROLE_. Do đó, nếu trong Database cột role của bạn chỉ lưu là USER hoặc ADMIN, khi code bạn cần tự động cộng thêm chuỗi này. Ví dụ: new SimpleGrantedAuthority("ROLE_" + user.getRole()).

5. Tiêu chí đánh giá & Nộp bài
   Để hoàn thành bài thực hành, sinh viên yêu cầu thực hiện:

Đảm bảo lớp UserDetailServiceCustom biên dịch thành công, không báo lỗi đỏ.
Logic trả về đối tượng UserPrincipal phải chứa đầy đủ thông tin của đối tượng user và danh sách quyền hạn hợp lệ.
Đẩy (Push) toàn bộ mã nguồn lên Repository trên GitHub.
Dán link GitHub của dự án vào phần nộp bài trên hệ thống LMS để Giảng viên đánh giá.