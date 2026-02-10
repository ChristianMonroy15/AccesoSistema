package com.digis01.PracticaAcceso.Service;

import com.digis01.PracticaAcceso.JPA.Usuario;
import com.digis01.PracticaAcceso.Repository.UsuarioRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;


public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(email);

        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado: " + email);
        }

        List<GrantedAuthority> authorities = new ArrayList<>();
        if (usuario.rol.getIdRol() != null) {
            authorities.add(new SimpleGrantedAuthority("ROLE_" + usuario.rol.getNombreRol()));
        }

        return new User(
                usuario.getEmail(),
                usuario.getPassword(),
                true, true, true, true,
                authorities
        );
    }
    
}
