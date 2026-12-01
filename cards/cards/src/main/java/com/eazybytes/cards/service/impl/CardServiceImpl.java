package com.eazybytes.cards.service.impl;

import com.eazybytes.cards.dto.CardDto;
import com.eazybytes.cards.entity.Card;
import com.eazybytes.cards.exception.CardAlreadyExistsException;
import com.eazybytes.cards.exception.ResourceNotFoundException;
import com.eazybytes.cards.mapper.CardMapper;
import com.eazybytes.cards.repository.CardsRepository;
import com.eazybytes.cards.service.CardService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class CardServiceImpl implements CardService {

    private CardsRepository cardsRepository;

    @Override
    public void createCard(String mobileNumber) {
        Card createThis = CardMapper.mapToCard(new Card(), buildCard(mobileNumber));

        if(cardsRepository.findByMobileNumber(mobileNumber).isPresent()){
            throw new CardAlreadyExistsException("Card belonging to number already exists!");
        }
        Card created = cardsRepository.save(createThis);
    }

    @Override
    public CardDto fetchCard(String mobileNumber) {

        Optional<Card> foundCardOptional = cardsRepository.findByMobileNumber(mobileNumber);
        Card foundCard = foundCardOptional.isPresent() ? foundCardOptional.get() : null;
        if(foundCard != null){
            return CardMapper.mapToCardDto(foundCard,new CardDto());
        } else {
            throw new ResourceNotFoundException("Card", "mobileNumber", mobileNumber);
        }
    }

    @Override
    public boolean updateCard(CardDto cardDto) {
        Card newValues = CardMapper.mapToCard(new Card(), cardDto);
        long id = fetchCard(cardDto.getMobileNumber()).getCardId();
        Optional<Card> updateThisOptional = cardsRepository.findById(id);
        if(updateThisOptional.isEmpty()){
            return false;
        } else {
            newValues.setCardId(id);
            cardsRepository.save(newValues);
            return true;
        }
    }

    @Override
    public void deleteCard(String mobileNumber) {
        Optional<Card> deleteThisOptional = cardsRepository.findByMobileNumber(mobileNumber);
        if(deleteThisOptional.isEmpty()){
            throw new ResourceNotFoundException("Card", "Mobile Number", mobileNumber);
        } else{
            Card deleteThis = deleteThisOptional.get();
            cardsRepository.deleteById(deleteThis.getCardId());
        }
    }

    private CardDto buildCard(String mobileNumber){
        CardDto newCard = new CardDto();
        Random cardRandomizer = new Random(System.currentTimeMillis());
        int partialCard = cardRandomizer.nextInt(99999999);
        String cardType = cardRandomizer.nextBoolean() == true ? "DEBIT" : "CREDIT";
        long limit = 12000l;
        long amountUsed = cardRandomizer.nextLong(limit - 1);

        newCard.setCardNumber("60111234" +partialCard);
        newCard.setCardType(cardType);
        newCard.setAmountUsed(amountUsed);
        newCard.setAvailableAmount(limit - amountUsed);
        newCard.setMobileNumber(mobileNumber);
        newCard.setTotalLimit(limit);

        return newCard;
    }
}
