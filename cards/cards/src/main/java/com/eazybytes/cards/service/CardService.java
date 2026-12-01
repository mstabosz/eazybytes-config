package com.eazybytes.cards.service;

import com.eazybytes.cards.dto.CardDto;

public interface CardService {
    public void createCard(String mobileNumber);
    public CardDto fetchCard(String mobileNumber);
    public boolean updateCard(CardDto cardDto);
    public void deleteCard(String mobileNumber);
}
