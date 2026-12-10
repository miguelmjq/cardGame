package com.cardGame;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Queue;
import java.util.Stack;

public class Blackjack {

    public Stack<Card> deck;
    public Queue<Card> discard;

    public ArrayList<Card> playerhand = new ArrayList<Card>();
    public ArrayList<Card> dealerhand = new ArrayList<Card>();

    // Game results
    public static final int pwin = 0;
    public static final int dwin = 1;
    public static final int tie = 2;

    // Constructor
    public Blackjack() {

        deck = new Stack<>();
        discard = new ArrayDeque<>();

        // Create all 52 cards
        for (Card.Suit suit : Card.Suit.values()) {

            for (int value = 1; value <= 13; value++) {

                deck.push(new Card(value, suit));
            }
        }

        shuffle();
    }

    // Shuffles the deck and adds cards from the discard pile
    public void shuffle() {

        ArrayList<Card> cards = new ArrayList<>(deck);

        cards.addAll(discard);

        Collections.shuffle(cards);

        deck.clear();
        discard.clear();

        deck.addAll(cards);
    }

    // Moves both hands into the discard pile
    public void reset() {

        discard.addAll(playerhand);
        discard.addAll(dealerhand);

        playerhand.clear();
        dealerhand.clear();
    }

    // Draws a card from the deck
    private Card drawCard() {

        // Refill the deck if it is empty
        if (deck.empty() && !discard.isEmpty()) {

            shuffle();
        }

        // Make sure cards are available
        if (deck.empty()) {

            throw new IllegalStateException("no cards");
        }

        return deck.pop();
    }

    // Calculates the value of a hand
    // 0 = Dealer
    // 1 = Player
    public int gethandval(int player) {


        ArrayList<Card> hand = player == 1 ? playerhand : dealerhand;

        int total = 0;
        int aces = 0;

        for (Card c : hand) {

            // Ace initially counts as 11
            if (c.value == 1) {

                total += 11;
                aces++;

            }

            // Jack, Queen, and King count as 10
            else if (c.value >= 11 && c.value <= 13) {

                total += 10;

            }

            // Number cards keep their value
            else {

                total += c.value;
            }
        }

        // Change Aces from 11 to 1 if the hand exceeds 21
        while (total > 21 && aces > 0) {

            total -= 10;
            aces--;
        }

        return total;
    }

    // Draws a card for the selected player
    // 0 = Dealer
    // 1 = Player
    public Card hit(int player) {


        ArrayList<Card> hand = player == 1 ? playerhand : dealerhand;

        Card c = drawCard();

        hand.add(c);

        return c;
    }

    // Dealer plays and determines the winner
    public int stand() {

        int result;

        // Player loses if their hand exceeds 21
        if (gethandval(1) > 21) {

            result = dwin;

        } else {

            // Dealer draws until reaching at least 17
            while (gethandval(0) < 17) {

                dealerhand.add(drawCard());
            }

            // Dealer loses if their hand exceeds 21
            if (gethandval(0) > 21) {

                result = pwin;

            }

            // Player has the higher hand
            else if (gethandval(1) > gethandval(0)) {

                result = pwin;

            }

            // Dealer has the higher hand
            else if (gethandval(0) > gethandval(1)) {

                result = dwin;

            }

            // Both hands are equal
            else {

                result = tie;
            }
        }

        // Do not reset here.
        // The GUI needs the hands to display the final cards.

        return result;
    }

    // Returns the dealer's hand value
    public int getDealVal() {

        return gethandval(0);
    }

    // Returns the player's hand value
    public int getPlayVal() {

        return gethandval(1);
    }

    // Checks whether all cards have been used
    public boolean isempt() {

        return deck.isEmpty() && discard.isEmpty();
    }
}