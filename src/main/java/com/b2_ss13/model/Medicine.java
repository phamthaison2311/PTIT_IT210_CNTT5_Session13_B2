package com.b2_ss13.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Tại sao Hibernate bắt buộc phải có @Id?
 * Trong thế giới cơ sở dữ liệu quan hệ, mỗi hàng (row) trong một bảng cần một Khóa chính (Primary Key) để định danh duy nhất.
 * Vai trò của @Id: Khi bạn đánh dấu một trường bằng @Id, bạn đang báo cho Hibernate biết đây là thuộc tính đại diện cho khóa chính.
 * Hậu quả: Nếu thiếu @Id, Hibernate sẽ không thể thực hiện các thao tác quản lý vòng đời thực thể
 * (như save, update, delete hoặc tìm kiếm bản ghi cụ thể) vì nó không biết dựa vào đâu để phân biệt giữa các bản ghi khác nhau.
 */

/**
 * Cách cấu hình tên bảng khác với tên Class
 * Mặc định, Hibernate sẽ sử dụng tên Class (PascalCase) để làm tên bảng trong Database. Để thay đổi điều này, chúng ta sử dụng annotation @Table.
 * Cú pháp: @Table(name = "tên_bảng_mong_muốn")
 * Việc sử dụng @Table(name = "medicines") giúp tuân thủ đúng quy định đặt tên của hệ thống (số nhiều, viết thường) mà không cần phải đổi tên Class Java.
 */
@Entity
@Table(name = "medicines")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Medicine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "medicine_name", nullable = false, length = 200)
    private String name;

    @Column(name = "unit")
    private String unit;
}
