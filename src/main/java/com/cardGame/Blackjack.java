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

	// results
	public static final int pwin = 0;
	public static final int dwin = 1;
	public static final int tie = 2;

	// constructor
	public Blackjack() {
		deck = new Stack<>();
		discard = new ArrayDeque<>();

		for (Card.Suit s : Card.Suit.values()) {
			for (int v = 1; v <= 13; v++) {
				deck.push(new Card(v, s));
			}
		}

		shuffle();
	}

	public void shuffle() {

		ArrayList<Card> cards = new ArrayList<>(deck);
		cards.addAll(discard);
		Collections.shuffle(cards);
		deck.clear();
		discard.clear();
		deck.addAll(cards);
	}

	public void reset() {

		discard.addAll(playerhand);
		discard.addAll(dealerhand);
		playerhand.clear();
		dealerhand.clear();
	}

	private Card drawCard() {
		if (deck.empty() && !discard.isEmpty()){
			shuffle();
		}
		return deck.pop();
	}

	public int gethandval(int player) {
		ArrayList<Card> hand = player == 1 ? playerhand:dealerhand;

		int total=0;
		int ace=0;

		for (Card c:hand){
			if (c.value == 1){
				total += 11;
				ace++;
			}
			else if (c.value >=11){
				total +=10;
			}
			else{
				total += c.value;
			}
		}
		
		while (total >21 && ace > 0){
			total -= 10;
			ace--;
		}
		return total;
	}

	 public Card hit(int player) {


        ArrayList<Card> hand = player == 1 ? playerhand : dealerhand;

        Card c = drawCard();

        hand.add(c);

        return c;
    }

	public int stand() {
        int result;

        if (gethandval(1) > 21) {

            result = dwin;

        } else {

            while (gethandval(0) < 17) {

                dealerhand.add(drawCard());
            }

            if (gethandval(0) > 21) {

                result = pwin;

            }

            else if (gethandval(1) > gethandval(0)) {

                result = pwin;

            }

            else if (gethandval(0) > gethandval(1)) {

                result = dwin;

            }

            else {

                result = tie;
            }
        }

        return result;
	}

	public int getDealVal() {
		return gethandval(0);
	}

	public int getPlayVal() {
		return gethandval(1);
	}
}
