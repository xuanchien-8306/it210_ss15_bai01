Phần 1: Phân tích logic
Hai lỗi trong cách đặt tên hàm Derived Query hiện tại
List<Product> findByCategoryAndPriceLessThan(String category, Double maxPrice);
Lỗi 1: Sử dụng LessThan nên chỉ lấy sản phẩm có giá nhỏ hơn maxPrice, trong khi yêu cầu là nhỏ hơn hoặc bằng.
Lỗi 2: Thiếu điều kiện stockQuantity > 0, nên sản phẩm hết hàng vẫn bị trả về.
Test Case chứng minh lỗi
ID	Name	            Category	    Price	        Stock
1	iPhone SE	        Điện thoại	    9.000.000	    5
2	Samsung A55	        Điện thoại	    10.000.000	    10
3	Xiaomi Redmi	    Điện thoại	    8.500.000	    0

Tìm kiếm:   
Category = "Điện thoại"
Max Price = 10.000.000

Kết quả đúng mong muốn:
iPhone SE
Samsung A55

Kết quả code cũ trả về:
iPhone SE
Xiaomi Redmi

Sai vì:
Samsung A55 bị loại do giá bằng 10 triệu.
Xiaomi Redmi hết hàng nhưng vẫn xuất hiện.