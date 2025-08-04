package com.example.DigitalWallet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
@RestController
@RequestMapping("/api/cards")
public class CreditCardController {

    @Autowired
    private final CreditCardService service;

    public CreditCardController(CreditCardService service) {
        this.service = service;
    }

    @PostMapping
    public CreditCard saveCard(@RequestBody CreditCard card) {
        System.out.println("Received in controller: " + card);
        return service.addCard(card);
    }

    @GetMapping("/masked")
    public ResponseEntity<List<String>> getMaskedCards() {
        return ResponseEntity.ok(service.getAllMaskedCards());
    }

    @GetMapping("/details")
    public ResponseEntity<?> getFullDetails(
            @RequestParam String pin,
            @RequestParam String last4
    ) {
        CreditCard card = service.getFullDetails(pin, last4);
        if (card == null) {
            return ResponseEntity.status(401).body("Incorrect credentials or card not found");
        }
        return ResponseEntity.ok(card);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CreditCard> updateCard(@PathVariable Long id, @RequestBody CreditCard cardDetails) {
        CreditCard updatedCard = service.updateCard(id, cardDetails);
        if (updatedCard == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedCard);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCard(@PathVariable Long id) {
        if (service.deleteCard(id)) {
            return ResponseEntity.ok().body("Card with ID " + id + " deleted successfully.");
        }
        return ResponseEntity.notFound().build();
    }
}