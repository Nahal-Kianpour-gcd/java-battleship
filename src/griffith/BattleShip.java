/* Student name:Nahal Kianpour Lirharani
 * Student number:3124767
 *Date of submission: 10/05/2024
 */
package griffith;

import java.io.*;
import java.util.Scanner;

public class BattleShip {
	static Player player;
	static Computer computer;
	static Scanner scanner = new Scanner(System.in);
	static String currentPlayer = "player"; // Default to player starting
	static int difficulty = 1; // 1: Easy, 2: Medium, 3: Hard

	public static void main(String[] args) {
		player = new Player();
		displayMainMenu();
	}

	private static void displayMainMenu() {
		boolean exit = false;
		while (!exit) {
			clearScreen(); // Clears the console screen for better visuals
			System.out.println("========================================");
			System.out.println("               \033[34;1mBATTLESHIP\033[0m               "); // Blue and bold text
			System.out.println("========================================");
			System.out.println("                   \033[33m|__\033[0m"); // Yellow
			System.out.println("                   \033[33m|\\/\033[0m"); // Yellow
			System.out.println("                   \033[33m---\033[0m"); // Yellow
			System.out.println("                   \033[33m/ | [\033[0m"); // Yellow
			System.out.println("            \033[32m!      | |||\033[0m"); // Green
			System.out.println("          \033[32m_/|     _/|-++'\033[0m"); // Green
			System.out.println("      \033[35m+  +--|    |--|--|_ |-\033[0m"); // Magenta
			System.out.println("   \033[35m{ /|__|  |/\\__|  |--- |||__/ \033[0m"); // Magenta
			System.out.println("  \033[34m+---------------___[}-_===_.'____                 /\\ \033[0m"); // Blue
			System.out.println("  \033[34m_/\\_____\\______________,-'                    `\\ `|\\_ \033[0m"); // Blue
			System.out.println("  \033[36m( (  )   ( (  )  )   ( ( )  )   ) )          (  )    |^ \033[0m"); // Cyan
			System.out.println("========================================");
			System.out.println("1. Start New Game");
			System.out.println("2. Load Game");
			System.out.println("3. Instructions");
			System.out.println("4. View Current Score");
			System.out.println("5. View Current Credits");
			System.out.println("6. Exit");
			System.out.print("Select an option: ");
			String choice = scanner.nextLine();
			// Begin switch statement to handle different user choices
			switch (choice) {
			case "1":
				startNewGame(); // Option 1: Start a new game
				break;
			// Option 2: Attempt to load a saved game
			case "2":
				// If no saved game is found, start a new game
				if (!loadGame()) {
					System.out.println("No saved game found. Starting a new game instead.");
					startNewGame();
				} else {
					gameLoop(); // If a saved game is successfully loaded, continue the game loop
				}
				break;
			case "3":
				displayInstructions(); // Option 3: Display game instructions
				break;
			// Options 4 and 5: Display player's score and credits
			case "4":
			case "5":
				// If there is an active game, display score and credits
				if (player != null) {
					player.displayScoreAndCredits();
				} else {
					// If no game is in progress, inform the user to start or load a game
					System.out.println("No game in progress. Start a new game or load an existing game first.");
				}
				break;
			case "6": // Option 6: Exit the game, display a goodbye message in red and bold text
				System.out.println("\033[31;1mThank you for playing Battleship! Goodbye.\033[0m"); // Red and bold text
				exit = true;
				break;
			default: // Handle invalid choices by prompting the user to select a valid option
				System.out.println("Invalid choice. Please select a valid option.");
			}
		}
	}

	// Clears the console screen to refresh the game interface
	private static void clearScreen() {
		System.out.print("\033[H\033[2J"); // ANSI escape codes to clear the console
		System.out.flush(); // Ensures the buffer is output to the console
	}

	// Initializes a new game by setting up players and game parameters
	private static void startNewGame() {
		if (player == null) {
			player = new Player(); // Only initialize if player does not already exist
		}
		computer = new Computer(); // Create a new computer player
		setDifficulty(); // Set the game difficulty level
		initializeGame(); // Initialize game settings
		gameLoop(); // Start the main game loop
	}

	// Main game loop handling player and computer turns
	private static void gameLoop() {
		boolean doPlayAgain;
		boolean isFirstRound = true;
		do { // Continue rounds until one player wins
			while (!player.verifyPlayerWin(computer) && !computer.verifyCompW(player)) {
				if ("player".equals(currentPlayer)) {
					playerTurn();
					currentPlayer = "computer";
				} else {
					computerTurn();
					currentPlayer = "player";
				}
			}
			boolean playerWon = player.verifyPlayerWin(computer);
			player.updateScoreAndCredits(playerWon, isFirstRound);
			displayGameStatus();
			isFirstRound = false; // After the first round is complete, this becomes false.

			System.out.println("Do you want to play again? (yes/no)");
			String response = scanner.nextLine().trim().toLowerCase();
			doPlayAgain = response.equals("yes");
			if (doPlayAgain) {
				initializeGame(); // Correctly call the initializeGame method
			}
		} while (doPlayAgain);
	}

	private static void setDifficulty() {
		System.out.println("Select difficulty: 1 (Easy), 2 (Medium), 3 (Hard)");
		String choice = scanner.nextLine().trim().toLowerCase();

		switch (choice) {
		case "1":
		case "easy":
			difficulty = 1;
			System.out.println("Difficulty set to Easy.");
			break;
		case "2":
		case "medium":
			difficulty = 2;
			System.out.println("Difficulty set to Medium.");
			break;
		case "3":
		case "hard":
			difficulty = 3;
			System.out.println("Difficulty set to Hard.");
			break;
		default:
			System.out.println("Invalid input. Setting difficulty to Easy.");
			difficulty = 1;
			break;
		}
	}

