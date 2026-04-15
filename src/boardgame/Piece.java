package boardgame;

import java.io.Serializable;

public abstract class Piece implements Serializable{
	private static final long serialVersionUID = 1L;
	
	protected Position position;
	private Board board;
	
	public Piece(Board board) {
		this.board = board;
	}

	public Board getBoard() {
		return board;
	}
	
	public abstract boolean[][] possibleMoves();
	
	
	public boolean possibleMove(Position position) {
		return possibleMoves()[position.getRow()][position.getColumn()];
	}
	
	public boolean isThereAnyPossibleMoves() {
		boolean[][] mat = possibleMoves();
		for(int i = 0; i< mat.length; i++) {
			for(int j = 0; j < mat[0].length; j++) {
				if(mat[i][j]) {
					return true;
				}
			}
		}
		return false;
	}
	
}
