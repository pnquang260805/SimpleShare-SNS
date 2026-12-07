package com.qpn.tumblrclone.service;

import com.nimbusds.jose.JOSEException;
import com.qpn.tumblrclone.DTO.LoginRequest;
import com.qpn.tumblrclone.DTO.LoginResponse;
import com.qpn.tumblrclone.common.JWTUtil;
import com.qpn.tumblrclone.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
//@SpringBootTest // Integration test
public class AuthServiceTest {
    /*
        Khi viết Unit Test thuần (không dùng @SpringBootTest),
        bạn chỉ muốn test riêng lẻ một class cho thật nhanh
        mà không khởi động toàn bộ ứng dụng Spring Boot.
        Vì Spring không chạy nên không có Bean nào được tạo ra,
        dẫn đến @Autowired sẽ bị null

        Để thay thế cho Spring, Mockito cung cấp 2 annotation này:
            @Mock (Đồ giả): Gắn lên các dependency phụ thuộc (như BookRepository).
            Khi test BookService, bạn không muốn kết nối thật xuống Database.
            @Mock tạo ra một BookRepository giả để bạn tự giả lập dữ liệu trả về.

            @InjectMocks (Đồ thật + tự động bơm đồ giả vào):
            Gắn lên chính class bạn đang muốn test (như BookServiceImpl).
            Mockito sẽ tạo một đối tượng BookServiceImpl thật,
            sau đó tự động lấy BookRepository giả (có gắn @Mock)
            nhét vào bên trong nó — làm đúng việc mà @Autowired vẫn làm.
    */
    @Mock // Mock các dependency của class cần test
    JWTUtil jwtUtil;
    @Mock UserService userService;
    @Mock
    PasswordEncoder passwordEncoder;

    @InjectMocks AuthService authService; // Mockito tự tiêm 3 thằng @Mock ở trên vào đây

    @Test
    void loginSuccess() throws JOSEException {
        // 1. Khởi tạo param đầu vào (dùng đối tượng thật, KHÔNG mock DTO)
        String email = "abc@gmail.com";
        LoginRequest request = new LoginRequest();
        request.setEmail(email);
        request.setPassword("12345");
        // Tạo dữ liệu User giả trả về từ DB với 1 số field
        User mockUser = new User();
        mockUser.setUsername(email);
        mockUser.setId(1);
        mockUser.setPassword("encodedPassword123");

        // 2. Giả lập hành vi cho các dependency dựa trên param đầu vào
        when(userService.findByEmail(email)).thenReturn(mockUser);
        when(passwordEncoder.matches(request.getPassword(), "encodedPassword123")).thenReturn(true);
        when(jwtUtil.generateToken(mockUser.getId())).thenReturn("fake-jwt-token");

        // 3. Truyền request vào gọi hàm thật
        LoginResponse response = authService.loginUser(request);

        // 4. Kiểm tra kết quả
        assertThat(response).isNotNull();
        assertThat(response.getToken()).isEqualTo("fake-jwt-token");
        /*Dòng verify(jwtUtil).generateToken(mockUser); của Mockito dùng để kiểm tra hành vi: xác nhận xem trong lúc chạy hàm loginUser(), đối tượng jwtUtil có thực sự được gọi hàm generateToken() với đúng tham số mockUser hay không (mặc định là gọi đúng 1 lần).

        Nếu authService không gọi hàm này, hoặc gọi sai tham số,
        hoặc gọi 2 lần trở lên, dòng verify sẽ báo lỗi (fail test) ngay lập tức.*/
        verify(jwtUtil).generateToken(mockUser.getId());
    }

    @Test
    void testFailed() throws JOSEException {
        // 1. Khởi tạo param đầu vào (dùng đối tượng thật, KHÔNG mock DTO)
        String email = "abc@gmail.com";
        LoginRequest request = new LoginRequest();
        request.setEmail(email);
        request.setPassword("12345");
        // Tạo dữ liệu User giả trả về từ DB với 1 số field
        User mockUser = new User();
        mockUser.setUsername(email);
        mockUser.setId(1);
        mockUser.setPassword("encodedPassword123");
        // Khai báo hành động
        when(userService.findByEmail(email)).thenReturn(mockUser);
        when(passwordEncoder.matches(request.getPassword(), "encodedPassword123")).thenReturn(false);
        // Kiểm tra kết quả
        assertThatThrownBy(() -> authService.loginUser(request))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Incorrect password");
        verify(jwtUtil, never()).generateToken(any());
    }
}
