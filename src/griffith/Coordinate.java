/* Student name:Nahal Kianpour Lirharani
 * Student number:3124767
 *Date of submission: 10/05/2024
 */
package griffith;
//The Coordinate class is used to represent a 2D point in a grid or space with x and y coordinates.
public class Coordinate {

	private int xCor;
	private int yCor;
	// Default constructor that initializes coordinates to (1,1)
	public Coordinate() {

		xCor = 1;
		yCor = 1;
	}
	// Constructor that allows setting of x and y coordinates at the time of instantiation
	public Coordinate(int x, int y) {
		xCor = x;
		yCor = y;

	}

	public int getX() {
		return xCor;
	}

	public int getY() {
		return yCor;
	}
	// Method to return the coordinate as a String in the format (x, y)
	public String toString() {
		return " (" + xCor + ", " + yCor + ")";
	}

}
