/* Student name:Nahal Kianpour Lirharani
 * Student number:3124767
 *Date of submission: 10/05/2024
 */
package griffith;

public class GridBoard {

	private char[][] boardA = new char[11][11];
	private char[][] boardB = new char[11][11];

	private int numAirCraftPlayer = 0;
	private int numBattleShipPlayer = 0;
	private int numSubmarinePlayer = 0;
	private int numDestroyerPlayer = 0;
	private int numPatrolBoatPlayer = 0;

	private int numAirCraftComp = 0;
	private int numBattleShipComp = 0;
	private int numSubmarineComp = 0;
	private int numDestroyerComp = 0;
	private int numPatrolBoatComp = 0;

	public GridBoard() {
		initBoardA();
		initBoardB();
	}

	public void initBoardA() {
		boardA[0][0] = ' ';
		int num = 1;

		// First column
		for (int i = 48; i <= 57; i++) {
			boardA[num][0] = (char) i;
			num++;
		}

		// First row
		num = 1;
		for (char i = 48; i <= 57; i++) {
			boardA[0][num] = i;
			num++;
		}

		// Rest of the board
		for (int i = 1; i < boardA.length; i++) {
			for (int j = 1; j < boardA[0].length; j++) {
				boardA[i][j] = '~';
			}
		}
	}

	public void initBoardB() {
		boardB[0][0] = ' ';
		int num = 1;

		// First column
		for (int i = 48; i <= 57; i++) {
			boardB[num][0] = (char) i;
			num++;
		}

		// First row
		num = 1;
		for (char i = 48; i <= 57; i++) {
			boardB[0][num] = i;
			num++;
		}

		// Rest of the board
		for (int i = 1; i < boardB.length; i++) {
			for (int j = 1; j < boardB[0].length; j++) {
				boardB[i][j] = '~';
			}
		}
	}

	public boolean isValidLocation(Coordinate crd, Ship s) {
		int xCoordinate = crd.getX() + 1;
		int yCoordinate = crd.getY() + 1;

		if (xCoordinate < 1 || xCoordinate >= boardA[0].length) {
			return false;
		}
		if (yCoordinate < 1 || yCoordinate >= boardA.length) {
			return false;
		}
//check
		if (s.getDirection() == 'u') {
			if (yCoordinate - (s.getSize() + 1) < 1) {
				return false;
			}

			for (int i = yCoordinate; i > yCoordinate - s.getSize(); i--) {
				if (boardA[i][xCoordinate] != '~')
					return false;
			}
		} else if (s.getDirection() == 'd') {
			if (yCoordinate + (s.getSize() + 1) >= boardA.length) {
				return false;
			}

			for (int i = yCoordinate; i <= yCoordinate + (s.getSize() - 1); i++) {
				if (boardA[i][xCoordinate] != '~')
					return false;
			}
		} else if (s.getDirection() == 'r') {
			if (xCoordinate + (s.getSize() - 1) >= boardA[0].length) {
				return false;
			}

			for (int i = xCoordinate; i <= xCoordinate + (s.getSize() - 1); i++) {
				if (boardA[yCoordinate][i] != '~')
					return false;
			}
		} else if (s.getDirection() == 'l') {
			if (xCoordinate - s.getSize() < 1) {
				return false;
			}
			for (int i = xCoordinate; i > xCoordinate - s.getSize(); i--) {
				if (boardA[yCoordinate][i] != '~') {
					return false;
				}
			}
		}
		return true;
	}

	public boolean isValidAttack(Coordinate crd) {
		int yCoordinate = crd.getY() + 1;
		int xCoordinate = crd.getX() + 1;

		if (xCoordinate < 1 || xCoordinate > boardA[0].length) {
			return false;
		}
		if (yCoordinate < 1 || xCoordinate > boardA.length) {
			return false;
		}

		return true;
	}

	public char resultHitMissComp(Coordinate crd, Computer opposition) {
		int yCoordinate = crd.getY() + 1;
		int xCoordinate = crd.getX() + 1;

		if (opposition.getBoardA()[yCoordinate][xCoordinate] == 'A') {
			numAirCraftComp++;
			if (numAirCraftComp == 5) {
				System.out.println("You sunk your opponent's aircraft carrier!");
			}
		} else if (opposition.getBoardA()[yCoordinate][xCoordinate] == 'B') {
			numBattleShipComp++;
			if (numBattleShipComp == 4) {
				System.out.println("You sunk your opponent's battleship!");
			}
		} else if (opposition.getBoardA()[yCoordinate][xCoordinate] == 'S') {
			numSubmarineComp++;
			if (numSubmarineComp == 3) {
				System.out.println("You sunk your opponent's submarine! ");
			}
		} else if (opposition.getBoardA()[yCoordinate][xCoordinate] == 'D') {
			numDestroyerComp++;
			if (numDestroyerComp == 3) {
				System.out.println("You sunk your opponent's destroyer!");
			}
		} else if (opposition.getBoardA()[yCoordinate][xCoordinate] == 'P') {
			numPatrolBoatComp++;
			if (numPatrolBoatComp == 2) {
				System.out.println("You sunk your opponent's PatrolBoat!");
			}
		}
		if (opposition.getBoardA()[yCoordinate][xCoordinate] != '~') {
			this.getBoardB()[yCoordinate][xCoordinate] = 'H';
			opposition.getBoardA()[yCoordinate][xCoordinate] = 'X';
			return 'H';
		}
		this.getBoardB()[yCoordinate][xCoordinate] = 'M';
		return 'M';
	}

