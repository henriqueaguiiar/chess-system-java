package boardgame;

import java.io.Serializable;

public class Piece implements Serializable{
	private static final long serialVersionUID = 1L;
	
	protected Position position;
	private Board board;
	
	public Piece(Board board) {
		this.board = board;
	}

	public Board getBoard() {
		return board;
	}
}
