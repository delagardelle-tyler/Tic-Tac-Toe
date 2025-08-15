package tictactoe;


public class TicTacToeClient {
	private boolean xTurn;

	private int[][] spaces;

	private CommandManager commandManager;
	
	
	public TicTacToeClient() {
		spaces = new int[3][3];
		setxTurn(true);
		commandManager = new CommandManager();
	}
	
	
	public boolean isPlayerXTurn() {
		return isxTurn();
	}
	
	public boolean isPlayerOTurn() {
		return !isxTurn();
	}
	

	public void placeX(int row, int col) {
		commandManager.executeCommand(new xCommand(this, row, col));
	}
	
	
	public void placeO(int row, int col) {
		commandManager.executeCommand(new oCommand(this, row, col));
	}
	
	
	public boolean isSpaceEmpty(int row, int col) {
		return (getSpaces()[row][col] == 0);
	}
	
	public boolean isSpaceX(int row, int col) {
		return (getSpaces()[row][col] == 1);
	}
	
	public boolean isSpaceO(int row, int col) {
		return (getSpaces()[row][col] == 2);
	}
	
	public boolean hasPlayerXWon() {
		
		for (int i = 0;i<3;i++) {
			if (isSpaceX(i,0) && isSpaceX(i,1) && isSpaceX(i,2)) {
				
				return true;
			}
			
		}
		for (int j = 0;j<3;j++) {
			if (isSpaceX(0,j) && isSpaceX(1,j) && isSpaceX(2,j)) {
				
				return true;
			}
		}
		if ((isSpaceX(0,0) && isSpaceX(1,1) && isSpaceX(2,2)) || (isSpaceX(0,2) && isSpaceX(1,1) && isSpaceX(2,0))) {
			
			return true;
		}
			
			
	//check for lines
		//if exists return true;
		//else
		return false;
	}
	
	public boolean hasPlayerOWon() {
		for (int i = 0;i<3;i++) {
			if (isSpaceO(i,0) && isSpaceO(i,1) && isSpaceO(i,2)) {
				
				return true;
			}
			
		}
		for (int j = 0;j<3;j++) {
			if (isSpaceO(j,0) && isSpaceO(j,1) && isSpaceO(j,2)) {
				
				return true;
			}
		}
		if ((isSpaceO(0,0) && isSpaceO(1,1) && isSpaceO(2,2))|| (isSpaceO(0,2) && isSpaceO(1,1) && isSpaceO(2,0))) {
			
			return true;
		}
		//check for lines
				//if exists return true;
				//else
				return false;	}
	
	public boolean isGameOver() {
		if (hasPlayerXWon()) {
			return true;
		}
		if(hasPlayerOWon()) {
			return true;
		}
		
		
		for (int i=0; i <3;i++) {
			for (int j=0;j<3;j++) {
				if (isSpaceEmpty( i,j)) {
					return false;
				}
				
			}
		}
		System.out.println("All spaces have been filled, it is a tie!");
		return true;
		
	}


	public boolean isxTurn() {
		return xTurn;
	}


	public void setxTurn(boolean xTurn) {
		this.xTurn = xTurn;
	}


	public int[][] getSpaces() {
		return spaces;
	}


	public void setSpaces(int i, int j, int val) {
		this.spaces[i][j] = val;
	}

	
	
	
}