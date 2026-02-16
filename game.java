import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

class Board{
    // for the borad we will have a nested array
    // to make the grid
 
    private char[][] grid;
    Board(){
        grid = new char[8][8];
        // update grid
        grid[0][0] = 'B';

    // fill the grid with blanks
    for (int row = 0; row < grid.length; row++) {
        for (int col = 0; col < grid[row].length; col++) {
            grid[row][col] = ' ';
        }
    }

    // set the 4 starting pieces
    grid[3][3] = 'W'; // D4
    grid[3][4] = 'B'; // E4
    grid[4][3] = 'B'; // D5
    grid[4][4] = 'W'; // E5
    }


    /** Copies grid
     * @param grid Repersents the board
     * @return Returns copy of the board
     */
    public static char[][] copyGrid(char[][] grid){
        char[][] copy =  new char[grid.length][grid[0].length];
        for(int i = 0; i < grid.length; i ++){
            for(int j = 0; j < grid.length; j ++){
             copy[i][j] = grid[i][j];
        }
    }
    return copy;
    }

/** toString method for the copied grid
 * @param otherGrid Represents the new copied grid
 * @return Returns the toString version of the new copied grid
 */
public static String toString(char[][] otherGrid) {
    StringBuilder result = new StringBuilder();
    result.append("  |");

    for (int i = 0; i < "ABCDEFGH".length(); i++) {
        result.append(" " + "ABCDEFGH".charAt(i));
    }
    result.append("\n");

    int rowLabel = 1;
    for (int row = 0; row < otherGrid.length; row++) {
        result.append(rowLabel + " |");
        for (int col = 0; col < otherGrid[row].length; col++) {
            char value = otherGrid[row][col];
            if (value == 'B') {
                result.append(" B");
            } else if (value == 'W') {
                result.append(" W");
            } else {
                result.append("  ");
            }
        }
        result.append("\n");
        rowLabel++;
    }
    return result.toString();
}


