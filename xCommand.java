package tictactoe;

public class xCommand implements Command{
	private TicTacToeClient client;
	
	private int row;
	private int col;
	
	public xCommand(TicTacToeClient client, int row, int col) {
		this.client = client;
		this.row = row;
		this.col = col;		
	}
	
	public void execute() {
		client.setxTurn(false);
		client.setSpaces(row,col,1);
		
	}
	

}


