//Miguel M Querales
//10/23
// sets up the gui for blackjack

package com.cardGame;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.LineBorder;
                         
import java.awt.color.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;
import java.util.Stack;

@SuppressWarnings("unused")
public class GUI extends JFrame implements ActionListener, MouseListener, MouseMotionListener {
	private Blackjack game;
	
	private int wins = 0;
	private int losses = 0;

	private boolean roundOver = false;

	public static String IMG_PATH = System.getProperty("user.dir") + "/src/main/java/com/cardGame/resources/";


	public GUI(Blackjack game){
		this.game = game;

		//window setup
		setSize(1500,800);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		//background
		try {
			Image background = ImageIO.read(new File(IMG_PATH+"background.jpg"));

			setContentPane(new ImagePanel(background));
		} catch (IOException e) {
			e.printStackTrace();
		}

		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);

        Container cont = getContentPane();
        cont.setLayout(new BorderLayout(10, 10));

	    //dealer stuff
        JPanel dealerArea = new JPanel(new GridLayout(1, 2, 10, 0));
        dealerArea.setBorder(BorderFactory.createLineBorder(Color.magenta, 2));
        dealerArea.setOpaque(false);
        dealerArea.setPreferredSize(new Dimension(1400, 250));

        //deck stuff 
        JPanel deckArea = new JPanel(new BorderLayout());
        deckArea.setBorder(BorderFactory.createLineBorder(Color.white));
        deckArea.setOpaque(false);
		

 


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