	private static void displayInstructions() {
		System.out.println("\nInstructions:");
		System.out.println("- The game is played on a grid where each player places ships.");
		System.out.println("- On your turn, choose a location to attack on the opponent's grid.");
		System.out.println("- The game continues until one player has sunk all the opponent's ships.");
		System.out.println("- Use the 'save game' option to save your game at any time.");
		System.out.println("- Difficulty affects the computer's strategy.");
		System.out.println("Good luck!\n");
	}

	private static void initializeGame() {
		File saveFile = new File("game_state.txt");
		if (saveFile.exists()) {
			System.out.println("A saved game was found. Do you want to continue your previous game? (yes/no)");
			String response = scanner.nextLine().trim().toLowerCase();
			if ("yes".equals(response)) {
				if (loadGame()) {
					System.out.println("Game loaded successfully!");
					return; // Successfully loaded the game, continue from loaded state
				} else {
					System.out.println("Failed to load the game. Starting a new game.");
				}
			} else {
				System.out.println("Starting a new game.");
			}
		} else {
			System.out.println("No saved game found. Starting a new game.");
		}
		setupNewGame(); // Setup a new game in any case other than a successful load
	}

	private static void setupNewGame() {
		player = new Player();
		computer = new Computer();
		currentPlayer = "player";
		player.PlayerSetUp();
		computer.compSetup();
		System.out.println("Starting a new game.");
	}

	private static void playerTurn() {
		System.out.println("Your turn to attack!");
		Coordinate attackOnComputer = player.playerGuessAttack();
		player.fireAndAttackComp(computer, attackOnComputer);
		System.out.println("Computer's Board after your attack:");
		computer.printComputerBoard();
		if (player.verifyPlayerWin(computer)) {
			System.out.println("Congratulations! You have won the game!");
			saveGame(currentPlayer);
		}
	}

	private static void computerTurn() {
		System.out.println("Computer's turn to attack.");
		Coordinate attackOnPlayer = computer.getPredictedCoord(player);
		computer.fireAndAttackPlayer(player, attackOnPlayer);
		System.out.println("Your Board A (where your ships are):");
		printBoard(player.getBoardA());
		System.out.println("Your Board B (tracking your attacks):");
		printBoard(player.getBoardB());
		if (computer.verifyCompW(player)) {
			System.out.println("Computer has won the game!");
			saveGame(currentPlayer);
		}
	}

	private static void displayGameStatus() {
		System.out.println("Your Board:");
		printBoard(player.getBoardA());
		System.out.println("Computer's Board:");
		printBoard(computer.getBoardA());
	}

	// Print boards
	private static void printBoard(char[][] board) {
		for (char[] row : board) {
			for (char cell : row) {
				System.out.print(cell + " ");
			}
			System.out.println();
		}
	}

	public static void saveGame(String currentPlayer) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter("game_state.txt"))) {
			writer.write(currentPlayer + "\n"); // Save who's turn it is
			writeBoard(writer, player.getBoardA()); // Save Player's Board
			writer.newLine();
			writeBoard(writer, computer.getBoardA()); // Save Computer's Board
		} catch (IOException e) {
			System.out.println("Error saving game: " + e.getMessage());
		}
	}

	private static void writeBoard(BufferedWriter writer, char[][] board) throws IOException {
		for (char[] row : board) {
			writer.write(new String(row));
			writer.newLine();
		}
	}

	public static boolean loadGame() {
		if (player == null) {
			player = new Player();
		}
		if (computer == null) {
			computer = new Computer();
		}

		File file = new File("game_state.txt");
		if (!file.exists()) {
			System.out.println("No saved game file found.");
			return false;
		}

		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			String line;
			while ((line = reader.readLine()) != null) {
				if (line.startsWith("Difficulty:")) {
					difficulty = Integer.parseInt(line.split(":")[1].trim());
				} else if (line.startsWith("CurrentPlayer:")) {
					currentPlayer = line.split(":")[1].trim();
				} else {
					break; // Exit loop after reading difficulty and current player
				}
			}

			if (!readBoard(reader, player.getBoardA()) || !readBoard(reader, computer.getBoardA())) {
				System.out.println("Error loading game boards.");
				return false;
			}
			// After loading, display the current state
			System.out.println("Game loaded successfully!");
			System.out.println("Your Board:");
			printBoard(player.getBoardA());
			System.out.println("Computer's Board:");
			printBoard(computer.getBoardA());
			return true;
		} catch (IOException | NumberFormatException e) {
			System.out.println("Error reading game state: " + e.getMessage());
			return false;
		}
	}

	private static boolean readBoard(BufferedReader reader, char[][] board) throws IOException {
		String line;
		int row = 0;
		while ((line = reader.readLine()) != null) {
			if (line.isEmpty()) {
				continue; // Skip empty lines if they are not expected to be part of board data
			}
			if (line.length() != board[0].length || row >= board.length) {
				System.out.println("Corrupt game file: Incorrect board dimensions.");
				return false; // Board dimensions do not match expected size
			}
			board[row] = line.toCharArray();
			row++;
			if (row == board.length) {
				break; // Do not read more rows than expected
			}
		}
		return row == board.length; // Verify that the correct number of rows was read
	}
}