package application;

import java.util.Scanner;

import chess.ChessMatch;
import chess.ChessPiece;
import chess.ChessPosition;

public class Program {
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		ChessMatch chessMatch = new ChessMatch();
		
		
		while(true) {
			UI.printBoard(chessMatch.getPieces());
			System.out.println();
			System.out.print("source: ");
			ChessPosition source = UI.readChessPosition(input);
			System.out.println();
			System.out.print("target: ");
			ChessPosition target = UI.readChessPosition(input);
			System.out.println();
			
			ChessPiece capturedPiece = chessMatch.performeChessMove(source, target);	
		}
	}
}
