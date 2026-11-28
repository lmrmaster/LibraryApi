
package net.andrecarbajal.libraryapi.application.service;

import lombok.RequiredArgsConstructor;
import net.andrecarbajal.libraryapi.domain.role.Role;
import net.andrecarbajal.libraryapi.domain.role.RoleRepository;
import net.andrecarbajal.libraryapi.domain.user.User;
import net.andrecarbajal.libraryapi.domain.user.UserDTO;
import net.andrecarbajal.libraryapi.domain.user.UserRecord;
import net.andrecarbajal.libraryapi.domain.user.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserDTO registerUser(UserRecord data) {
        return register(data, "ROLE_USER");
    }

    @Transactional
    public UserDTO registerAdmin(UserRecord data) {
        return register(data, "ROLE_ADMIN");
    }

    private UserDTO register(UserRecord data, String roleName) {
        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        "Required role not found: " + roleName));

        User user = User.builder()
                .username(data.username())
                .password(passwordEncoder.encode(data.password()))
                .roles(Collections.singleton(role))
                .build();

        User savedUser = userRepository.save(user);

        return convertToDTO(savedUser);
    }

    @Transactional(readOnly = true)
    public List<UserDTO> getUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    private UserDTO convertToDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .roles(user.getRoles())
                .build();
    }
}

