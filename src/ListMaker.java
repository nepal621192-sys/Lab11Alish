import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ListMaker {
    Scanner scan = new Scanner(System.in);
    public static ArrayList<String> list = new ArrayList<>();

    static void main(String[] args) {
        //Assign
        list.addAll(Arrays.asList("Pencil", "Car", "Plane", "Cloud", "Class", "Computer", "Lamp", "Chair", "Ladder", "Picture"));

    }

    public static void addValue(Scanner scan, String value) {
        value = InputHelper.getNonZeroLenString(scan, "Input String value to add:");
        list.add(value);
    }
}
