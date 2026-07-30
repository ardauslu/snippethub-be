package com.snippethub.user;

import com.snippethub.shared.AuthenticatedUser;
import com.snippethub.shared.BadRequestException;
import com.snippethub.shared.ResourceNotFoundException;
import com.snippethub.user.internal.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * User modulunun disariya acik servisi. Diger moduller (snippet, engagement)
 * kullaniciyla ilgili bilgiye sadece bu servis uzerinden erisir.
 */
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public AuthResult register(String username, String email, String rawPassword, String displayName) {
        if (userRepository.existsByUsername(username)) {
            throw new BadRequestException("Bu kullanici adi zaten alinmis: " + username);
        }
        if (userRepository.existsByEmail(email)) {
            throw new BadRequestException("Bu e-posta zaten kayitli: " + email);
        }
        User user = new User(username, email, passwordEncoder.encode(rawPassword), displayName);
        userRepository.save(user);
        String token = jwtService.generateToken(user.getId(), user.getUsername());
        return new AuthResult(token, toAuthenticatedUser(user));
    }

    @Transactional(readOnly = true)
    public AuthResult login(String username, String rawPassword) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BadRequestException("Kullanici adi veya sifre hatali"));
        if (!passwordEncoder.matches(rawPassword, user.getPasswordHash())) {
            throw new BadRequestException("Kullanici adi veya sifre hatali");
        }
        String token = jwtService.generateToken(user.getId(), user.getUsername());
        return new AuthResult(token, toAuthenticatedUser(user));
    }

    @Transactional(readOnly = true)
    public AuthenticatedUser getById(Long id) {
        return userRepository.findById(id)
                .map(this::toAuthenticatedUser)
                .orElseThrow(() -> new ResourceNotFoundException("Kullanici bulunamadi: " + id));
    }

    private AuthenticatedUser toAuthenticatedUser(User user) {
        return new AuthenticatedUser(user.getId(), user.getUsername(), user.getEmail());
    }

    public record AuthResult(String token, AuthenticatedUser user) {
    }
}
