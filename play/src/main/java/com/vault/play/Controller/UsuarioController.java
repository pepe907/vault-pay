package com.vault.play.Controller;

import com.vault.play.Dto.UsuarioRequest;
import com.vault.play.Dto.UsuarioResponse;
import com.vault.play.Entity.Usuarios;
import com.vault.play.Service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/ver")
    public List<Usuarios> verUsuarios(){
        return usuarioService.verUsuario();
    }

    @GetMapping("/ver/{id}")
    public Usuarios verPorId(@PathVariable Long id){
        return usuarioService.verPorId(id);
    }

    @PostMapping("/crear")
    public ResponseEntity<UsuarioResponse> crearUsuario(@RequestBody UsuarioRequest request) {
        UsuarioResponse response = usuarioService.crearUsuario(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
