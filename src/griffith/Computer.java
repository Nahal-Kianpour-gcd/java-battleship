/* Student name:Nahal Kianpour Lirharani
 * Student number:3124767
 *Date of submission: 10/05/2024
 */
package griffith;

import java.util.ArrayList;

public class Computer {

	GridBoard bds = new GridBoard();
	ArrayList<Coordinate> coords = new ArrayList<>();
	ArrayList<Coordinate> chooseFrom = new ArrayList<>();

	public Computer() {
		bds.initBoardA();
		bds.initBoardB();
	}

	public void compSetup() {
		// Set up the aircraft carrier
		char direction = randomDirection();
		Coordinate crd = randomCoordinate();
		Ship aircraftCarrier = new Ship('A', direction, crd);
		while (!bds.isValidLocation(crd, aircraftCarrier)) {
			crd = randomCoordinate();
		}
		bds.placeShips(crd, aircraftCarrier);

		// Set up the battleship
		direction = randomDirection();
		crd = randomCoordinate();
		Ship battleShip = new Ship('B', direction, crd);
		while (!bds.isValidLocation(crd, battleShip)) {
			crd = randomCoordinate();
		}
		bds.placeShips(crd, battleShip);

		// Set up the destroyer
		direction = randomDirection();
		crd = randomCoordinate();
		Ship destroyer = new Ship('D', direction, crd);
		while (!bds.isValidLocation(crd, destroyer)) {
			crd = randomCoordinate();
		}
		bds.placeShips(crd, destroyer);

		// Set up the patrol boat
		direction = randomDirection();
		crd = randomCoordinate();
		Ship patrolBoat = new Ship('P', direction, crd);
		while (!bds.isValidLocation(crd, patrolBoat)) {
			crd = randomCoordinate();
		}
		bds.placeShips(crd, patrolBoat);

		// Set up the submarine
		direction = randomDirection();
		crd = randomCoordinate();
		Ship submarine = new Ship('S', direction, crd);
		while (!bds.isValidLocation(crd, submarine)) {
			crd = randomCoordinate();
		}
		bds.placeShips(crd, submarine);

		System.out.println("The computer has also finished setting up its board. Let's begin the game!");
		System.out.println("On your board, 'X' marks the spots where the computer has launched its attacks.");

	}

	public void fireAndAttackPlayer(Player p, Coordinate attack) {
		char result = bds.resultHitMissPlayer(attack, p);
		printResult(result); // Calling printResult to display the outcome based on the attack result
	}

	public void printResult(char result) {
		// Check if the result is a hit ('H') or miss (not 'H' which will mostly be 'M')
		if (result == 'H') {
			System.out.println("The computer has successfully HIT your ship!");
		} else {
			System.out.println("The computer has MISSED your ship.");
		}
	}

	public Coordinate getPredictedCoord(Player p) {
		Coordinate c = randomCoordinate();
		if (coords.size() >= 1) {
			c = coords.get(coords.size() - 1);
			if (bds.resultHitMissPlayer(c, p) == 'H') {
				chooseFrom = chooseAdjacentLocations(c);
				int randNum = (int) (Math.random() * chooseFrom.size()) + 1;
				while (!bds.isValidAttack(chooseFrom.get(randNum - 1))
						|| bds.getBoardB()[chooseFrom.get(randNum - 1).getY() + 1][chooseFrom.get(randNum - 1).getX()
								+ 1] != '~') {
					randNum = (int) (Math.random() * chooseFrom.size()) + 1;
				}
				coords.add(chooseFrom.get(randNum - 1));
				return chooseFrom.get(randNum - 1);
			}
		}
		c = randomCoordinate();
		while (!bds.isValidAttack(c) || bds.getBoardB()[c.getY() + 1][c.getX() + 1] != '~') {
			c = randomCoordinate();
		}
		coords.add(c);
		return c;
	}

