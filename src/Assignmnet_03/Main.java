package Assignmnet_03;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        BinarySearchTree tree = new BinarySearchTree();

        while (true) {
            
            displayMenu();
            int choice = readInt(input, "Choose: ");

            switch (choice) {

                case 1:
                    addBuilding(tree, input);
                    break;

                case 2:
                    searchBuilding(tree, input);
                    break;

                case 3:
                    deleteBuilding(tree, input);
                    break;

                case 4:
                    tree.inorder();
                    break;

                case 5:
                    tree.preorder();
                    break;

                case 6:
                    tree.postorder();
                    break;

                case 7:
                    displayBuildingId("Minimum Building ID", tree.findMin());
                    break;

                case 8:
                    displayBuildingId("Maximum Building ID", tree.findMax());
                    break;

                case 9:
                    System.out.println("Total Buildings: " + tree.countNodes());
                    break;

                case 10:
                    System.out.println("Tree Height (Edges): " + tree.height());
                    break;

                case 0:
                    System.out.println("Exiting...");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void displayMenu() {

        System.out.println("\n======= UNIVERSITY BUILDINGS DIRECTORY =======");

        System.out.println("1. Add New Building");
        System.out.println("2. Search for Building");
        System.out.println("3. Delete Building");
        System.out.println("4. Display Inorder Traversal");
        System.out.println("5. Display Preorder Traversal");
        System.out.println("6. Display Postorder Traversal");
        System.out.println("7. Find Minimum Building ID");
        System.out.println("8. Find Maximum Building ID");
        System.out.println("9. Count Total Buildings");
        System.out.println("10. Display Tree Height");
        System.out.println("0. Exit");
    }

    private static int readInt(Scanner input, String prompt) {

        while (true) {

            System.out.print(prompt);

            String value = input.nextLine().trim();

            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter an integer.");
            }
        }
    }

    private static int readBuildingId(Scanner input) {

        while (true) {

            int id = readInt(input, "Enter Building ID: ");

            if (id > 0) {
                return id;
            }
            
            System.out.println("Building ID must be positive.");
        }
    }

    private static String readText(Scanner input, String prompt) {

        while (true) {
            
            System.out.print(prompt);
            String value = input.nextLine();

            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    private static void addBuilding(BinarySearchTree tree, Scanner input) {

        int id = readBuildingId(input);
        String name = readText(input, "Enter Building Name: ");
        String type = readText(input, "Enter Building Type: ");
        Building building = new Building(id, name, type);

        if (tree.insert(building)) {
            System.out.println("Building added successfully.");
        } else {
            System.out.println("Building ID already exists.");
        }
    }

    private static void searchBuilding(BinarySearchTree tree, Scanner input) {
        
        int id = readBuildingId(input);
        Building result = tree.search(id);
        
        if (result != null) {
            System.out.println(result);
        } else {
            System.out.println("Building not found.");
        }
    }

    private static void deleteBuilding(BinarySearchTree tree, Scanner input) {
        int id = readBuildingId(input);
        if (tree.delete(id)) {
            System.out.println("Building deleted successfully.");
        } else {
            System.out.println("Building not found.");
        }
    }

    private static void displayBuildingId(String label, Integer id) {
        if (id == null) {
            System.out.println("Tree is empty.");
        } else {
            System.out.println(label + ": " + id);
        }
    }
}
