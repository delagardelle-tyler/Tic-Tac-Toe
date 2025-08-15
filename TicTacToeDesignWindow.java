package tictactoe;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JApplet;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;


public class TicTacToeDesignWindow  {
	JFrame jFrame=new JFrame();
	private TicTacToeClient client;
	private JLabel[][] blanks;
	private JLabel status;

	public void init() {
		try {
			SwingUtilities.invokeAndWait(new Runnable() {
				@Override
				public void run() {
					client = new TicTacToeClient();
					buildUI();
				}		
			});
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	private void buildUI() {
		jFrame.setSize(400, 400);
		jFrame.setLayout(new BorderLayout());
		
		//North		
		JPanel north = new JPanel();
		north.setLayout(new BoxLayout(north, BoxLayout.X_AXIS));
		
		JButton resetGame = new JButton("Restart Game");
		resetGame.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				resetGameClicked();
			}
		});
		resetGame.setSize(60, 20);
		north.add(Box.createHorizontalGlue());
		north.add(resetGame);
		
		//Center
		JPanel center = new JPanel();
		center.setLayout(new GridLayout(3, 3));
		blanks = new JLabel[3][3];
		for(int y = 0; y < 3; y++) {
			for(int x = 0; x < 3; x++) {
				blanks[x][y] = new JLabel("", JLabel.CENTER);
				(blanks[x][y]).setFont(new Font("monospace", Font.PLAIN, 70));
				int borderLeft = (x == 0 ? 0 : 4);
				int borderRight = (x == 2 ? 0 : 4);
				int borderTop = (y == 0 ? 0 : 4);
				int borderBottom = (y == 2 ? 0 : 4);
				(blanks[x][y]).setBorder(BorderFactory.createMatteBorder(borderTop, borderLeft, borderBottom, borderRight, Color.BLACK));
				
				final int spaceX = x;
				final int spaceY = y;
				(blanks[x][y]).addMouseListener(new MouseAdapter() {
					@Override
					public void mousePressed(MouseEvent e) {
						spaceClicked(spaceX, spaceY);
					}
				});
				
				center.add(blanks[x][y]);
			}
		}
		
		//South
		JPanel south = new JPanel();
		south.setLayout(new BorderLayout());
		
		
		status = new JLabel();
		
		
		south.add(status, BorderLayout.CENTER);
		
		jFrame.add(north, BorderLayout.NORTH);
		jFrame.add(center, BorderLayout.CENTER);
		jFrame.add(south, BorderLayout.SOUTH);
		jFrame.setSize(600,300);
		jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		jFrame.setResizable(false);
		jFrame.setVisible(true);
	}
	
	private void resetGameClicked() {
		client = new TicTacToeClient();
		status.setText("");
		updateGrid();
	}
	

	private void spaceClicked(int x, int y) {
		if(!client.isGameOver()) {
			if(client.isSpaceEmpty(x, y)) {
				if(client.isPlayerXTurn()) {
					client.placeX(x, y);
					status.setText("It is now player O turn");
					
				}
				else {
					client.placeO(x, y);
					status.setText("It is now player X turn");
				}
			}
		}
			updateGrid();
			if(client.isGameOver()) {
				if(client.hasPlayerXWon()) {
					status.setText("Player X has won!");
				}
				else if(client.hasPlayerOWon()) {
					status.setText("Player O has won!");
				}
				else {
					status.setText("It is a tie!");
				}
			}
			
		}
		
		
		//1. Check if game is over
		//2. Before setting a value in space, check if space is already filled or not
		//3. Depending upon whose turn it is, change the status label to whose
		//turn it is next
		//4. Update the space grid
		//5. Check if game is over or not and if it is then who is the winner or it is a tie?
		
		
		
	private void updateGrid() {
		for (int i =0 ; i<3;i++) {
			for (int j=0;j<3;j++) {
				if (client.getSpaces()[i][j] == 1) {
					
				
					blanks[i][j].setText("X");
				}
				else if (client.getSpaces()[i][j] == 2) {
					
					
					blanks[i][j].setText("O");
					}
				else {
					blanks[i][j].setText("");
				}
				
			}
		}
	}
	
		
	}


