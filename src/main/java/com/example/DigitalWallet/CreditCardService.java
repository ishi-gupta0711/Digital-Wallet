package com.example.DigitalWallet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CreditCardService {

    @Autowired
    private final CreditCardRepository repository;

    public CreditCardService(CreditCardRepository repository) {
        this.repository = repository;
    }

    public List<String> getAllMaskedCards() {
        return repository.findAll().stream()
                .map(CreditCard::maskedInfo)
                .toList();
    }

    public CreditCard getFullDetails(String pin, String last4) {
        Optional<CreditCard> card = repository.findByCardNumberEndingWith(last4);
        if (card.isPresent() && card.get().accessVerified(pin, last4)) {
            return card.get();
        }
        return null;
    }

    public CreditCard addCard(CreditCard card) {
        return repository.save(card);
    }

    public CreditCard updateCard(Long id, CreditCard cardDetails) {
        return repository.findById(id)
                .map(existingCard -> {
                    //existingCard.setCardNumber(cardDetails.getCardNumber());
                    existingCard.setHolderName(cardDetails.getHolderName());
                    existingCard.setCvv(cardDetails.getCvv());
                    existingCard.setPin(cardDetails.getPin());
                    return repository.save(existingCard);
                }).orElse(null);
    }
    public boolean deleteCard(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}