package com.workintech.ecommercebackend2.controller;

import com.workintech.ecommercebackend2.dto.request.AddressRequestDto;
import com.workintech.ecommercebackend2.dto.response.AddressResponseDto;
import com.workintech.ecommercebackend2.service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/user/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @GetMapping
    public List<AddressResponseDto> getAll(Principal principal) {
        return addressService.getAll(principal.getName());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AddressResponseDto add(@Valid @RequestBody AddressRequestDto dto,
                                  Principal principal) {
        return addressService.add(dto, principal.getName());
    }

    @PutMapping
    public AddressResponseDto update(@RequestParam Long id,
                                     @Valid @RequestBody AddressRequestDto dto) {
        return addressService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        addressService.delete(id);
    }
}
