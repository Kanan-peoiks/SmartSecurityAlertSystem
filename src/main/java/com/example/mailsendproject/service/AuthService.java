package com.example.mailsendproject.service;

import com.example.mailsendproject.user.User;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {
        private static final Logger logger =
            //error, info, warning, debug almaq üçün
        LoggerFactory.getLogger(AuthService.class);
            //AuthService class-ı üçün logger yarat

        private final EmailService emailService;

        private Map<String, User> users = new HashMap<>(); //kiçik bir databaza

        public AuthService(EmailService emailService) {
            this.emailService = emailService;
        }

        @PostConstruct
        public void initUsers() {
            users.put("kenan", new User("kenan", "1234", "kenanshukurzadee@gmail.com"));
        }
        //http://localhost:8080/login?username=kenan&password=1234

        public String login(String username, String password, String ipAddress) {

            User user = users.get(username);    //Mapin içində useri axtarır

            if (user == null) {
                return "User tapılmadı!";
            }

            if (user.isLocked()) {
                return "Hesab bloklanıb!";
            }

            if (!user.getPassword().equals(password)) {

                user.setFail(user.getFail() + 1);

                if (user.getFail() >= 3) {

                    user.setLocked(true);

                    logger.error("3 uğursuz giriş cəhdi! Username: {}, IP: {}", username, ipAddress);

                    emailService.sendSimpleEmail(
                            user.getEmail(),
                            "Hesabınıza şübhəli giriş cəhdi",
                            "Hörmətli " + user.getUsername() +
                                    ", hesabınıza 3 dəfə uğursuz giriş cəhdi edildi. Hesabınız bloklandı."
                    );
                }

                return "Şifrə yanlışdır!";
            }
            user.setFail(0); //GİRİS CEHDİ SIFIRLANSIN

            return "Giriş uğurludur!";
        }
    }
