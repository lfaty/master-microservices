package com.eazybytes.cards.service;

import com.eazybytes.cards.dto.CardsDto;

public interface ICardsService {

    /**
     *
     * @param telephone - Mobile Number of the Customer
     */
    void createCard(String telephone);

    /**
     *
     * @param telephone - Input mobile Number
     *  @return Card Details based on a given telephone
     */
    CardsDto fetchCard(String telephone);

    /**
     *
     * @param cardsDto - CardsDto Object
     * @return boolean indicating if the update of card details is successful or not
     */
    boolean updateCard(CardsDto cardsDto);

    /**
     *
     * @param telephone - Input Mobile Number
     * @return boolean indicating if the delete of card details is successful or not
     */
    boolean deleteCard(String telephone);

}
