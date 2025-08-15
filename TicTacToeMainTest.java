package tictactoe;

import static org.junit.Assert.*;

import org.junit.Test;

public class TicTacToeMainTest {
	TicTacToeMain ttm = new TicTacToeMain();
	@Test
	public void test() {
		try {
			ttm.main(null);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
