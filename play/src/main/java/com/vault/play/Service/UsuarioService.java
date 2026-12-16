package com.vault.play.Service;

import com.vault.play.Dto.UsuarioRequest;
import com.vault.play.Dto.UsuarioResponse;
import com.vault.play.Entity.Cuenta;
import com.vault.play.Entity.Usuarios;
import com.vault.play.Repository.CuentaRepository;
import com.vault.play.Repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final CuentaRepository cuentaRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, CuentaRepository cuentaRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.cuentaRepository = cuentaRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    public List<Usuarios> verUsuario() {
        return usuarioRepository.findAll();
    }

    public Usuarios verPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    @Transactional
    public UsuarioResponse crearUsuario(UsuarioRequest request) {

        String nuevoPassword = bCryptPasswordEncoder.encode(request.getPassword());
        Usuarios usuario = Usuarios.builder()
                .nombre(request.getNombre())
                .email(request.getEmail())
                .password(nuevoPassword)
                .build();

        Usuarios usuarioGuardado = usuarioRepository.save(usuario);

        int numeroCuenta = generarNumeroCuentaUnico();

        Cuenta cuenta = new Cuenta();
        cuenta.setUsuarios(usuarioGuardado);
        cuenta.setNumeroCuenta(numeroCuenta);
        cuenta.setSaldo(BigDecimal.ZERO);
        cuenta.setDeposito(BigDecimal.ZERO);

        Cuenta cuentaGuardada = cuentaRepository.save(cuenta);

        return new UsuarioResponse(
                usuarioGuardado.getId(),
                usuarioGuardado.getNombre(),
                usuarioGuardado.getEmail(),
                cuentaGuardada.getId(),
                cuentaGuardada.getNumeroCuenta(),
                cuentaGuardada.getSaldo()
        );
    }

    private int generarNumeroCuentaUnico() {
        int numero;
        do {
            numero = ThreadLocalRandom.current().nextInt(100_000_000, 999_999_999);
        } while (cuentaRepository.existsByNumeroCuenta(numero));
        return numero;
    }

    @Transactional
    public Usuarios editarUsuario(Long id, Usuarios usuario) {
        Usuarios existente = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        existente.setEmail(usuario.getEmail());
        existente.setNombre(usuario.getNombre());

        return usuarioRepository.save(existente);
    }

    @Transactional
    public void eliminarUsuario(Long id) {
        Usuarios existente = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuarioRepository.delete(existente);
    }
}