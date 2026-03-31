/**
 * Solves the given maze using DFS or BFS
 * @author Ms. Namasivayam
 * @version 03/10/2023
 */

import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;


public class MazeSolver implements ActionListener {
    public static final int BFS = 0;
    public static final int DFS = 1;

    private static final int SLEEP_TIME = 120;

    private Maze maze;
    private MazeBot bot;
    private MazeView window;
    private ArrayList<MazeCell> path;

    public MazeSolver() {
        // Get the maze from the user
        Scanner input = new Scanner(System.in);
        System.out.println("Which maze would you like to solve?");
        System.out.println("Options: 1, 2, 3");
        int number = input.nextInt();
        input.nextLine();

        // Get the algorithm from the user
        System.out.println("What algorithm would you like to use?");
        System.out.println("BFS: 0, DFS: 1");
        int algorithm = input.nextInt();

        this.maze = new Maze(number);

        // Put the bot at the start cell of the maze
        this.bot = new MazeBot(this.maze.getStartCell().getRow(), this.maze.getStartCell().getCol());

        // Create the frontend
        window = new MazeView(this);
        window.repaint();

        // Solve the maze
        this.solveMaze(algorithm);

        // Start the animation clock
        Timer clock = new Timer(SLEEP_TIME, this);
        clock.start();
    }

    public MazeSolver(Maze maze) {
        this.maze = maze;
    }

    public void actionPerformed(ActionEvent e) {
        // Move the bot one step in the solution
        if(!this.path.isEmpty()) {
            MazeCell next = this.path.remove(0);
            this.bot.setPosition(next.getRow(), next.getCol());
        }

        window.repaint();
    }

    //** Getters **//

    public Maze getMaze() {
        return this.maze;
    }

    public MazeBot getBot() {
        return this.bot;
    }

    public ArrayList<MazeCell> getPath() {
        return this.path;
    }

    //*** Solving the maze ***//

    /**
     * Solves the maze and saves the solution to this.solution
     * @param algorithm 0 for BFS, 1 for DFS
     */
    public void solveMaze(int algorithm) {
        switch (algorithm) {
            case BFS:
                solveMazeBFS();
                break;
            case DFS:
                solveMazeDFS();
                break;
            default:
                System.out.println("Choose a valid algorithm.");
                break;
        }

        this.path = getSolution();
    }

    /**
     * Starting from the end cell, backtracks through
     * the parents to determine the solution
     * @return An arraylist of MazeCells to visit in order
     */
    public ArrayList<MazeCell> getSolution() {
        // TODO

        return new ArrayList<>();
    }

    /**
     * Performs a Depth-First Search to solve the Maze
     */
    private void solveMazeDFS() {
        // TODO
    }

    /**
     * Performs a Breadth-First Search to solve the Maze
     */
    private void solveMazeBFS() {
        // TODO
    }

    public static void main(String[] args) {
        MazeSolver ms = new MazeSolver();
    }
}
