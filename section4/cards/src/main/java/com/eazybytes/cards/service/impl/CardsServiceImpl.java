package com.eazybytes.cards.service.impl;

import com.eazybytes.cards.constants.CardsConstants;
import com.eazybytes.cards.dto.CardsDto;
import com.eazybytes.cards.entity.Cards;
import com.eazybytes.cards.exception.CardAlreadyExistsException;
import com.eazybytes.cards.exception.ResourceNotFoundException;
import com.eazybytes.cards.mapper.CardsMapper;
import com.eazybytes.cards.repository.CardsRepository;
import com.eazybytes.cards.service.ICardsService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class CardsServiceImpl implements ICardsService {

    private CardsRepository cardsRepository;

    /**
     * @param telephone - Mobile Number of the Customer
     */
    @Override
    public void createCard(String telephone) {
        Optional<Cards> optionalCards= cardsRepository.findByTelephone(telephone);
        if(optionalCards.isPresent()){
            throw new CardAlreadyExistsException("Card already registered with given telephone "+telephone);
        }
        cardsRepository.save(createNewCard(telephone));
    }

    /**
     * @param telephone - Mobile Number of the Customer
     * @return the new card details
     */
    private Cards createNewCard(String telephone) {
        Cards newCard = new Cards();
        long randomCardNumber = 100000000000L + new Random().nextInt(900000000);
        newCard.setCardNumber(Long.toString(randomCardNumber));
        newCard.setTelephone(telephone);
        newCard.setCardType(CardsConstants.CREDIT_CARD);
        newCard.setTotalLimit(CardsConstants.NEW_CARD_LIMIT);
        newCard.setAmountUsed(0);
        newCard.setAvailableAmount(CardsConstants.NEW_CARD_LIMIT);
        return newCard;
    }

    /**
     *
     * @param telephone - Input mobile Number
     * @return Card Details based on a given telephone
     */
    @Override
    public CardsDto fetchCard(String telephone) {
        Cards cards = cardsRepository.findByTelephone(telephone).orElseThrow(
                () -> new ResourceNotFoundException("Card", "telephone", telephone)
        );
        return CardsMapper.mapToCardsDto(cards, new CardsDto());
    }

    /**
     *
     * @param cardsDto - CardsDto Object
     * @return boolean indicating if the update of card details is successful or not
     */
    @Override
    public boolean updateCard(CardsDto cardsDto) {
        Cards cards = cardsRepository.findByCardNumber(cardsDto.getCardNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Card", "CardNumber", cardsDto.getCardNumber()));
        CardsMapper.mapToCards(cardsDto, cards);
        cardsRepository.save(cards);
        return  true;
    }

    /**
     * @param telephone - Input MobileNumber
     * @return boolean indicating if the delete of card details is successful or not
     */
    @Override
    public boolean deleteCard(String telephone) {
        Cards cards = cardsRepository.findByTelephone(telephone).orElseThrow(
                () -> new ResourceNotFoundException("Card", "telephone", telephone)
        );
        cardsRepository.deleteById(cards.getId());
        return true;
    }


}
