package com.api.estacionamento.services;

import com.api.estacionamento.dtos.UsuarioDto;
import com.api.estacionamento.models.Usuario;
import com.api.estacionamento.repositories.UsuarioRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    private static UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public static List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario create(UsuarioDto dto){
        Usuario usuario = new Usuario();
        BeanUtils.copyProperties(dto, usuario);
        usuario.setNome(dto.getNome());
        usuario.setCpf(dto.getCpf());
        usuario.setTelefone(dto.getTelefone());
        return usuarioRepository.save(usuario);
    }

}
