package com.example.almacen;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class AlmacenApplication {

    public static void main(String[] args) {
        System.out.println(new BCryptPasswordEncoder().encode("prueba123"));
        SpringApplication.run(AlmacenApplication.class, args);
    }

}
