package com.eazybytes.cards.dto;


import lombok.Data;

@Data
public class CardDto {
    private Long cardId;
    private String mobileNumber;
    private String cardNumber;
    private String cardType;
    private Long totalLimit;
    private Long amountUsed;
    private Long availableAmount;
}
