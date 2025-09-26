/* Student name:Nahal Kianpour Lirharani
 * Student number:3124767
 *Date of submission: 10/05/2024
 */
package griffith;

public class Ship {
	private int size;
	private char letter;
	private char direction;
	private Coordinate coord;

	public Ship(char let, char dir, Coordinate crd) {
		this.letter = let; // Ensure the letter is set
		this.direction = dir; // Ensure the direction is set
		this.coord = crd; // Ensure the coordinate is set

		if (let == 'A') {
			size = 5;
		} else if (let == 'B') {
			size = 4;
		} else if (let == 'S' || let == 'D') {
			size = 3;
		} else {
			size = 2;
		}
	}

	public int getSize() {
		return size;
	}

	public char getLetter() {
		return letter;
	}

	public char getDirection() {
		return direction;
	}

	public Coordinate getCoordinate() {
		return coord;
	}
}
