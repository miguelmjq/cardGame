// Miguel M Querales
// 10/23
// sets up the gui for blackjack

package com.cardGame;

import javax.imageio.ImageIO;
import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.io.File;
import java.io.IOException;
import java.util.Stack;

@SuppressWarnings("unused")
public class GUI extends JFrame implements ActionListener, MouseListener, MouseMotionListener {

    private Blackjack game;

    private int wins = 0;
    private int losses = 0;

    private boolean roundOver = false;

    public static String IMG_PATH = System.getProperty("user.dir")
            + "/src/main/java/com/cardGame/resources/";

    public GUI(Blackjack game) {

        this.game = game;

        // Create and set up the window
        setTitle("Blackjack");
        setSize(1500, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // This supplies the background
        try {
            Image blackImg = ImageIO.read(
                    new File(IMG_PATH + "background.jpg"));

            setContentPane(new ImagePanel(blackImg));

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Load card back image
        ImageIcon tempCardBackIcon = null;

        try {
            Image back = ImageIO.read(
                    new File(IMG_PATH + "back.png"));

            tempCardBackIcon = new ImageIcon(
                    back.getScaledInstance(100, 140, Image.SCALE_SMOOTH));

        } catch (IOException e) {
            e.printStackTrace();
        }

        final ImageIcon cardBackIcon = tempCardBackIcon;

        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        Container cont = getContentPane();
        cont.setLayout(new BorderLayout(10, 10));

        // Creates dealer area
        JPanel dealerArea = new JPanel(new GridLayout(1, 2, 10, 0));
        dealerArea.setBorder(BorderFactory.createLineBorder(Color.magenta, 2));
        dealerArea.setOpaque(false);
        dealerArea.setPreferredSize(new Dimension(1400, 250));

        // Creates deck area
        JPanel deckArea = new JPanel(new BorderLayout());
        deckArea.setBorder(BorderFactory.createLineBorder(Color.white));
        deckArea.setOpaque(false);

        // Creates dealer cards area
        JPanel dealcardsarea = new JPanel(new BorderLayout());
        dealcardsarea.setBorder(BorderFactory.createLineBorder(Color.white));
        dealcardsarea.setOpaque(false);

        JLabel dealerTitle = new JLabel("dealer", SwingConstants.CENTER);
        dealerTitle.setForeground(Color.white);
        dealerTitle.setFont(new Font("Arial", Font.BOLD, 22));

        dealcardsarea.add(dealerTitle, BorderLayout.NORTH);

        JPanel dealerCardArea = new JPanel(new FlowLayout());
        dealerCardArea.setOpaque(false);

        dealcardsarea.add(dealerCardArea, BorderLayout.CENTER);

        dealerArea.add(deckArea);
        dealerArea.add(dealcardsarea);

        // Creates player card area
        JPanel cardArea = new JPanel(new BorderLayout());
        cardArea.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
        cardArea.setOpaque(false);

        JLabel playerTitle = new JLabel("player", SwingConstants.CENTER);
        playerTitle.setForeground(Color.white);
        playerTitle.setFont(new Font("Arial", Font.BOLD, 22));

        cardArea.add(playerTitle, BorderLayout.NORTH);

        JPanel playerHandArea = new JPanel(new FlowLayout());
        playerHandArea.setOpaque(false);

        cardArea.add(playerHandArea, BorderLayout.CENTER);

        // Creates player total label
        JLabel playerTotalLabel = new JLabel(
                "Player total: 0", SwingConstants.CENTER);

        playerTotalLabel.setForeground(Color.white);
        playerTotalLabel.setFont(new Font("Arial", Font.BOLD, 18));

        cardArea.add(playerTotalLabel, BorderLayout.SOUTH);

        // Creates play area
        JPanel playArea = new JPanel(new GridBagLayout());
        playArea.setBorder(BorderFactory.createLineBorder(Color.pink, 2));
        playArea.setOpaque(false);
        playArea.setPreferredSize(new Dimension(1400, 250));

        // Constraints for buttons
        GridBagConstraints btncon = new GridBagConstraints();
        btncon.gridy = 0;
        btncon.insets = new Insets(10, 15, 10, 15);

        // Creates buttons
        JButton hbtn = new JButton("Hit");
        hbtn.setPreferredSize(new Dimension(140, 60));
        hbtn.setFont(new Font("Arial", Font.BOLD, 20));

        btncon.gridx = 0;
        playArea.add(hbtn, btncon);

        JButton sbtn = new JButton("Stand");
        sbtn.setPreferredSize(new Dimension(140, 60));
        sbtn.setFont(new Font("Arial", Font.BOLD, 20));

        btncon.gridx = 1;
        playArea.add(sbtn, btncon);

        // Creates win/loss counter
        JLabel recordLabel = new JLabel(
                "Wins: 0     Losses: 0", SwingConstants.CENTER);

        recordLabel.setForeground(Color.white);
        recordLabel.setFont(new Font("Arial", Font.BOLD, 18));

        btncon.gridx = 0;
        btncon.gridy = 1;
        btncon.gridwidth = 2;

        playArea.add(recordLabel, btncon);

        // Creates player turn label
        JLabel statusLabel = new JLabel(
                "player turn", SwingConstants.CENTER);

        statusLabel.setForeground(Color.white);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));

        btncon.gridy = 2;
        playArea.add(statusLabel, btncon);

        // Adds everything to the window
        cont.add(dealerArea, BorderLayout.NORTH);
        cont.add(cardArea, BorderLayout.CENTER);
        cont.add(playArea, BorderLayout.SOUTH);

        // Button logic
        hbtn.addActionListener(e -> {

            if (roundOver) {
                return;
            }

            try {
                game.hit(1);

                refreshHands(
                        playerHandArea, dealerCardArea,
                        deckArea, cardBackIcon, playerTotalLabel);

                if (game.getPlayVal() >= 21) {
                    endRound(
                            playerHandArea, dealerCardArea,
                            deckArea, cardBackIcon,
                            playerTotalLabel, recordLabel,
                            statusLabel, hbtn, sbtn);
                }

            } catch (RuntimeException ex) {
                statusLabel.setText("Unable to draw a card.");
            }
        });

        sbtn.addActionListener(e -> {

            endRound(
                    playerHandArea, dealerCardArea,
                    deckArea, cardBackIcon,
                    playerTotalLabel, recordLabel,
                    statusLabel, hbtn, sbtn);
        });

        // Starts the first round
        newRound(
                playerHandArea, dealerCardArea,
                deckArea, cardBackIcon,
                playerTotalLabel, statusLabel, hbtn, sbtn);

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    // deck
    public JLayeredPane drawPile(Stack<Card> stackIn, ImageIcon cardback) {

        JLayeredPane cardpile = new JLayeredPane();
        cardpile.setLayout(null);

        int cardWidth = 100;
        int cardHeight = 140;
        int offset = 3;

        int visibleCards = Math.min(5, stackIn.size());

        cardpile.setPreferredSize(new Dimension(
                cardWidth + Math.max(0, visibleCards - 1) * offset,
                cardHeight + Math.max(0, visibleCards - 1) * offset));

        for (int i = 0; i < visibleCards; i++) {

            JPanel back = new JPanel() {

                @Override
                protected void paintComponent(Graphics g) {

                    super.paintComponent(g);

                    if (cardback != null) {

                        g.drawImage(cardback.getImage(), 0, 0,
                                getWidth(), getHeight(), this);

                    } else {

                        g.setColor(Color.DARK_GRAY);
                        g.fillRect(0, 0, getWidth(), getHeight());

                        g.setColor(Color.WHITE);
                        g.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
                    }
                }
            };

            back.setOpaque(false);
            back.setBounds(i * offset, 0, cardWidth, cardHeight);

            cardpile.add(back, Integer.valueOf(i));
        }

        return cardpile;
    }

    // Refreshes the deck display
    private void refreshDrawPile(
            JPanel deckArea, ImageIcon cardBackIcon) {

        deckArea.removeAll();

        deckArea.add(
                drawPile(game.deck, cardBackIcon), BorderLayout.CENTER);

        deckArea.revalidate();
        deckArea.repaint();
    }

    // Refreshes the player and dealer cards
    private void refreshHands(
            JPanel playerHandArea, JPanel dealerCardArea,
            JPanel deckArea, ImageIcon cardBackIcon,
            JLabel playerTotalLabel) {

        playerHandArea.removeAll();
        dealerCardArea.removeAll();

        // Displays player cards
        for (int i = 0; i < game.playerhand.size(); i++) {

            Card card = game.playerhand.get(i);

            card.show();
            card.repaint();

            playerHandArea.add(card);
        }

        // Displays dealer cards
        for (int i = 0; i < game.dealerhand.size(); i++) {

            Card card = game.dealerhand.get(i);

            // Hides the dealer's second card until the round ends
            if (roundOver || i != 1) {
                card.show();
            } else {
                card.hide();
            }

            card.repaint();

            dealerCardArea.add(card);
        }

        // Updates player total
        playerTotalLabel.setText(
                "Player total: " + game.getPlayVal());

        refreshDrawPile(deckArea, cardBackIcon);

        playerHandArea.revalidate();
        playerHandArea.repaint();

        dealerCardArea.revalidate();
        dealerCardArea.repaint();
    }

    // Starts a new round
    private void newRound(
            JPanel playerHandArea, JPanel dealerCardArea,
            JPanel deckArea, ImageIcon cardBackIcon,
            JLabel playerTotalLabel, JLabel statusLabel,
            JButton hbtn, JButton sbtn) {

        // Moves previous cards into discard
        if (!game.playerhand.isEmpty() || !game.dealerhand.isEmpty()) {
            game.reset();
        }

        roundOver = false;

        hbtn.setEnabled(true);
        sbtn.setEnabled(true);

        statusLabel.setText("player's turn");

        // Deals two cards to each player
        try {

            game.hit(1);
            game.hit(0);

            game.hit(1);
            game.hit(0);

        } catch (RuntimeException e) {

            roundOver = true;

            hbtn.setEnabled(false);
            sbtn.setEnabled(false);

            statusLabel.setText("Could not deal cards: " + e.getMessage());
        }

        refreshHands(
                playerHandArea, dealerCardArea,
                deckArea, cardBackIcon, playerTotalLabel);
    }

    // Finishes the round
    private void endRound(
            JPanel playerHandArea, JPanel dealerCardArea,
            JPanel deckArea, ImageIcon cardBackIcon,
            JLabel playerTotalLabel, JLabel recordLabel,
            JLabel statusLabel, JButton hbtn, JButton sbtn) {

        if (roundOver) {
            return;
        }

        try {

            // Save the player's total before stand resets the hands
            int finalPlayerTotal = game.getPlayVal();

            int result = game.stand();

            roundOver = true;

            // Updates win/loss counters
            if (result == Blackjack.pwin) {

                wins++;
                statusLabel.setText("Player wins!");

            } else if (result == Blackjack.dwin) {

                losses++;
                statusLabel.setText("Dealer wins!");

            } else {

                statusLabel.setText("Push - tie game.");
            }

            recordLabel.setText(
                    "Wins: " + wins + "     Losses: " + losses);

            // Refreshes the display
            refreshHands(
                    playerHandArea, dealerCardArea,
                    deckArea, cardBackIcon, playerTotalLabel);

            // Keeps the final player total visible
            playerTotalLabel.setText(
                    "Player total: " + finalPlayerTotal);

            hbtn.setEnabled(false);
            sbtn.setEnabled(false);

            // Starts a new round after two seconds
            Timer timer = new Timer(2000, e -> {

                newRound(
                        playerHandArea, dealerCardArea,
                        deckArea, cardBackIcon,
                        playerTotalLabel, statusLabel, hbtn, sbtn);
            });

            timer.setRepeats(false);
            timer.start();

        } catch (RuntimeException e) {

            roundOver = true;

            statusLabel.setText(
                    "Could not finish round: " + e.getMessage());

            hbtn.setEnabled(false);
            sbtn.setEnabled(false);
        }
    }

    @Override
    public void mouseMoved(MouseEvent arg0) {

    }

    @Override
    public void mouseClicked(MouseEvent arg0) {

    }

    @Override
    public void mouseEntered(MouseEvent arg0) {

    }

    @Override
    public void mouseExited(MouseEvent arg0) {

    }

    @Override
    public void mousePressed(MouseEvent arg0) {

    }

    @Override
    public void mouseReleased(MouseEvent arg0) {

    }

    @Override
    public void actionPerformed(ActionEvent arg0) {

    }

    @Override
    public void mouseDragged(MouseEvent e) {

    }
}