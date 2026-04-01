package com.eduardo.testdevbackjr.services;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

import org.springframework.stereotype.Service;

import com.eduardo.testdevbackjr.dto.login.CreateLoginDto;
import com.eduardo.testdevbackjr.dto.login.LoginResponseDto;
import com.eduardo.testdevbackjr.dto.login.ReportLoginDto;
import com.eduardo.testdevbackjr.dto.login.UpdateLoginDto;
import com.eduardo.testdevbackjr.model.Login;
import com.eduardo.testdevbackjr.model.User;
import com.eduardo.testdevbackjr.repository.LoginRepository;

@Service
public class LoginService {

    private final LoginRepository loginRepository;
    private final UserService userService;

    public LoginService(LoginRepository loginRepository, UserService userService) {
        this.loginRepository = loginRepository;
        this.userService = userService;
    }

    public List<LoginResponseDto> getAll() {
        return ((List<Login>) loginRepository.findAll()).stream()
                .map(this::toResponseDto)
                .toList();
    }

    public Optional<Login> getById(String id) {
        return loginRepository.findById(id);
    }

    public LoginResponseDto create(CreateLoginDto createLoginDto) {

        Optional<User> userExists = userService.getById(createLoginDto.getUserId());
        if (!userExists.isPresent()) {
            throw new RuntimeException("User ID no existe");
        }

        if (createLoginDto.getTipo_movimiento() == 1) {
            Optional<Login> lastLogin = loginRepository.findTopByOrderByFechaDesc();
            if (lastLogin.isPresent() && lastLogin.get().getTipoMovimiento() == 1) {
                throw new RuntimeException("No se puede crear un nuevo login sin cerrar el anterior");
            }
        }

        Login login = new Login();
        login.setId(createLoginDto.getUserId());
        login.setExtension(createLoginDto.getExtension());
        login.setTipoMovimiento(createLoginDto.getTipo_movimiento());
        login.setFecha(LocalDateTime.now());

        return toResponseDto(loginRepository.save(login));
    }

    public LoginResponseDto update(String id, UpdateLoginDto updateLoginDto) {
        Optional<Login> existingLogin = this.getById(id);
        if (!existingLogin.isPresent()) {
            throw new RuntimeException("Login no encontrado");
        }

        Login login = existingLogin.get();
        login.setId(id);
        login.setExtension(updateLoginDto.getExtension()); // solo se puede actualizar la extensión, el tipo de movimiento y la fecha no se pueden modificar
        return toResponseDto(loginRepository.save(login));
    }

    public void delete(String id) {
        Optional<Login> existingLogin = this.getById(id);
        if (!existingLogin.isPresent()) {
            throw new RuntimeException("Login no encontrado");
        }

        loginRepository.deleteById(id);
    }

    public List<ReportLoginDto> getReport() {

        List<User> users = userService.getAll();

        List<ReportLoginDto> report = new ArrayList<>();

        users.stream().forEach((User user) -> {
            ReportLoginDto dto = new ReportLoginDto();
            dto.setUsuario(user.getLogin());
            dto.setNombreCompleto(user.getNombres() + " " + user.getApellido_paterno() + " " + user.getApellido_materno()); // suponiendo que siempre hay un apellido materno, si no, habría que agregar una validación
            dto.setArea(user.getArea().getNombre());

            List<Login> logins = this.loginRepository.findByUserIdOrderByFechaAsc(user.getId());

            Long totalHours = IntStream.iterate(0, i -> i + 2)
                    .limit(logins.size() / 2)
                    .mapToLong(i -> {
                        LocalDateTime loginTime = logins.get(i).getFecha();
                        LocalDateTime logoutTime = logins.get(i + 1).getFecha();
                        return Duration.between(loginTime, logoutTime).toHours();
                    })
                    .sum();
                    
            dto.setTotalHorasTrabajadas(totalHours);
            report.add(dto);
        });

        return report;
    }

    private LoginResponseDto toResponseDto(Login login) {
        LoginResponseDto dto = new LoginResponseDto();
        dto.setId(login.getId());
        dto.setUserId(login.getUser().getId());
        dto.setExtension(login.getExtension());
        dto.setTipoMovimiento(login.getTipoMovimiento());
        dto.setFecha(login.getFecha());
        return dto;
    }

}
