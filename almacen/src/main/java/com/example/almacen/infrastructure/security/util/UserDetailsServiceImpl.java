package com.example.almacen.infrastructure.security.util;

import com.example.almacen.infrastructure.out.entity.UsuarioRoleJpaEntity;
import com.example.almacen.infrastructure.out.repository.UsuarioRoleJpaRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioRoleJpaRepository userRepository;

    public UserDetailsServiceImpl(UsuarioRoleJpaRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UsuarioRoleJpaEntity> userOptional = userRepository.findByUserName(username);
        if(userOptional.isEmpty()) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        UsuarioRoleJpaEntity userEntity = userOptional.get();
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        SimpleGrantedAuthority roleUser = new SimpleGrantedAuthority("ROLE_" + userEntity.getRole());
        authorities.add(roleUser);
        return new User(userEntity.getUserName(), userEntity.getPassword(), authorities);
    }

}
