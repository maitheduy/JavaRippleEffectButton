// package your.package.name; // Thay thế bằng tên package của bạn

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * RippleButton là một lớp JButton tùy chỉnh có khả năng hiển thị
 * hiệu ứng gợn sóng lan tỏa từ vị trí click chuột.
 */
public class RippleButton extends JButton {

    // --- CÁC BIẾN TRẠNG THÁI CỦA HIỆU ỨNG ---

    // Vị trí của cú click chuột, nơi hiệu ứng bắt đầu
    private Point clickPoint;

    // Bán kính hiện tại của gợn sóng. Bắt đầu từ 0 và lớn dần.
    private float rippleRadius = 0;

    // Màu của gợn sóng (màu trắng với độ trong suốt)
    private Color rippleColor = new Color(255, 255, 255, 100);

    // Timer để điều khiển animation, giúp gợn sóng lớn dần theo thời gian.
    private Timer animationTimer;

    /**
     * Hàm khởi tạo (Constructor) cho nút bấm.
     * @param text Dòng chữ sẽ hiển thị trên nút.
     */
    public RippleButton(String text) {
        super(text); // Gọi constructor của lớp cha (JButton) để thiết lập text

        // --- CÀI ĐẶT BỘ LẮNG NGHE SỰ KIỆN CHUỘT ---
        // Đây là nơi chúng ta "giải mã bí mật" - lấy tọa độ click.
        // Tương đương với addEventListener('click', ...) trong JavaScript.
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // 1. Lấy tọa độ của cú click chuột (e.getPoint())
                clickPoint = e.getPoint();

                // 2. Bắt đầu chu trình animation
                startAnimation();
            }
        });
    }

    /**
     * Phương thức này bắt đầu hoặc khởi động lại animation gợn sóng.
     */
    private void startAnimation() {
        // Nếu animation trước đó đang chạy, hãy dừng nó lại.
        if (animationTimer != null && animationTimer.isRunning()) {
            animationTimer.stop();
        }

        // Reset bán kính về 0 cho lần click mới
        rippleRadius = 0;

        // --- CÀI ĐẶT TIMER ĐỂ TẠO ANIMATION ---
        // Timer sẽ được kích hoạt sau mỗi 15ms.
        // Mỗi lần kích hoạt, nó sẽ làm gợn sóng to ra một chút.
        animationTimer = new Timer(15, e -> {
            // Tăng bán kính của gợn sóng lên
            rippleRadius += 4; // Tốc độ lan tỏa của sóng

            // Yêu cầu Swing vẽ lại nút bấm với bán kính mới.
            // Lệnh repaint() sẽ gián tiếp gọi phương thức paintComponent() ở dưới.
            repaint();

            // Nếu sóng đã đủ lớn (lớn hơn đường chéo của nút), dừng animation lại.
            if (rippleRadius > getWidth() * 1.5) {
                animationTimer.stop();
            }
        });

        // Bắt đầu chạy timer
        animationTimer.start();
    }

    /**
     * ĐÂY LÀ PHƯƠNG THỨC QUAN TRỌNG NHẤT.
     * Swing sẽ tự động gọi phương thức này mỗi khi nút bấm cần được vẽ lên màn hình.
     * Chúng ta sẽ ghi đè nó để vẽ thêm hiệu ứng gợn sóng.
     * Tương đương với việc CSS render một phần tử.
     *
     * @param g Đối tượng đồ họa (Graphics) mà chúng ta dùng để vẽ.
     */
    @Override
    protected void paintComponent(Graphics g) {
        // 1. Gọi phương thức của lớp cha để vẽ các thành phần cơ bản của nút
        // (như nền, viền, và chữ). Điều này rất quan trọng!
        super.paintComponent(g);

        // 2. Chỉ vẽ gợn sóng nếu đã có một cú click và animation đang chạy.
        if (clickPoint != null && animationTimer != null && animationTimer.isRunning()) {
            // Ép kiểu Graphics sang Graphics2D để có nhiều công cụ vẽ nâng cao hơn
            Graphics2D g2d = (Graphics2D) g.create();

            // Bật chế độ khử răng cưa để vòng tròn được mượt mà
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Đặt màu vẽ là màu của gợn sóng
            g2d.setColor(rippleColor);

            // Tính toán tọa độ và kích thước để vẽ hình tròn
            int x = clickPoint.x - (int) rippleRadius;
            int y = clickPoint.y - (int) rippleRadius;
            int diameter = (int) rippleRadius * 2;

            // Vẽ một hình oval (ở đây là hình tròn) được tô đầy màu
            g2d.fillOval(x, y, diameter, diameter);

            // Giải phóng tài nguyên đồ họa
            g2d.dispose();
        }
    }
}