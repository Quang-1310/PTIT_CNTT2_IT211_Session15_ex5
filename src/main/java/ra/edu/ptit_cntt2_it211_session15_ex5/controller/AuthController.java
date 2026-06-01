package ra.edu.ptit_cntt2_it211_session15_ex5.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ptit_cntt2_it211_session15_ex5.model.dto.AuthRequestDTO;
import ra.edu.ptit_cntt2_it211_session15_ex5.model.dto.AuthResponseDTO;


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final PasswordEncoder passwordEncoder;

    private static final Map<String, String> mockDatabase = new ConcurrentHashMap<>();

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@RequestBody AuthRequestDTO registerDTO) {
        String username = registerDTO.getUsername();
        String password = registerDTO.getPassword();

        if (mockDatabase.containsKey(username)) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(new AuthResponseDTO(false, "Tên đăng nhập đã tồn tại trên hệ thống!", null));
        }

        String encryptedPassword = passwordEncoder.encode(password);
        mockDatabase.put(username, encryptedPassword);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new AuthResponseDTO(true, "Đăng ký tài khoản QuickPay thành công!", username));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody AuthRequestDTO loginDTO) {
        String username = loginDTO.getUsername();
        String rawPassword = loginDTO.getPassword();

        if (!mockDatabase.containsKey(username)) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponseDTO(false, "Thông tin đăng nhập không chính xác!", null));
        }

        String encryptedPassword = mockDatabase.get(username);

        if (!passwordEncoder.matches(rawPassword, encryptedPassword)) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponseDTO(false, "Thông tin đăng nhập không chính xác!", null));
        }

        return ResponseEntity
                .ok(new AuthResponseDTO(true, "Đăng nhập vào hệ thống QuickPay thành công!", username));
    }
}
