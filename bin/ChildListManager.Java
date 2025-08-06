
import java.util.Scanner;

public class ChildListManager {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ChildList childList;

        System.out.print("Enter size of the child list: ");
        int size = getIntInput(input);
        childList = new ChildList(size);

        int option;
        do {
            printMenu();
            System.out.print("Choose an option: ");
            option = getIntInput(input);

            switch (option) {
                case 1:
                    addNewChild(input, childList);
                    break;
                case 2:
                    System.out.println("\n--- All Children ---");
                    System.out.println(childList.showAllChildren());
                    break;
                case 3:
                    System.out.print("Enter cutoff score: ");
                    double cutoff = getDoubleInput(input);
                    System.out.println("\n--- Children Needing Tutors ---");
                    System.out.println(childList.getChildrenNeedingTutors(cutoff));
                    break;
                case 4:
                    System.out.print("Enter level (1-6): ");
                    int level = getIntInput(input);
                    System.out.println("\n--- Children at Level " + level + " ---");
                    System.out.println(childList.showAllChildren(level));
                    System.out.printf("Average score: %.2f%n", childList.getAverageScore(level));
                    break;
                case 5:
                    System.out.println("\n--- Top Scorers ---");
                    System.out.println(childList.getTopScorersPerLevel());
                    break;
                case 6:
                    manageChild(input, childList);
                    break;
                case 7:
                    System.out.print("Enter filename to save: ");
                    String saveFile = input.next();
                    childList.saveToFile(saveFile);
                    break;
                case 8:
                    System.out.print("Enter filename to load: ");
                    String loadFile = input.next();
                    childList.loadFromFile(loadFile);
                    break;
                case 9:
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose from 1 to 9.");
            }

        } while (option != 9);

        input.close();
    }

    private static void printMenu() {
        System.out.println("\n===== AGN Child Manager =====");
        System.out.println("1. Add a new Child");
        System.out.println("2. Show all Children");
        System.out.println("3. View Children who need tutors");
        System.out.println("4. View Average Score by Level");
        System.out.println("5. Show Top Scorers");
        System.out.println("6. Manage Child");
        System.out.println("7. Saving data to file");
        System.out.println("8. Loading data from file");
        System.out.println("9. Quit");
    }

    private static void addNewChild(Scanner input, ChildList list) {
        input.nextLine(); 
        System.out.print("Enter child name: ");
        String name = input.nextLine().trim();

        System.out.print("Enter level (1-6): ");
        int level = getIntInput(input);

        if (list.getChild(name) != null) {
            System.out.println("Child with this name already exists!");
            return;
        }

        Child newChild = new Child(name, level);
        if (list.addChild(newChild)) {
            System.out.println("Child added successfully!");
        } else {
            System.out.println("Failed to add child (invalid input or list full).");
        }
    }

    private static void manageChild(Scanner input, ChildList list) {
        input.nextLine();
        System.out.print("Enter child name to manage: ");
        String name = input.nextLine().trim();

        Child child = list.getChild(name);
        if (child == null) {
            System.out.println("Child not found.");
            return;
        }

        System.out.println("Current info: " + child.toString());

        System.out.println("a. Record Quiz Score");
        System.out.println("b. Assign Tutor to Child");
        System.out.println("c. Upgrade Child");
        System.out.println("d. Remove Child");
        System.out.print("Choose an action (a/b/c/d): ");
        String action = input.nextLine().trim().toLowerCase();

        switch (action) {
            case "a":
                System.out.print("Enter score (0–100): ");
                double score = getDoubleInput(input);
                child.recordScore(score);
                System.out.println("Score recorded.");
                break;
            case "b":
                System.out.print("Enter tutor name: ");
                String tutor = input.nextLine().trim();
                child.setTutorName(tutor);
                System.out.println("Tutor assigned.");
                break;
            case "c":
                child.upgrade();
                System.out.println("Child upgraded.");
                break;
            case "d":
                if (list.removeChild(name)) {
                    System.out.println("Child removed.");
                } else {
                    System.out.println("Failed to remove child.");
                }
                break;
            default:
                System.out.println("Invalid action.");
        }
    }

    private static int getIntInput(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static double getDoubleInput(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Enter a number: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}
