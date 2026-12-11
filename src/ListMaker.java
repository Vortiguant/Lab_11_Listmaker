import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> items = new ArrayList<>();
        boolean quit = false;
        do {
            System.out.println("[A]dd  [D]elete  [I]nsert  [P]rint  [Q]uit");
            printList(items);
            String command = SafeInput.getRegExString(input, "Command", "[AaDdIiPpQq]").toUpperCase();
            switch (command) {
                case "A":
                    addItem(input, items);
                    break;
                case "D":
                    deleteItem(input, items);
                    break;
                case "I":
                    insertItem(input, items);
                    break;
                case "P":
                    printList(items);
                    break;
                case "Q":
                    quit = confirmQuit(input);
                    break;
            }
        } while (!quit);
    }

    private static void printList(ArrayList<String> items) {
        if (items.isEmpty()) {
            System.out.println("(Empty list)");
        }
        for (int index = 0; index < items.size(); index++) {
            System.out.printf("%d. %s%n", index + 1, items.get(index));
        }
    }

    private static void addItem(Scanner input, ArrayList<String> items) {
        items.add(SafeInput.getNonZeroLenString(input, "New item"));
    }

    private static void deleteItem(Scanner input, ArrayList<String> items) {
        if (items.isEmpty()) {
            System.out.println("There are no items to delete.");
            return;
        }
        int position = SafeInput.getRangedInt(input, "Item number to delete", 1, items.size());
        System.out.println("Deleted: " + items.remove(position - 1));
    }

    private static void insertItem(Scanner input, ArrayList<String> items) {
        int position = SafeInput.getRangedInt(input, "Position to insert", 1, items.size() + 1);
        String item = SafeInput.getNonZeroLenString(input, "New item");
        items.add(position - 1, item);
    }

    private static boolean confirmQuit(Scanner input) {
        return SafeInput.getYNConfirm(input, "Are you sure you want to quit?");
    }
}
