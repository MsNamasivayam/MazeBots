import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferStrategy;

public class MazeView extends JFrame {
    /** Window constants **/
    public static int WINDOW_WIDTH = 0;
    public static int WINDOW_HEIGHT = 0;
    public static int CELL_WIDTH = 45;
    public static int CELL_HEIGHT = 45;
    public static final int TOP_MARGIN = 30;

    /** Images **/
    public static final Image WALL_IMG = new ImageIcon("Resources/images/brick.png").getImage();
    public static final Image MONEY_IMG = new ImageIcon("Resources/images/money.png").getImage();
    public static final Image BOT_IMG = new ImageIcon("Resources/images/bot.png").getImage();
    public static final Image ROCKET_IMG = new ImageIcon("Resources/images/booster.png").getImage();

    // Makes the background black just on the first paint
    private boolean first;
    private MazeSolver solver;

    public MazeView(MazeSolver solver) {
        this.solver = solver;
        this.first = true;

        WINDOW_WIDTH = solver.getMaze().getNumCols()*CELL_WIDTH;
        WINDOW_HEIGHT = solver.getMaze().getNumRows()*CELL_HEIGHT + TOP_MARGIN;

        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setTitle("The Maze");
        this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        this.setVisible(true);
        this.createBufferStrategy(2);
    }

    // Get the x-coordinate on the screen based on the column
    public static int getXFromCol(int col) {
        return col*MazeView.CELL_WIDTH;
    }

    // Get the y-coordinate on the screen based on the row
    public static int getYFromRow(int row) {
        return (row*MazeView.CELL_HEIGHT) + MazeView.TOP_MARGIN;
    }

    public void paint(Graphics g) {
        BufferStrategy bf = this.getBufferStrategy();
        if (bf == null)
            return;
        Graphics g2 = null;
        try {
            g2 = bf.getDrawGraphics();
            myPaint(g2);
        }
        finally {
            g2.dispose();
        }
        bf.show();
        Toolkit.getDefaultToolkit().sync();
    }

    public void myPaint(Graphics g) {
        if(first) {
            // Draw the background larger than the window
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, WINDOW_WIDTH*2, WINDOW_HEIGHT*2);
            first = false;
        }

        // Draw the maze
        this.solver.getMaze().draw(g, this);

        // Draw the bot
        this.solver.getBot().draw(g, this);
    }
}