 // create a toString
 public String toString(){
    StringBuilder result = new StringBuilder();
    result.append("  |");
    // Add column headers A–H
    for (int i = 0; i < "ABCDEFGH".length(); i++) {
        result.append(" " + "ABCDEFGH".charAt(i) + " |");
    }
    result.append("\n");


    // Add a horizontal separator under the header
    result.append("---");
    for (int i = 0; i < 8; i++) {
        result.append("----");
    }
    result.append("\n");


    int i = 1;
    for (int row = 0; row < grid.length; row++) {
        result.append(i + " |");
        for (int col = 0; col < grid[row].length; col++) {
            char value = grid[row][col];
            if (value == 'B') {
                result.append(" B |");
            } else if (value == 'W') {
                result.append(" W |");
            } else {
                result.append("   |");
            }
        }
        result.append("\n");


        // Add a horizontal separator after each row
        result.append("---");
        for (int j = 0; j < 8; j++) {
            result.append("----");
        }
        result.append("\n");


        i++;
    }
    return result.toString();
}



/** Finds all possible moves for the player.
 * @param player the current player ('B' or 'W')
 * @return a list of valid move positions (like "A1", "C3")
 */
public ArrayList<String> PossibleMoves(char player) {
    // inalize a arrya list
    // make coordinates in for loop
    ArrayList<String> possible = new ArrayList<>();
   
    System.out.println("Possible moves for player " + player + ":");

    boolean foundMove = false;

    for (int row = 0; row < 8; row++) {
        for (int col = 0; col < 8; col++) {
            if (isValidMove(row, col, player)) {
                foundMove = true;
                char colChar = (char) ('A' + col);
                int rowNum = row + 1;
                String move = "" + colChar + rowNum;
                System.out.println(move);
                possible.add(move);
            }
        }
    }


    if (!foundMove) {
        System.out.println("No valid moves available.");
    }

    return possible;
}


//Helper to convert string position into an int array
/**  Converts a position string to row and column indexes.
 * @param position the board position in letter-number format
 * @return an int array with row and column index
 */
public static int[] convert(String position){
    String letters = "ABCDEFGH";
    String letter = position.substring(0, 1);
    String n = position.substring(1);        

    int col = letters.indexOf(letter);      
    int row = Integer.valueOf(n) - 1;      

    return new int[] {row, col};

}

/**
 * Checks if moving right from the given position is a valid move for the player.
 * @param row the row index
 * @param col the column index
 * @param colour the player's piece ('B' or 'W')
 * @return true if the move is valid, false if not
 */
private boolean isValidMoveRight(int row, int col, char colour){
    int count = 0;

    for (int c = col + 1; c < 8; c++) {
        char piece = grid[row][c];
         if (piece == ' ') {
            break;
        }
        if (piece == colour) {
            if (count >= 1) {
                return true;
            }
            else {
                break;
            }
        } else {
            count++;
        }
    }
    return false;
}


/**
 * Checks if moving right from the given position is a valid move for the player.
 * @param row the row index
 * @param col the column index
 * @param colour the player's piece ('B' or 'W')
 * @return true if the move is valid, false if not
 */
private boolean isValidMoveLeft(int row, int col, char colour){
    int count = 0;
   
    for (int c = col - 1; c >= 0; c--) {
        char piece = grid[row][c];
        if (piece == ' ') {
            break;
        }
        if (piece == colour) {
            if (count >= 1) {
                return true;
            }
            else {
                break;
            }
        } else {
            count++;
        }
    } return false;
}

/**
 * Checks if moving right from the given position is a valid move for the player.
 * @param row the row index
 * @param col the column index
 * @param colour the player's piece ('B' or 'W')
 * @return true if the move is valid, false if not
 */
private boolean isValidMoveDown( int row, int col, char colour){
    int count = 0;
    for (int r = row + 1; r < 8; r++) {
        char piece = grid[r][col];
        if (piece == ' ') {
            break;
        }
        if (piece == colour) {
            if (count >= 1) {
                return true;
            }
            else{
                break;
            }
        } else {
            count++;
        }
    }
    return false;
   
}
/**
 * Checks if moving right from the given position is a valid move for the player.
 * @param row the row index
 * @param col the column index
 * @param colour the player's piece ('B' or 'W')
 * @return true if the move is valid, false if not
 */
private boolean isValidMoveUp (int row, int col, char colour){
    int  count = 0;
    for (int r = row - 1; r >= 0; r--) {
        char piece = grid[r][col];
        if (piece == ' ') {
            break;
        }
        if (piece == colour) {
            if (count >= 1) {
                return true;
            }
            else {
                break;
            }
        } else {
            count++;
        }
    }
    return false;
}/**
 * Checks if moving right from the given position is a valid move for the player.
 * @param row the row index
 * @param col the column index
 * @param colour the player's piece ('B' or 'W')
 * @return true if the move is valid, false if not
 */
private boolean isValidMoveTopRight( int row, int col, char colour){
    int count = 0;
    for (int i = 1; i < 8; i++) {
        int r = row - i;
        int c = col + i;
        if (r < 0 || c >= 8) {
            break;
        }
        char piece = grid[r][c];
        if (piece == ' ') {
            break;
        }
        if (piece == colour) {
            if (count >= 1) {
                return true;
            }
            else {
                break;
            }
        } else {
            count++;
        }
    }
    return false;

}


/**
 * Checks if moving right from the given position is a valid move for the player.
 * @param row the row index
 * @param col the column index
 * @param colour the player's piece ('B' or 'W')
 * @return true if the move is valid, false if not
 */
private boolean isValidMoveTopLeft(int row, int col, char colour){
    int count = 0;
    for (int i = 1; i < 8; i++) {
        int r = row - i;
        int c = col - i;
        if (r < 0 || c < 0){
             break;
        }
        char piece = grid[r][c];
        if (piece == ' ') {
            break;
        }
        if (piece == colour) {
            if (count >= 1) {
                return true;
            }
            else {
                break;
            }
        } else {
            count++;
        }
    }
    return false;
}

/**
 * Checks if moving right from the given position is a valid move for the player.
 * @param row the row index
 * @param col the column index
 * @param colour the player's piece ('B' or 'W')
 * @return true if the move is valid, false if not
 */
private  boolean isValidMoveBottomLeft(int row, int col, char colour){
    int count = 0;
    for (int i = 1; i < 8; i++) {
        int r = row + i;
        int c = col - i;
        if (r >= 8 || c < 0) {
            break;
        }
        char piece = grid[r][c];
        if (piece == ' ') {
            break;
        }
        if (piece == colour) {
            if (count >= 1) {
                return true;
            }
            else{
                 break;
            }
        } else {
            count++;
        }
    }
    return false;
}




/**
 * Checks if moving right from the given position is a valid move for the player.
 * @param row the row index
 * @param col the column index
 * @param colour the player's piece ('B' or 'W')
 * @return true if the move is valid, false if not
 */
private boolean isValidMoveBottomRight (int row, int col, char colour){
     int count = 0;
    for (int i = 1; i < 8; i++) {
        int r = row + i;
        int c = col + i;
        if (r >= 8 || c >= 8) {
            break;
        }
        char piece = grid[r][c];
        if (piece == ' '){
            break;
        }
        if (piece == colour) {
            if (count >= 1){
             return true;
            }
            else{
                break;
            }
           
        } else {
            count++;
        }
    }
    return false;
}




