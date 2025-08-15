package tictactoe;

import static org.junit.Assert.*;

import org.junit.Test;

public class TicTacToeClientTest {
	TicTacToeClient ttc =  new TicTacToeClient();
	@Test
	public void test() {
		ttc.hasPlayerOWon();
		ttc.hasPlayerXWon();
		ttc.isGameOver();
		ttc.isPlayerOTurn();
		ttc.isPlayerXTurn();
		ttc.isSpaceEmpty(0, 0);
		ttc.isSpaceO(0, 0);
		ttc.isSpaceX(0,0);
		ttc.isxTurn();
		ttc.placeO(0, 0);
		ttc.placeX(0, 0);
		ttc.setxTurn(false);
		
	}

}
