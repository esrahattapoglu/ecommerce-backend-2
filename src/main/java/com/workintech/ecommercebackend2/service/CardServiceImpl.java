package com.workintech.ecommercebackend2.service;

import com.workintech.ecommercebackend2.dto.request.CardRequestDto;
import com.workintech.ecommercebackend2.dto.response.CardResponseDto;
import com.workintech.ecommercebackend2.entity.Card;
import com.workintech.ecommercebackend2.entity.User;
import com.workintech.ecommercebackend2.exception.ResourceNotFoundException;
import com.workintech.ecommercebackend2.repository.CardRepository;
import com.workintech.ecommercebackend2.repository.UserRepository;
import com.workintech.ecommercebackend2.util.mapper.CardMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;
    private final UserRepository userRepository;
    private final CardMapper cardMapper;

    @Override
    public List<CardResponseDto> getAll(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
        return cardRepository.findByUserId(user.getId())
                .stream()
                .map(cardMapper::toResponseDto)
                .toList();
    }

    @Override
    public CardResponseDto add(CardRequestDto dto, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
        Card card = cardMapper.toEntity(dto, user);
        return cardMapper.toResponseDto(cardRepository.save(card));
    }

    @Override
    public CardResponseDto update(Long id, CardRequestDto dto) {
        Card card = cardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found: " + id));
        cardMapper.updateEntity(card, dto);
        return cardMapper.toResponseDto(cardRepository.save(card));
    }

    @Override
    public void delete(Long id) {
        cardRepository.deleteById(id);
    }
}