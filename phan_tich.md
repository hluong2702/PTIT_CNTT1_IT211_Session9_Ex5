# Phân tích JSON Log so với Text Log

1. JSON log có cấu trúc theo cặp key-value (ví dụ `level`, `timestamp`, `requestId`, `errorCode`) nên ELK/Datadog có thể parse trực tiếp từng trường để filter, aggregate và dựng dashboard theo thời gian thực mà không cần regex phức tạp như text log.

2. JSON log nhất quán schema giữa các service, giúp truy vấn liên service chính xác hơn (ví dụ tìm toàn bộ lỗi theo `requestId` hoặc thống kê theo `serviceName`), giảm sai lệch dữ liệu khi định dạng text của từng team khác nhau.
