// package your.package.name; // Thay thế bằng tên package của bạn

import javax.swing.*;
import java.awt.*;

/**
 * Lớp chính để chạy chương trình demo.
 * Nó tạo ra một cửa sổ (JFrame) và đặt hai loại nút bấm vào để so sánh.
 */
public class RippleEffectDemo {

    public static void main(String[] args) {
        // Swing không phải là thread-safe. Toàn bộ mã GUI nên được chạy trên
        // Event Dispatch Thread (EDT) để tránh các lỗi hiển thị không mong muốn.
        // SwingUtilities.invokeLater là cách tiêu chuẩn để làm điều này.
        SwingUtilities.invokeLater(() -> {

            // --- 1. TẠO CỬA SỔ CHÍNH (JFrame) ---
            JFrame frame = new JFrame("Giải Mã Hiệu Ứng Gợn Sóng - Java Swing");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Thoát khi đóng cửa sổ
            frame.setSize(800, 400);

            // --- 2. TẠO CÁC NÚT BẤM ---

            // a) Nút Tĩnh: Đây là một JButton thông thường
            JButton staticButton = new JButton("Nút Tĩnh (Click tôi!)");
            staticButton.setFont(new Font("Arial", Font.BOLD, 16));
            staticButton.setBackground(new Color(231, 76, 60)); // Màu đỏ
            staticButton.setForeground(Color.WHITE);
            // staticButton.setFocusPainted(false); // Bỏ viền khi focus

            // b) Nút Gợn Sóng: Sử dụng lớp tùy chỉnh RippleButton chúng ta vừa tạo
            RippleButton rippleButton = new RippleButton("Nút Gợn Sóng (Click tôi!)");
            rippleButton.setFont(new Font("Arial", Font.BOLD, 16));
            rippleButton.setBackground(new Color(39, 174, 96)); // Màu xanh
            rippleButton.setForeground(Color.WHITE);
            // rippleButton.setFocusPainted(false);

            // --- 3. SẮP XẾP CÁC NÚT BẤM LÊN CỬA SỔ ---
            // Sử dụng GridLayout để chia cửa sổ thành 1 hàng, 2 cột với khoảng cách 20px
            frame.setLayout(new GridLayout(1, 2, 20, 20));

            // Thêm hai nút bấm vào cửa sổ
            frame.add(staticButton);
            frame.add(rippleButton);

            // Đặt cửa sổ ra giữa màn hình
            frame.setLocationRelativeTo(null);

            // Hiển thị cửa sổ
            frame.setVisible(true);
        });
    }
}