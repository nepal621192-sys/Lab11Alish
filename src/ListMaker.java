import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ListMaker {
    Scanner scan = new Scanner(System.in);
    public static ArrayList<String> list = new ArrayList<>();

    static void main(String[] args) {
        //Assign
        list.addAll(Arrays.asList("Pencil", "Car", "Plane", "Cloud", "Class", "Computer", "Lamp", "Chair", "Ladder", "Picture"));

        System.out.println("Welcome to List Maker!");
        System.out.println("Current List:");
        printList();
    }

    public static void addValue(Scanner scan, String value) {
        value = InputHelper.getNonZeroLenString(scan, "Input String value to add:");
        list.add(value);
    }

    public static void deleteValue(Scanner scan, int index) {
        index = InputHelper.getRangedInt(scan, "Input index of value to remove:", 0, list.size());
        list.remove(index);
    }

    public static void printList() {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + " - " + list.get(i));
        }
    }
}
