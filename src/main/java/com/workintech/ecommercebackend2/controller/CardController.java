package com.workintech.ecommercebackend2.controller;

import com.workintech.ecommercebackend2.dto.request.CardRequestDto;
import com.workintech.ecommercebackend2.dto.response.CardResponseDto;
import com.workintech.ecommercebackend2.service.CardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/user/card")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @GetMapping
    public List<CardResponseDto> getAll(Principal principal) {
        return cardService.getAll(principal.getName());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CardResponseDto add(@Valid @RequestBody CardRequestDto dto,
                               Principal principal) {
        return cardService.add(dto, principal.getName());
    }

    @PutMapping
    public CardResponseDto update(@RequestParam Long id,
                                  @Valid @RequestBody CardRequestDto dto) {
        return cardService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        cardService.delete(id);
    }
}
