/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UNO;

/**
 *
 * @author ChaulaDevi
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Main class to launch console UNO game.
 */

public class Main {
    public static void main(String[] args) {
        System.out.println("UNO Game - Console Version");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of players (2-4 recommended): ");
        int n;
        while (true) {
            String s = sc.nextLine();
            try {
                n = Integer.parseInt(s.trim());
                if (n < 2 || n > 10) {
                    System.out.print("Please enter 2-10: ");
                    continue;
                }
                break;
            } catch (Exception e) {
                System.out.print("Invalid. Enter number: ");
            }
        }
        List<Player> players = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter name for player " + i + ": ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) name = "Player" + i;
            players.add(new Player(name));
        }

        Game game = new Game(players);
        game.start();
    }
}