	public ArrayList<Coordinate> chooseAdjacentLocations(Coordinate crd) {
		ArrayList<Coordinate> adjacentCoords = new ArrayList<Coordinate>();
		if (crd.getX() == 0 && crd.getY() == 0) {
			adjacentCoords.add(new Coordinate(crd.getX() + 1, crd.getY()));
			adjacentCoords.add(new Coordinate(crd.getX(), crd.getY() + 1));
		} else if (crd.getX() == 0 && crd.getY() == 9) {
			adjacentCoords.add(new Coordinate(crd.getX(), crd.getY() - 1));
			adjacentCoords.add(new Coordinate(crd.getX() + 1, crd.getY()));
		} else if (crd.getX() == 9 && crd.getY() == 0) {
			adjacentCoords.add(new Coordinate(crd.getX() - 1, crd.getY()));
			adjacentCoords.add(new Coordinate(crd.getX(), crd.getY() + 1));
		} else if (crd.getX() == 9 && crd.getY() == 9) {
			adjacentCoords.add(new Coordinate(crd.getX() - 1, crd.getY()));
			adjacentCoords.add(new Coordinate(crd.getX(), crd.getY() - 1));
		} else if (crd.getX() == 0) {
			adjacentCoords.add(new Coordinate(crd.getX() + 1, crd.getY()));
			adjacentCoords.add(new Coordinate(crd.getX(), crd.getY() + 1));
			adjacentCoords.add(new Coordinate(crd.getX(), crd.getY() - 1));
		} else if (crd.getX() == 9) {
			adjacentCoords.add(new Coordinate(crd.getX() - 1, crd.getY()));
			adjacentCoords.add(new Coordinate(crd.getX(), crd.getY() + 1));
			adjacentCoords.add(new Coordinate(crd.getX(), crd.getY() - 1));
		} else if (crd.getY() == 0) {
			adjacentCoords.add(new Coordinate(crd.getX() + 1, crd.getY()));
			adjacentCoords.add(new Coordinate(crd.getX() - 1, crd.getY()));
			adjacentCoords.add(new Coordinate(crd.getX(), crd.getY() + 1));
		} else if (crd.getY() == 9) {
			adjacentCoords.add(new Coordinate(crd.getX() + 1, crd.getY()));
			adjacentCoords.add(new Coordinate(crd.getX() - 1, crd.getY()));
			adjacentCoords.add(new Coordinate(crd.getX(), crd.getY() - 1));
		} else {
			adjacentCoords.add(new Coordinate(crd.getX() + 1, crd.getY()));
			adjacentCoords.add(new Coordinate(crd.getX() - 1, crd.getY()));
			adjacentCoords.add(new Coordinate(crd.getX(), crd.getY() + 1));
			adjacentCoords.add(new Coordinate(crd.getX(), crd.getY() - 1));
		}
		return adjacentCoords;
	}

	public boolean verifyCompW(Player p) {
		for (int i = 1; i < p.getBoardA().length; i++) {
			for (int j = 1; j < p.getBoardA()[0].length; j++) {
				if (p.getBoardA()[i][j] != '~' && bds.getBoardB()[i][j] != 'H') {
					return false;
				}
			}
		}
		return true;
	}

	char randomDirection() {
		int dirNum = (int) (Math.random() * 4) + 1;
		if (dirNum == 1) {
			return 'u'; // Up
		} else if (dirNum == 2) {
			return 'd'; // Down
		} else if (dirNum == 3) {
			return 'r'; // Right
		} else {
			return 'l'; // Left 
		}
	}

	public Coordinate randomCoordinate() {
		int randNum1 = (int) (Math.random() * 10);
		int randNum2 = (int) (Math.random() * 10);
		return new Coordinate(randNum1, randNum2);
	}

	public char[][] getBoardA() {
		return bds.getBoardA();
	}

	public char[][] getBoardB() {
		return bds.getBoardB();
	}

	public void printComputerBoard() {
		System.out.println("Computer's Board:");
		for (int i = 1; i < bds.getBoardA().length; i++) { // Start from 1 to skip the label row
			for (int j = 1; j < bds.getBoardA()[i].length; j++) { // Start from 1 to skip the label column
				char cell = bds.getBoardA()[i][j];
				if (cell == '~' || cell == 'H' || cell == 'M') { // Water, hit, or miss
					System.out.print(cell + " ");
				} else { // Ship parts
					System.out.print("~ "); // Hide ship details, show as water for hidden info
				}
			}
			System.out.println();
		}
	}

}
