import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {
    public static ArrayList <String> list = new ArrayList<String>();

    public static void main(String[] args) {
        boolean quitProgram = false;
        String currentOption;
        String confirmQuit;
        Scanner scan = new Scanner(System.in);
        do {
            currentOption = InputHelper.getRegExString(scan, "Options:\nA - Add an item to the list\nD - Delete an item from the list\nP - Print the list\nQ - Quit the program", "[AaDdPpQq]");
            if (currentOption.equalsIgnoreCase("A")) {
                addItem(InputHelper.getNonZeroLenString(scan, "Enter what you want to add."));
            }
            if (currentOption.equalsIgnoreCase("D")) {
                deleteItem(InputHelper.getRangedInt(scan, "Enter the index of what you want removed.", 0, list.size() - 1));
            }
            if (currentOption.equalsIgnoreCase("P")) {
                printList();
            }
            else if (currentOption.equalsIgnoreCase("Q")) {
                confirmQuit = InputHelper.getYNConfirm(scan, "Are you sure you want to quit? [Y/N]");
                quitProgram = endProgram(confirmQuit);
            }
        } while (!quitProgram);
    }

    public static void addItem(String item) {
        list.add(item);
    }

    public static void deleteItem(int item) {
        list.remove(item);
    }

    public static void printList() {
        System.out.println("\nCurrent list:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + " - " + list.get(i));
        }
        System.out.println();
    }

    public static boolean endProgram(String confirmQuit) {
        return confirmQuit.equalsIgnoreCase("Y");
    }
}
