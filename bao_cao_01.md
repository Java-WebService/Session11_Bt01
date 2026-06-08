1. Lỗi làm tròn cân nặng: 
   - Quy tắc yêu cầu tính phí cho cả "phân số của kg" (làm tròn lên).
   - Mã nguồn dùng `Math.floor` (làm tròn xuống) nên 1.5kg bị tính thành 1kg, gây thất thoát phí.

2. Lỗi tính khoảng cách và nhảy vọt giá tại điểm biên:
   - Quy tắc: "Dưới 10km không tính thêm phí". 
   - Mã nguồn nhân trực tiếp `distanceKm * đơn_giá` từ km đầu tiên thay vì tính lũy tiến cho phần vượt ngưỡng. Điều này khiến 9.9km có phí bằng 0, nhưng sang 10km phí nhảy vọt lên 50.000 VND.
   - Khoảng giá tại biên 50km bị ngược: Đi 49.9km hết 249.500 VND, nhưng đi 50km chỉ hết 200.000 VND.