package edu.curtin.app;

import java.util.Scanner;

/**
 * Handles menu display and user input.
 */
public class MenuHandler 
{
    private final Scanner scanner;

    public MenuHandler(Scanner scanner) 
    {
        this.scanner = scanner;
    }

    public void showMenu() {
        System.out.println();
        System.out.println("-----------------------------");
        System.out.println("|         Menu Options       |");
        System.out.println("-----------------------------");
        System.out.println("| 1 | Set Criteria           |");
        System.out.println("| 2 | Set Output Format      |");
        System.out.println("| 3 | Report                 |");
        System.out.println("| 4 | Quit                   |");
        System.out.println("-----------------------------");
        System.out.print("Choose option: ");
    }

    public String getMenuChoice()
    {
        return scanner.nextLine().trim();
    }

    /**
     * Displays the menu and returns the user's choice in one call.
     */
    public String showAndGetChoice() {
        showMenu();
        return getMenuChoice();
    }
}
