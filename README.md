# VN Provinces API

Ứng dụng Spring Boot cung cấp API tra cứu danh sách Tỉnh/Thành phố và Phường/Xã tại Việt Nam.

## 🚀 Tính năng chính

- **Đồng bộ tự động**: Tự động nạp dữ liệu từ file JSON vào cơ sở dữ liệu khi khởi chạy ứng dụng lần đầu. Nếu file JSON không thay đổi (kiểm tra bằng mã SHA-256), ứng dụng sẽ không nạp lại để tiết kiệm thời gian khởi động.
- **Bảo mật**: Bảo vệ các API bằng khóa `X-API-KEY` ở header.
- **CORS**: Hỗ trợ cấu hình CORS động để cho phép frontend gọi API.
- **Tài liệu API**: Tích hợp Swagger UI để xem và thử nghiệm trực tiếp các API.
- **Health check**: Cung cấp endpoint `/actuator/health` công khai để kiểm tra trạng thái hoạt động.

## ⚙️ Cấu hình (Environment Variables)

Tạo file `.env` ở thư mục gốc hoặc cấu hình các biến môi trường sau:

```env
DB_URL=jdbc:postgresql://localhost:5432/db_name
DB_USERNAME=postgres
DB_PASSWORD=your_password
API_KEY=your_secret_key
ALLOWED_ORIGINS=*
```

## 🏃 Khởi chạy ứng dụng

### Cách 1: Chạy bằng Docker
Khởi chạy cả ứng dụng và database PostgreSQL:
```bash
docker compose up -d --build
```

### Cách 2: Chạy cục bộ bằng Maven
1. Tạo database PostgreSQL trên máy.
2. Cấu hình file `.env` phù hợp.
3. Chạy lệnh:
```bash
./mvnw spring-boot:run
```

## 📖 Các Endpoint API

> **Lưu ý**: Cần truyền Header `X-API-KEY: <khóa_của_bạn>` khi gọi các API tra cứu địa giới.

| Endpoint | Method | Mô tả | Tham số |
| :--- | :--- | :--- | :--- |
| `/api/v1/address/provinces` | `GET` | Lấy danh sách tất cả tỉnh/thành phố | Không |
| `/api/v1/address/province` | `GET` | Lấy thông tin tỉnh/thành theo mã code | `code=01` |
| `/api/v1/address/province` | `GET` | Lấy thông tin tỉnh/thành theo codeName | `codeName=ha_noi` |
| `/api/v1/address/wards` | `GET` | Lấy danh sách phường/xã thuộc tỉnh/thành | `code=01` (mã tỉnh) |
| `/swagger-ui.html` | `GET` | Giao diện Swagger UI (Công khai) | Không |
| `/actuator/health` | `GET` | Endpoint kiểm tra sức khỏe hệ thống (Công khai) | Không |

## 🧪 Chạy thử nghiệm (Unit Tests)

Ứng dụng sử dụng cơ sở dữ liệu H2 in-memory để chạy test độc lập:
```bash
./mvnw test
```