	public char resultHitMissPlayer(Coordinate crd, Player opposition) {
		int yCoordinate = crd.getY() + 1;
		int xCoordinate = crd.getX() + 1;

		if (opposition.getBoardA()[yCoordinate][xCoordinate] == 'A') {
			numAirCraftPlayer++;
			if (numAirCraftPlayer == 5) {
				System.out.println("You sunk your opponent's aircraft carrier!");
			}
		} else if (opposition.getBoardA()[yCoordinate][xCoordinate] == 'B') {
			numBattleShipPlayer++;
			if (numBattleShipPlayer == 4) {
				System.out.println("You sunk your opponent's battleship!");
			}
		} else if (opposition.getBoardA()[yCoordinate][xCoordinate] == 'S') {
			numSubmarinePlayer++;
			if (numSubmarinePlayer == 3) {
				System.out.println("You sunk your opponent's submarine! ");
			}
		} else if (opposition.getBoardA()[yCoordinate][xCoordinate] == 'D') {
			numDestroyerPlayer++;
			if (numDestroyerPlayer == 3) {
				System.out.println("You sunk your opponent's destroyer!");
			}
		} else if (opposition.getBoardA()[yCoordinate][xCoordinate] == 'P') {
			numPatrolBoatPlayer++;
			if (numPatrolBoatPlayer == 2) {
				System.out.println("You sunk your opponent's PatrolBoat!");
			}
		}
		if (opposition.getBoardA()[yCoordinate][xCoordinate] != '~') {
			opposition.getBoardA()[yCoordinate][xCoordinate] = 'X';
			this.getBoardB()[yCoordinate][xCoordinate] = 'H';
			return 'H';
		}
		this.getBoardB()[yCoordinate][xCoordinate] = 'M';
		return 'M';
	}

	public void printResult(char result) {
		if (result == 'M') {
			System.out.println("Tough luck soldier! You MISSED!");
		} else if (result == 'H') {
			System.out.println("Great strike soldier! You successfully HIT the enemy ship!");
		} else {
			// If result isn't 'M' or 'H'
			System.out.println("Unexpected result: " + result);
		}
	}

	public void placeShips(Coordinate crd, Ship s) {
		int yCoordinate = crd.getY() + 1; // Adjusting for board indexing
		int xCoordinate = crd.getX() + 1; // Adjusting for board indexing

		// Place the ship based on its direction
		if (s.getDirection() == 'u') {
			for (int i = yCoordinate; i >= yCoordinate - (s.getSize() - 1); i--) {
				boardA[i][xCoordinate] = s.getLetter();
			}
		} else if (s.getDirection() == 'd') {
			for (int i = yCoordinate; i <= yCoordinate + (s.getSize() - 1); i++) {
				boardA[i][xCoordinate] = s.getLetter();
			}
		} else if (s.getDirection() == 'r') {
			for (int i = xCoordinate; i <= xCoordinate + (s.getSize() - 1); i++) {
				boardA[yCoordinate][i] = s.getLetter();
			}
		} else if (s.getDirection() == 'l') {
			for (int i = xCoordinate; i >= xCoordinate - (s.getSize() - 1); i--) {
				boardA[yCoordinate][i] = s.getLetter();
			}
		}
	}

	public char[][] getBoardA() {
		return boardA;
	}

	public char[][] getBoardB() {
		return boardB;
	}

	public void printBoardA() {
		for (int i = 0; i < boardA.length; i++) {
			for (int j = 0; j < boardA[i].length; j++) {
				switch (boardA[i][j]) {
				case '~': // Water
					System.out.print("\033[34m" + boardA[i][j] + "\033[0m ");
					break;
				case 'A': // Aircraft Carrier
					System.out.print("\033[32m" + boardA[i][j] + "\033[0m ");
					break;
				case 'B': // Battleship
					System.out.print("\033[33m" + boardA[i][j] + "\033[0m ");
					break;
				case 'S': // Submarine
					System.out.print("\033[35m" + boardA[i][j] + "\033[0m ");
					break;
				case 'D': // Destroyer
					System.out.print("\033[36m" + boardA[i][j] + "\033[0m ");
					break;
				case 'P': // Patrol Boat
					System.out.print("\033[31m" + boardA[i][j] + "\033[0m ");
					break;
				default:
					System.out.print(boardA[i][j] + " ");
					break;
				}
			}
			System.out.println(); // Moves to the next line after printing a row
		}
		System.out.println(); // Adds an extra line after the whole board is printed
	}

	public void printBoardB() {
		for (int i = 0; i < boardB.length; i++) {
			for (int j = 0; j < boardB[i].length; j++) {
				switch (boardB[i][j]) {
				case '~': // Water
					System.out.print("\033[34m" + boardB[i][j] + "\033[0m ");
					break;
				case 'H': // Hit
					System.out.print("\033[91m" + boardB[i][j] + "\033[0m ");
					break;
				case 'M': // Miss
					System.out.print("\033[37m" + boardB[i][j] + "\033[0m ");
					break;
				default:
					System.out.print(boardB[i][j] + " ");
					break;
				}
			}
			System.out.println(); // Moves to the next line after printing a row
		}
		System.out.println(); // Adds an extra line after the whole board is printed
	}
}