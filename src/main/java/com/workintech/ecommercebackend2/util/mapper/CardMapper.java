package com.workintech.ecommercebackend2.util.mapper;

import com.workintech.ecommercebackend2.dto.request.CardRequestDto;
import com.workintech.ecommercebackend2.dto.response.CardResponseDto;
import com.workintech.ecommercebackend2.entity.Card;
import com.workintech.ecommercebackend2.entity.User;
import org.springframework.stereotype.Component;

@Component
public class CardMapper {

    public CardResponseDto toResponseDto(Card card) {
        return new CardResponseDto(
                card.getId(),
                card.getCardNo(),
                card.getNameOnCard(),
                card.getExpireMonth(),
                card.getExpireYear()
        );
    }

    public Card toEntity(CardRequestDto dto, User user) {
        Card card = new Card();
        card.setCardNo(dto.cardNo());
        card.setNameOnCard(dto.nameOnCard());
        card.setExpireMonth(dto.expireMonth());
        card.setExpireYear(dto.expireYear());
        card.setUser(user);
        return card;
    }

    public void updateEntity(Card card, CardRequestDto dto) {
        if (dto.cardNo() != null) card.setCardNo(dto.cardNo());
        if (dto.nameOnCard() != null) card.setNameOnCard(dto.nameOnCard());
        if (dto.expireMonth() != null) card.setExpireMonth(dto.expireMonth());
        if (dto.expireYear() != null) card.setExpireYear(dto.expireYear());
    }
}
