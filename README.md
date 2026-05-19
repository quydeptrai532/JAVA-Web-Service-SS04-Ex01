Phần 1 – Phân tích logic
Nguyên nhân gốc rễ khiến team frontend nhận về chuỗi [Movie@3a1b2c3d, Movie@4f2e1a0b] thay vì định dạng JSON chuẩn bắt nguồn từ kiểu dữ liệu trả về và cách gọi hàm trong phương thức getMovies().

Cụ thể, vấn đề xuất phát từ dòng code này:

Java
public String getMovies() {
// ...
return movies.toString(); // ← LỖI Ở ĐÂY
}
Có 2 lý do chính tạo ra lỗi này:

Bản chất của phương thức toString() mặc định trong Java:
Khi bạn gọi movies.toString(), Java sẽ in ra danh sách bằng cách gọi tiếp hàm toString() trên từng phần tử Movie bên trong list.
Tuy nhiên, vì class Movie của bạn chưa ghi đè (override) phương thức toString(), Java sẽ sử dụng mặc định phương thức toString() của lớp cha Object. Định dạng mặc định của lớp Object là: TênClass@MãHashCodeHexadecimal (ví dụ: Movie@3a1b2c3d). Đây là địa chỉ băm của đối tượng trong bộ nhớ, hoàn toàn không chứa dữ liệu thực tế (title, genre, rating...) mà frontend cần.

Cản trở quá trình Serialize JSON của Spring Boot:
Spring Boot sử dụng thư viện Jackson để tự động chuyển đổi (serialize) các Java Object thành định dạng JSON. Quá trình này tự động kích hoạt khi bạn trả về một Object (như List<Movie>) từ một hàm được đánh dấu @RestController.
Bằng cách ép kiểu trả về thành String và return movies.toString(), bạn đã chặn đứng cơ chế này. Spring Boot hiểu rằng bạn muốn trả về một chuỗi văn bản thô (plain text), nên nó gửi thẳng chuỗi [Movie@3a1b2c3d, ...] xuống client mà không hề dịch nó qua JSON.

Tóm lại: Lỗi nằm ở việc trả về kiểu String thông qua hàm .toString() thay vì trả về nguyên bản kiểu List<Movie> để Spring Boot tự động làm nhiệm vụ parse ra JSON.