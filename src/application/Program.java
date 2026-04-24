package application;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import chess.ChessMatch;
import chess.ChessPiece;
import chess.ChessPosition;
import chess.exceptions.ChessException;

public class Program {
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		ChessMatch chessMatch = new ChessMatch();
		List<ChessPiece> captured = new ArrayList<>();
		
		
		while(!chessMatch.getCheckMate()) {
			try {
				UI.printMatch(chessMatch, captured);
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
				
				if(capturedPiece != null) {
					captured.add(capturedPiece);
				}
				
				if(chessMatch.getPromoted() != null) {
					System.out.print("Enter piece for promotion (B/N/R/Q)");
					String type = input.nextLine().toUpperCase();
					while(!type.equals("B") && !type.equals("N") && !type.equals("R") && !type.equals("Q")) {
						System.out.println("Invalid Value! Enter a piece for promotion (B/N/R/Q) ");
						type = input.nextLine().toUpperCase();
					}
					chessMatch.replacePromotedPiece(type);
				}
				
			}catch(ChessException e) {
				System.out.println(e.getMessage());
				input.nextLine();
			}catch(InputMismatchException e) {
				System.out.println(e.getMessage());
				input.nextLine();
			}
		}
		UI.clearScreen();
		UI.printMatch(chessMatch, captured);
	}
}