    // Helper method to help check if a move is valid (right direction only)
/**
 * Checks if placing a piece at the given position is a valid move.
 * @param row the row index
 * @param col the column index
 * @param colour the player's piece ('B' or 'W')
 * @return true if the move is valid in any direction, false otherwise
 */
    public boolean isValidMove(int row, int col, char colour){
    if (grid[row][col] != ' '){
        return false;
    }
    if (isValidMoveRight(row, col, colour)){
        return true;
    }

    if (isValidMoveLeft(row, col, colour)){
        return true;
    }

    if (isValidMoveDown(row, col, colour)){
        return true;
    }
   
    if (isValidMoveUp(row, col, colour)){
        return true;
    }
   
    if (isValidMoveTopRight(row, col, colour)){
        return true;
    }
   
    if (isValidMoveBottomLeft(row, col, colour)){
        return true;
    }

    if (isValidMoveTopLeft(row, col, colour)){
        return true;
    }

     if (isValidMoveBottomRight(row, col, colour)){
        return true;
     }
     return false;
}

// Flip the colours  
/**
 * Checks if the given row and column are inside the board limits.
 * @param row the row index
 * @param col the column index
 * @return true if row and col are within 0 to 7, false otherwise
 */
boolean inBounds(int row, int col){
       return row >= 0 && row < 8 && col >= 0 && col <8;
   }
   public boolean isEmpty(int row, int col){
       return inBounds(row, col) && grid[row][col] == ' ';
   }
/**
 * Places a piece for the player at the given position and flips opponent pieces in all valid directions.
 * @param row the row index to place the piece
 * @param col the column index to place the piece
 * @param colour the player's piece ('B' or 'W')
 */
void playAndFlip(int row, int col, char colour){
    char opponent = 'B';
    if (colour == 'B'){
        opponent = 'W';
    }
    else {
        opponent = 'B';
    }
   
    if (isValidMoveRight(row, col, colour)){
        for (int c = col + 1; c < 8; c++) {
        char piece = grid[row][c];
   
        if (piece == colour) {
            break;
        } else {
            grid[row][c] = colour;
        }
    }
}
 if (isValidMoveLeft(row, col, colour)){
     for (int c = col - 1; c >= 0; c--) {
        char piece = grid[row][c];
   
        if (piece == colour) {
            break;
        } else {
            grid[row][c] = colour;
        }
    }

 }

 if (isValidMoveUp(row, col, colour)){
    for (int r = row - 1; r >= 0; r--) {
        char piece = grid[r][col];
   
        if (piece == colour) {
            break;
        } else {
            grid[r][col] = colour;
        }
    }
 }
    if(isValidMoveDown(row, col, colour)){
        for (int r = row + 1; r < 8; r++) {
        char piece = grid[r][col];
   
        if (piece == colour) {
            break;
        } else {
            grid[r][col] = colour;
        }
    }
    }
    if(isValidMoveBottomRight(row, col, colour)){
       for (int i = 1; i < 8; i++) {
        int r = row + i;
        int c = col + i;
        if (r >= 8 || c >= 8) {
            break;
        }
        char piece = grid[r][c];
        if (piece == colour) {
            break;
        } else {
            grid[r][c] = colour;
        }
    }
    }
    if(isValidMoveBottomLeft(row, col, colour)){
    for (int i = 1; i < 8; i++) {
        int r = row + i;
        int c = col - i;
        if (r >= 8 || c < 0) {
            break;
        }
        char piece = grid[r][c];
   
        if (piece == colour) {
            break;
        } else {
            grid[r][c] = colour;
        }
    }
    }
    if (isValidMoveTopRight(row, col, colour)){
         for (int i = 1; i < 8; i++) {
        int r = row - i;
        int c = col + i;
        if (r < 0 || c >= 8) {
            break;
        }
        char piece = grid[r][c];
   
        if (piece == colour) {
            break;
        } else {
            grid[r][c] = colour;
        }
    }
    }
    if(isValidMoveTopLeft(row, col, colour)){
        for (int i = 1; i < 8; i++) {
        int r = row - i;
        int c = col - i;
        if (r < 0 || c < 0){
             break;
        }
        char piece = grid[r][c];
      if (piece == colour) {
            break;
        } else {
            grid[r][c] = colour;
        }
}
    }
}

/**
 * Checks if there are any empty spots left on the board.
 * @return true if there is at least one empty spot, false if the board is full
 */
public boolean hasEmptySpots(){
    for (int row = 0; row < 8; row++) {
        for (int col = 0; col < 8; col++) {
            if (grid[row][col] == ' ') {
                return true;
            }
        }
    }
    return false;
}


//SCOREKEEPING 
// Count number of pieces of a certain color
/**
 * Counts the number of pieces of the given color on the board.
 * @param color the player's piece ('B' or 'W')
 * @return the total number of pieces of that color
 */
public int countPieces(char color) {
    int count = 0;
    for (int row = 0; row < 8; row++) {
        for (int col = 0; col < 8; col++) {
            if (grid[row][col] == color) {
                count++;
            }
        }
    }
    return count;
}

// Print the final result of the game
public void printWinner() {
    int black = countPieces('B');
    int white = countPieces('W');

    System.out.println("Final Score:");
    System.out.println("Black (B): " + black);
    System.out.println("White (W): " + white);

    if (black > white) {
        System.out.println("Player Black (B) wins!");
    } else if (white > black) {
        System.out.println("Player White (W) wins!");
    } else {
        System.out.println("It's a tie!");
    }
    if (black == 0 && white == 0) {
        System.out.println("The board is completely empty. No one placed a piece.");
    }
}


public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    Board board = new Board();
    int turn = 0;

