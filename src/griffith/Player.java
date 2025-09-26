/* Student name:Nahal Kianpour Lirharani
 * Student number:3124767
 *Date of submission: 10/05/2024
 */
package griffith;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Player {

	GridBoard bds = new GridBoard();
	Scanner scn = new Scanner(System.in);
	private int credits = 150;
	private int score = 0;

	public Player() {
		bds.initBoardA();
		bds.initBoardB();
	}

	public void updateScoreAndCredits(boolean isWin, boolean isFirstRound) {
		if (isWin) {
			credits += 10;
			score += 10;
			System.out.println("You won this round! +10 credits, +10 score");
		} else {
			if (!isFirstRound) {
				credits -= 10;
				score -= 10;
				System.out.println("You lost this round and it's not your first round. -10 credits, -10 score");
			} else {
				System.out.println("You lost this round, but no penalty on your first round.");
			}
		}
	}

	public void displayScoreAndCredits() {
		System.out.println("Current Score: " + score + ", Current Credits: " + credits);
	}

	public void PlayerSetUp() {
		System.out.println("Now it is time to set your ships!");
		bds.printBoardA();

		// Placing Aircraft Carrier
		System.out.println("The first ship is an aircraft carrier of size 5.");
		char dir = getValidDirection();

		int xCord = getValidCoordinate("X");
		int yCord = getValidCoordinate("Y");

		Coordinate crd = new Coordinate(xCord, yCord);

		Ship aircraftCarrier = new Ship('A', dir, crd);
		while (!bds.isValidLocation(crd, aircraftCarrier)) {
			System.out.println("That is an invalid location. Please enter again.");
			xCord = getValidCoordinate("X");
			yCord = getValidCoordinate("Y");
			crd = new Coordinate(xCord, yCord);
		}
		bds.placeShips(crd, aircraftCarrier);
		bds.printBoardA();

		// Places the battleship
		System.out.println("The second ship is a battleship of size 4.");
		dir = getValidDirection();

		xCord = getValidCoordinate("X");
		yCord = getValidCoordinate("Y");

		crd = new Coordinate(xCord, yCord);
		Ship battleship = new Ship('B', dir, crd);
		while (!bds.isValidLocation(crd, battleship)) {
			System.out.println("That is an invalid location. Please enter again.");
			xCord = getValidCoordinate("X");
			yCord = getValidCoordinate("Y");
			crd = new Coordinate(xCord, yCord);
		}

		bds.placeShips(crd, battleship);
		bds.printBoardA();

		// Places the submarine
		System.out.println("The third ship is a submarine of size 3.");
		dir = getValidDirection();

		xCord = getValidCoordinate("X");
		yCord = getValidCoordinate("Y");

		crd = new Coordinate(xCord, yCord);
		Ship submarine = new Ship('S', dir, crd);
		while (!bds.isValidLocation(crd, submarine)) {
			System.out.println("That is an invalid location. Please enter again.");
			xCord = getValidCoordinate("X");
			yCord = getValidCoordinate("Y");
			crd = new Coordinate(xCord, yCord);
		}

		bds.placeShips(crd, submarine);
		bds.printBoardA();

		// Places the destroyer
		System.out.println("The fourth ship is a destroyer of size 3.");
		dir = getValidDirection();

		xCord = getValidCoordinate("X");
		yCord = getValidCoordinate("Y");

		crd = new Coordinate(xCord, yCord);
		Ship destroyer = new Ship('D', dir, crd);
		while (!bds.isValidLocation(crd, destroyer)) {
			System.out.println("That is an invalid location. Please enter again.");
			xCord = getValidCoordinate("X");
			yCord = getValidCoordinate("Y");
			crd = new Coordinate(xCord, yCord);
		}

		bds.placeShips(crd, destroyer);
		bds.printBoardA();

		// Places the patrol boat
		System.out.println("The fifth and last ship is a patrol boat of size 2.");
		dir = getValidDirection();

		xCord = getValidCoordinate("X");
		yCord = getValidCoordinate("Y");

		crd = new Coordinate(xCord, yCord);
		Ship patrolBoat = new Ship('P', dir, crd);
		while (!bds.isValidLocation(crd, patrolBoat)) {
			System.out.println("That is an invalid location. Please enter again.");
			xCord = getValidCoordinate("X");
			yCord = getValidCoordinate("Y");
			crd = new Coordinate(xCord, yCord);
		}

		bds.placeShips(crd, patrolBoat);
		bds.printBoardA();
		System.out.println("You have finished setting up your board!");
	}

	private char getValidDirection() {
		while (true) {
			try {
				System.out.println("Enter direction ('u' for up, 'd' for down, 'l' for left, 'r' for right):");
				String input = scn.next();
				char dir = input.trim().toLowerCase().charAt(0);
				if (dir == 'u' || dir == 'd' || dir == 'l' || dir == 'r') {
					return dir;
				} else {
					System.out.println("Invalid direction. Please enter 'u', 'd', 'l', or 'r'.");
				}
			} catch (Exception e) {
				System.out.println("Invalid input. Please try again.");
				scn.next(); // Clear buffer
			}
		}
	}

	private int getValidCoordinate(String coordinateName) {
		while (true) {
			try {
				System.out.println("Enter " + coordinateName + "-Coordinate:");
				int coordinate = scn.nextInt();
				if (coordinate >= 0) { // assuming the board has only non-negative coordinates
					return coordinate;
				} else {
					System.out.println("Coordinate must be non-negative.");
				}
			} catch (InputMismatchException e) {
				System.out.println("Invalid input. Please enter a number.");
				scn.next(); // Clear buffer
			}
		}
	}

	public Coordinate playerGuessAttack() {
        int attackX = getValidCoordinate("X");
        int attackY = getValidCoordinate("Y");

        Coordinate attack = new Coordinate(attackX, attackY);

        // Ensuring the attack coordinate is valid on the game board
        while (!bds.isValidAttack(attack)) {
            System.out.println("That is an invalid attack location. Please enter again:");
            attackX = getValidCoordinate("X");
            attackY = getValidCoordinate("Y");
            attack = new Coordinate(attackX, attackY);
        }

        return attack;
    }
	public void fireAndAttackComp(Computer comp, Coordinate attack) {
		bds.printResult(bds.resultHitMissComp(attack, comp));
	}

	public void printResult(char[][] board) {
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board[0].length; j++) {
				System.out.print(board[i][j] + " ");
			}
			System.out.println();
		}
	}

	public boolean verifyPlayerWin(Computer comp) {
		for (int i = 0; i < comp.getBoardA().length; i++) {
			for (int j = 0; j < comp.getBoardA()[0].length; j++) {
				if (comp.getBoardA()[i][j] != '~' && bds.getBoardB()[i][j] != 'H') {
					return false;
				}
			}
		}
		return true;
	}

	public char[][] getBoardA() {
		return bds.getBoardA();
	}

	public char[][] getBoardB() {
		return bds.getBoardB();
	}
}
