package com.workintech.ecommercebackend2.controller;

import com.workintech.ecommercebackend2.entity.Role;
import com.workintech.ecommercebackend2.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class RoleController {

    private final RoleRepository roleRepository;

    @GetMapping("/roles")
    public List<Role> getAll() {
        return roleRepository.findAll();
    }
}