    System.out.println("Welcome to Othello!");
    System.out.println("Player One is black (B)");
    System.out.println("Player Two is white (W)");
    System.out.println(" ");
    System.out.println(board);

    while (board.hasEmptySpots()) {
        char colour;

        if (turn % 2 == 0) {
            colour = 'B';
        } else {
            colour = 'W';
        }

        System.out.println("Turn: Player " + colour);
        board.PossibleMoves(colour);

        System.out.print("Enter your move (Ex. D3): ");
        String position = input.nextLine().toUpperCase();


        int[] coords = convert(position);
        int row = coords[0];
        int col = coords[1];


        if (board.isValidMove(row, col, colour)) {
            board.grid[row][col] = colour;
            board.playAndFlip(row, col, colour);
            turn++;
        System.out.println(board);
            } else {
            System.out.println("Invalid move. Try again.");
        }


    }
    System.out.println("Game over!");
    board.printWinner();
    
    // reading test file #1
  try{
        File file = new File("test1.txt");
        Scanner reader = new Scanner(file);
        while (reader.hasNextLine()){
            String line = reader.nextLine();
            char col = line.charAt(0);
             int row = Integer.valueOf(line.substring(1));
             int c = col - 'A'; // making a starting from 0 
             row = row - 1;
        }
            reader.close();
    }
    catch(FileNotFoundException e){
        System.out.println(e.getMessage());
    }



    // reading test file #2
  try{
        File file = new File("test2.txt");
        Scanner reader = new Scanner(file);
        while (reader.hasNextLine()){
            String line = reader.nextLine();
            char col = line.charAt(0);
             int row = Integer.valueOf(line.substring(1));
             int c = col - 'A'; // making a starting from 0 
             row = row - 1;
        }
            reader.close();
    }
    catch(FileNotFoundException e){
        System.out.println(e.getMessage());
    }

    //reading test file #3
    
  try{
        File file = new File("test3.txt");
        Scanner reader = new Scanner(file);
        while (reader.hasNextLine()){
            String line = reader.nextLine();
            char col = line.charAt(0);
             int row = Integer.valueOf(line.substring(1));
             int c = col - 'A'; // making a starting from 0 
             row = row - 1;
        }
            reader.close();
    }
    catch(FileNotFoundException e){
        System.out.println(e.getMessage());
    }
    input.close();
}
}


    






 









