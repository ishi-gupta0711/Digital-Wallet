package com.example.DigitalWallet;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "credit_card")
public class CreditCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("card_number")
    @Column(name = "card_number")
    private String cardNumber;

    @JsonProperty("holder_name")
    @Column(name = "holder_name")
    private String holderName;

    @JsonProperty("cvv")
    private String cvv;

    @JsonProperty("pin")
    private String pin;

    public String maskedInfo() {
        if (this.cardNumber != null && this.cardNumber.length() > 4) {
            return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4) + " - " + holderName;
        }
        return "Invalid Card - " + holderName;
    }
    public boolean accessVerified(String pin, String last4) {
        if (this.pin == null || this.cardNumber == null) {
            return false;
        }
        return this.pin.equals(pin) && this.cardNumber.endsWith(last4);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }
}