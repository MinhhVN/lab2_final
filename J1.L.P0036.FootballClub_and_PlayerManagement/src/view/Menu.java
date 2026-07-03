package view;

import java.util.ArrayList;
import java.util.List;
import models.Club;
import models.Player;
import tools.Inputter;

public class Menu {

    private List<String> options;

    public Menu() {
        this.options = new ArrayList<>();
    }

    public void add(String option) {
        this.options.add(option);
    }

    public void showMenu() {
        System.out.println("================= EEL Management System =================");
        for (int i = 0; i < this.options.size(); i++) {
            System.out.println((i + 1) + ". " + this.options.get(i));
        }
        System.out.println("=========================================================");
    }

    public boolean confirmYesNo(String welcome) {
        Inputter input = new Inputter();
        String result = input.getString(welcome, "Just Y or N", "[YNyn]");
        return result.equalsIgnoreCase("Y");
    }

    public int getChoice() {
        Inputter input = new Inputter();
        return input.getInt("Enter your choice: ", "Out of range!", "Invalid number!", 1, this.options.size());
    }

    public void displayClubs(List<Club> data) {
        if (data == null || data.isEmpty()) {
            System.out.println("No clubs found.");
            return;
        }
        System.out.printf("%-10s | %-25s | %-15s | %-10s\n", "Club ID", "Club Name", "Sponsor", "Budget");
        System.out.println("-----------------------------------------------------------------------");
        for (Club c : data) {
            System.out.printf("%-10s | %-25s | %-15s | %.1f\n", c.getClubID(), c.getClubName(), c.getSponsorBrand(), c.getBudget());
        }
    }

    public void displayPlayers(List<Player> data) {
        if (data == null || data.isEmpty()) {
            System.out.println("No players found.");
            return;
        }
        System.out.printf("%-10s | %-10s | %-25s | %-15s | %-5s\n", "Player ID", "Club ID", "Player Name", "Position", "Shirt");
        System.out.println("----------------------------------------------------------------------------");
        for (Player p : data) {
            System.out.printf("%-10s | %-10s | %-25s | %-15s | %-5d\n", p.getPlayerID(), p.getClubID(), p.getPlayerName(), p.getPosition(), p.getShirtNumber());
        }
    }
}