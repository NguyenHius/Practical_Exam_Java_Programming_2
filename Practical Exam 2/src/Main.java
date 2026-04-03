import dao.NationalDao;
import dao.PlayerDao;
import entity.Player;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PlayerDao playerDAO = new PlayerDao();
        NationalDao nationalDAO = new NationalDao();

        while (true) {
            System.out.println("\n===== HERO GAME MENU =====");
            System.out.println("1. Add Player");
            System.out.println("2. Delete Player");
            System.out.println("3. Add National");
            System.out.println("4. Delete National");
            System.out.println("5. Display All Players");
            System.out.println("6. Search Player by Name");
            System.out.println("7. Top 10 Players");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1: // Add Player
                    System.out.print("Enter National Name: ");
                    int nationalId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Player Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter High Score: ");
                    int score = sc.nextInt();

                    System.out.print("Enter Level: ");
                    int level = sc.nextInt();

                    Player p = new Player(0, nationalId, name, score, level);
                    playerDAO.insertPlayer(p);

                    System.out.println(" Player added!");
                    break;

                case 2: // Delete Player
                    System.out.print("Enter Player ID to delete: ");
                    int id = sc.nextInt();
                    playerDAO.deletePlayer(id);

                    System.out.println(" Player deleted!");
                    break;

                case 3: // Add National
                    System.out.print("Enter National Name: ");
                    String nationalName = sc.nextLine();
                    nationalDAO.insertNational(nationalName);

                    System.out.println(" National added!");
                    break;

                case 4: // Delete National
                    System.out.print("Enter National ID to delete: ");
                    int nid = sc.nextInt();
                    nationalDAO.deleteNational(nid);

                    System.out.println(" National deleted!");
                    break;

                case 5: // Display All
                    System.out.println("\n--- Player List ---");
                    playerDAO.displayAll().forEach(System.out::println);
                    break;

                case 6: // Search
                    System.out.print("Enter name to search: ");
                    String keyword = sc.nextLine();

                    System.out.println("\n--- Search Result ---");
                    playerDAO.displayAllByPlayerName(keyword)
                            .forEach(System.out::println);
                    break;

                case 7: // Top 10
                    System.out.println("\n--- Top 10 Players ---");
                    playerDAO.displayTop10()
                            .forEach(System.out::println);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println(" Invalid choice!");
            }
        }
    }
}