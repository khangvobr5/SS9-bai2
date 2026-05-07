Phần 1 – Phân tích logic
Vì sao if (guestName == null) không bao giờ chạy?

Nguyên nhân nằm ở cách Spring xử lý annotation @CookieValue.

Giả sử code hiện tại dạng:

@GetMapping("/")
public String home(@CookieValue("guest_name") String guestName, Model model) {
if (guestName == null) {
model.addAttribute("message", "Chào khách lạ");
} else {
model.addAttribute("message", "Chào mừng " + guestName + " trở lại!");
}
return "home";
}
Luồng thực tế khi KHÔNG có cookie:
Request gửi lên không có cookie guest_name

Spring thấy:

@CookieValue("guest_name")

Mặc định required = true

Spring không tìm thấy cookie
→ Ngay lập tức ném lỗi:

MissingRequestCookieException
Kết quả:
Method không được gọi
Code bên trong (bao gồm if (guestName == null)) KHÔNG BAO GIỜ chạy
Kết luận
if (guestName == null) là vô dụng
Vì chương trình đã crash trước khi vào method
Lỗi nằm ở:
@CookieValue mặc định required = true