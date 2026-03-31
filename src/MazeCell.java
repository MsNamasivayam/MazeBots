import java.awt.*;

/**
 * A class that represents a single cell of the maze.
 * @author Ms. Namasivayam
 * @version 03/31/2026
 */

public class MazeCell {
    private boolean explored;
    private boolean isWall;
    private MazeCell parent;
    private int row;
    private int col;

    public MazeCell(int row, int col) {
        this.row = row;
        this.col = col;
        this.isWall = false;
        this.explored = false;
        this.parent = null;
    }

    /** Getters and Setters **/
    public boolean isExplored() {
        return this.explored;
    }

    public boolean isWall() {
        return this.isWall;
    }

    public MazeCell getParent() {
        return this.parent;
    }

    public int getRow() {
        return this.row;
    }

    public int getCol() {
        return this.col;
    }

    public void setExplored(boolean explored) {
        this.explored = explored;
    }

    public void setParent(MazeCell parent) {
        this.parent = parent;
    }

    public void setWall(boolean wall) {
        this.isWall = wall;
    }

    /**
     * Determines if the 2 cells match by checking row and col
     * @param other The other cell to check against
     * @return True if they are the same cell and false otherwise
     */
    public boolean equals(MazeCell other) {
        return (this.row == other.row) && (this.col == other.col);
    }

    public String toString() {
        return "(" + this.row + ", " + this.col + ")";
    }

    public void draw(Graphics g, MazeView window) {
        if(this.isWall()) {
            g.drawImage(MazeView.WALL_IMG,
                    MazeView.getXFromCol(col),
                    MazeView.getYFromRow(row),
                    MazeView.CELL_WIDTH,
                    MazeView.CELL_HEIGHT,
                    window);
        }
    }
}
