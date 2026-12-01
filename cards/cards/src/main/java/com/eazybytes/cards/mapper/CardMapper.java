package com.eazybytes.cards.mapper;

import com.eazybytes.cards.dto.CardDto;
import com.eazybytes.cards.entity.Card;

public class CardMapper {
    public static Card mapToCard(Card mappedCard, CardDto cardDto){
        mappedCard.setCardId(cardDto.getCardId());
        mappedCard.setMobileNumber(cardDto.getMobileNumber());
        mappedCard.setCardNumber(cardDto.getCardNumber());
        mappedCard.setCardType(cardDto.getCardType());
        mappedCard.setTotalLimit(cardDto.getTotalLimit());
        mappedCard.setAmountUsed(cardDto.getAmountUsed());
        mappedCard.setAvailableAmount(cardDto.getAvailableAmount());

        return mappedCard;
    }

    public static CardDto mapToCardDto(Card card, CardDto mappedCardDto){
        mappedCardDto.setCardId(card.getCardId());
        mappedCardDto.setMobileNumber(card.getMobileNumber());
        mappedCardDto.setCardNumber(card.getCardNumber());
        mappedCardDto.setCardType(card.getCardType());
        mappedCardDto.setTotalLimit(card.getTotalLimit());
        mappedCardDto.setAmountUsed(card.getAmountUsed());
        mappedCardDto.setAvailableAmount(card.getAvailableAmount());

        return mappedCardDto;
    }
}
