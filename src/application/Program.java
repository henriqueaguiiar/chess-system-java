package application;

import java.util.InputMismatchException;
import java.util.Scanner;

import chess.ChessMatch;
import chess.ChessPiece;
import chess.ChessPosition;
import chess.exceptions.ChessException;

public class Program {
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		ChessMatch chessMatch = new ChessMatch();
		
		
		while(true) {
			try {
				UI.printBoard(chessMatch.getPieces());
				System.out.println();
				System.out.print("source: ");
				ChessPosition source = UI.readChessPosition(input);
				
				boolean[][] possibleMoves = chessMatch.possibleMoves(source);
				UI.clearScreen();
				UI.printBoard(chessMatch.getPieces(), possibleMoves);
				System.out.println();
				System.out.print("target: ");
				ChessPosition target = UI.readChessPosition(input);
				System.out.println();
				ChessPiece capturedPiece = chessMatch.performeChessMove(source, target);	
			}catch(ChessException e) {
				System.out.println(e.getMessage());
				input.nextLine();
			}catch(InputMismatchException e) {
				System.out.println(e.getMessage());
				input.nextLine();
			}
		}
	}
}
