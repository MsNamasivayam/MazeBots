/**
 * A class to indicate the location of the solver
 * running through the maze
 *
 * @author: Nandhini Namasivayam
 * @version: March 2026
 */

import java.awt.*;

public class MazeBot {
    private Image image;
    private int row;
    private int col;

    public MazeBot(int startRow, int startCol) {
        this.row = startRow;
        this.col = startCol;

        this.image = MazeView.BOT_IMG;
    }

    public void setPosition(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public void draw(Graphics g, MazeView window) {
        // Draw the current location of the bot
        g.drawImage(this.image,
                MazeView.getXFromCol(this.col),
                MazeView.getYFromRow(this.row),
                MazeView.CELL_WIDTH,
                MazeView.CELL_HEIGHT,
                window);
    }
}
