package com.joysistvi.s11.activity;

import java.util.Scanner;

public class LoadRegistrationCLI_Activity {

    static Scanner scanner = new Scanner(System.in);

    // Method for centering text
    public static String center(String text, int width) {
        int padding = width - text.length();

        if (padding <= 0) {
            return text;
        }

        return " ".repeat(padding / 2)
                + text
                + " ".repeat(padding - padding / 2);
    }

    // Method for displaying border
    public static void border() {
        System.out.println("=".repeat(50));
    }

    // Method for USSD code
    public static boolean dialUSSD() {

        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");

        String ussdCode = scanner.nextLine().trim();

        if (!ussdCode.equals("*143#")) {
            System.out.println("Invalid USSD code.");
            return false;
        }

        return true;
    }

    // Method for displaying main menu
    public static int mainMenu() {

        border();
        System.out.println(center("LOAD REGISTRATION", 50));
        border();

        System.out.println(center("[1] Go+", 50));
        System.out.println(center("[2] Go", 50));
        System.out.println(center("[3] GoEXTRA", 50));
        System.out.println(center("[4] UNLI 5G", 50));
        System.out.println(center("[5] ALLNET", 50));

        border();

        System.out.print("Enter a choice: ");

        return scanner.nextInt();
    }

    // Method for displaying promo submenu
    public static int promoMenu(String category) {

        border();
        System.out.println(center("*** " + category + " Promos ***", 50));
        border();

        switch (category) {

            case "Go+":
                System.out.println(center("[1] Go+99", 50));
                System.out.println(center("[2] Go+129", 50));
                System.out.println(center("[3] Go+149", 50));
                break;

            case "Go":
                System.out.println(center("[1] Go50", 50));
                System.out.println(center("[2] Go90", 50));
                System.out.println(center("[3] Go120", 50));
                break;

            case "GoEXTRA":
                System.out.println(center("[1] GoEXTRA99", 50));
                System.out.println(center("[2] GoEXTRA129", 50));
                System.out.println(center("[3] GoEXTRA149", 50));
                break;

            case "UNLI 5G":
                System.out.println(center("[1] UNLI 5G 99", 50));
                System.out.println(center("[2] UNLI 5G 149", 50));
                System.out.println(center("[3] UNLI 5G 199", 50));
                break;

            case "ALLNET":
                System.out.println(center("[1] ALLNET99", 50));
                System.out.println(center("[2] ALLNET149", 50));
                System.out.println(center("[3] ALLNET199", 50));
                break;
        }

        border();
        System.out.print("Enter a choice: ");

        return scanner.nextInt();
    }

    // Method for selecting promo
    public static String[] selectPromo(int mainChoice) {

        String category = "";
        String[] promos = new String[3];

        switch (mainChoice) {

            case 1:
                category = "Go+";
                promos = new String[]{
                        "Go+99|Get 8 GB for all sites + 8GB",
                        "Go+129|Get 10 GB for all sites + 8GB",
                        "Go+149|Get 12 GB for all sites + 8GB"
                };
                break;

            case 2:
                category = "Go";
                promos = new String[]{
                        "Go50|Get 5 GB for all sites",
                        "Go90|Get 8 GB for all sites",
                        "Go120|Get 10 GB for all sites"
                };
                break;

            case 3:
                category = "GoEXTRA";
                promos = new String[]{
                        "GoEXTRA99|Get 8 GB for all sites + Unli Texts",
                        "GoEXTRA129|Get 11 GB for all sites + Unli Calls & Texts",
                        "GoEXTRA149|Get 15 GB for all sites + Unli Calls & Texts"
                };
                break;

            case 4:
                category = "UNLI 5G";
                promos = new String[]{
                        "UNLI 5G 99|Unlimited 5G data + 2 GB for all sites",
                        "UNLI 5G 149|Unlimited 5G data + 4 GB for all sites",
                        "UNLI 5G 199|Unlimited 5G data + 6 GB for all sites"
                };
                break;

            case 5:
                category = "ALLNET";
                promos = new String[]{
                        "ALLNET99|Unli Allnet Calls & Texts + 2 GB",
                        "ALLNET149|Unli Allnet Calls & Texts + 4 GB",
                        "ALLNET199|Unli Allnet Calls & Texts + 6 GB"
                };
                break;

            default:
                return null;
        }

        int subChoice = promoMenu(category);

        if (subChoice < 1 || subChoice > 3) {
            System.out.println("Invalid choice.");
            return null;
        }

        return promos[subChoice - 1].split("\\|", 2);
    }

    // Method for displaying promo details
    public static void promoDetails(String promo, String details) {

        border();
        System.out.println(center("*** " + promo + " Promo ***", 50));
        border();

        System.out.println(center(details, 50));

        border();
        System.out.println(center("[1] Subscribe", 50));
        System.out.println(center("[2] Exit", 50));
        border();
    }

    // Method for subscription
    public static void subscribe(String promo) {

        System.out.print("Enter a choice: ");
        int actionChoice = scanner.nextInt();

        if (actionChoice == 1) {

            System.out.println("\nYou are now subscribed to " + promo);

        } else if (actionChoice == 2) {

            System.out.println("\nThank you for using Globe Services!");

        } else {

            System.out.println("Invalid choice.");

        }
    }

    // Main method
    public static void main(String[] args) {

        if (!dialUSSD()) {
            scanner.close();
            return;
        }

        int mainChoice = mainMenu();

        String[] selected = selectPromo(mainChoice);

        if (selected == null) {
            scanner.close();
            return;
        }

        String selectedPromo = selected[0];
        String promoDescription = selected[1];

        promoDetails(selectedPromo, promoDescription);

        subscribe(selectedPromo);

        scanner.close();
    }
}
