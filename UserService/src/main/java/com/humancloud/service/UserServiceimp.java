package com.humancloud.service;

import com.humancloud.DTO.AuthoDto;
import com.humancloud.DTO.UserDto;
import com.humancloud.entity.Users;
import com.humancloud.repository.Userrepo;
import com.humancloud.util.JwtUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserServiceimp implements UserService {

    private final Userrepo userrepo;
    private final PasswordEncoder passwordencode;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    @Transactional
    public UserDto registerUser(UserDto dto) {
        Users user = userrepo.save(toUserEntity(dto));
        return toUserDto(user);
    }

    @Override
    public Map<String, Object> authenticateAndGenerateToken(AuthoDto authdto) {

        if (authdto.getEmail() == null || authdto.getPassword() == null) {
            throw new UsernameNotFoundException("Email or password is missing");
        }

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authdto.getEmail(),
                            authdto.getPassword()
                    )
            );

            Users user = userrepo.findByEmailAndActiveTrue(authdto.getEmail()).get();

            String token = jwtUtil.generateToken(
                    user.getId(),
                    user.getEmail(),
                    user.getRole()
            );

            return Map.of(
                    "Token", token,
                    "user", getPublicProfile(authdto.getEmail())
            );

        } catch (Exception e) {
            throw new RuntimeException("Invalid credentials !!!");
        }
    }

    @Override
    public UserDto getUserById(Long id) {
        Users user = userrepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        UserDto dto =toUserDto(user);
        dto.setPassword(user.getPassword());
        return dto;
    }

    @Override
    @Transactional
    public UserDto updateUser(Long id, UserDto dto) {
        Users existingUser = userrepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        existingUser.setFullName(dto.getFullName());
        existingUser.setEmail(dto.getEmail());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            existingUser.setPassword(passwordencode.encode(dto.getPassword()));
        }

        Users updatedUser = userrepo.save(existingUser);
        return toUserDto(updatedUser);
    }

    @Override
    public void deleteUser(Long id) {
        // old hard delete kept if you still need it
        Users user = userrepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        userrepo.delete(user);
    }

    @Override
    public UserDto searchUserByEmail(String email) {
        Users user = userrepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Active user not found with email: " + email));
        return toUserDto(user);
    }

    @Override
    public void deactivateUser(Long id) {
        Users user = userrepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        user.setActive(false);
        userrepo.save(user);
    }

    private Users toUserEntity(UserDto dto) {
        return Users.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                // .password(passwordencode.encode(dto.getPassword()))
                .role("User")
                .active(true)
                .build();
    }

    public UserDto toUserDto(Users user) {
        return UserDto.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole())
                .active(user.isActive())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }

    public List<UserDto> getUsersByIds(List<Long> ids) {
        return userrepo.findAllById(ids)
                .stream()
                .map(this::toUserDto)
                .toList();
    }

    public UserDto getPublicProfile(String email) {
        Users currentUser;
        if (email == null) {
            currentUser = getCurrentProfile();
        } else {
            currentUser = userrepo.findByEmail(email)
                    .orElseThrow(() -> new UsernameNotFoundException("Profile not found with email: " + email));
        }

        return UserDto.builder()
                .id(currentUser.getId())
                .fullName(currentUser.getFullName())
                .email(currentUser.getEmail())
                .role(currentUser.getRole())
                .active(currentUser.isActive())
                .createdAt(currentUser.getCreatedAt())
                .updatedAt(currentUser.getUpdatedAt())
                .build();
    }

    public Users getCurrentProfile() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return userrepo.findByEmail(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("Profile not found with email: " + authentication.getName()));
    }
    public void activateUser(Long id) {
        Users user = userrepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setActive(true);
        userrepo.save(user);
    }

    public List<UserDto> getAllUsers() {
        List<Users> users = userrepo.findAll();

        return users.stream()
                .map(this::toUserDto)
                .toList();
    }
}