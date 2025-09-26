package imomjon.uz.app.login;

import imomjon.uz.app.modules.dtos.req.LoginReq;
import imomjon.uz.app.modules.dtos.req.RegisterReq;
import imomjon.uz.app.modules.dtos.req.UserReq;
import imomjon.uz.app.modules.dtos.res.LoginRes;
import imomjon.uz.app.modules.dtos.res.UserRes;
import imomjon.uz.app.service.interfaces.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

import static imomjon.uz.app.utiles.ApiConstants.*;


@RestController
@RequestMapping(API_PATH + API_VERSION + LOGIN)
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping
    public ResponseEntity<?> login(@RequestBody LoginReq loginReq) {
        try {
            LoginRes loginRes = authService.login(loginReq);
            System.out.println(loginRes.getFirstName()+" "+loginRes.getLastName());
            String redirectUrl = "";
            int size = loginRes.getRoles().size();
            if (size == 0) {
                redirectUrl = "/index.html";
            }/* else if (size == 1) {
                redirectUrl = determineRedirectUrl(loginRes.getRoles());
            }*/ else {
                redirectUrl = "/admin.html";
            }

            return ResponseEntity.ok(Map.of(
                    "token", loginRes.getToken(),
                    "firstName", loginRes.getFirstName(),
                    "lastName", loginRes.getLastName(),
                    "phoneNumber", loginRes.getPhoneNumber(),
                    "email", loginRes.getEmail(),
                    "roles", loginRes.getRoles(),
                    "redirect", redirectUrl
            ));
        } catch (UsernameNotFoundException | BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                    "message", "Telefon raqam yoki parol noto‘g‘ri"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "message", "Tizimda xatolik yuz berdi"
            ));
        }
    }

    private String determineRedirectUrl(List<String> roles) {
        if (roles.contains("ROLE_ADMIN")) {
            return "/adminCabinet.html";
        } else if (roles.contains("ROLE_SUPER_MENTOR")) {
            return "/superMentorCabinet.html";
        } else if (roles.contains("ROLE_MENTOR")) {
            return "/mentorCabinet.html";
        } else {
            return "/studentCabinet.html";
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterReq registerReq) {
        authService.register(registerReq);
        return ResponseEntity.ok().build();
    }

    @SneakyThrows
    @PostMapping(value = "/updateProfile", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> updateProfile(
            @RequestPart("id") String id,
            @RequestPart("firstName") String firstName,
            @RequestPart("lastName") String lastName,
            @RequestPart("phoneNumber") String phoneNumber,
            @RequestPart(value = "password", required = false) String password, // Optional password
            @RequestPart(value = "file", required = false) MultipartFile file) {

        try {
            UserReq userReq = new UserReq(
                    Long.parseLong(id),
                    firstName,
                    lastName,
                    phoneNumber,
                    password
            );

            UserRes userRes = authService.updateUser(userReq, file);

            // Yangilangan foydalanuvchi ma'lumotlarini olish
            String base64Image = file != null ?
                    "data:image/jpeg;base64," + Base64.getEncoder().encodeToString(file.getBytes()) :
                    null;
            return ResponseEntity.ok(Map.of(
                    "id", userRes.getId(),
                    "firstName", userRes.getFirstName(),
                    "lastName", userRes.getLastName(),
                    "phoneNumber", userRes.getPhoneNumber(),
                    "image", base64Image != null ? base64Image : "",
                    "roles", ""
            ));
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body("Noto'g'ri ID formati");
        }
    }

}