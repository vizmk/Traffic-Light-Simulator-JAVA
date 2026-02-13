import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        System.out.println("Welcome to the traffic management system!\nInput the number of roads:");
        int numOfRoads = input();
        System.out.println("Input the interval:");
        int interval = input();

        loop:while (true) {
            System.out.println("Menu:\n1. Add road\n2. Delete road\n3. Open system\n0. Quit");
            String option = scanner.nextLine();
            switch (option.matches("[0123]") ? Integer.parseInt(option) : -1) {
                case 0 -> {break loop;}
                case 1 -> System.out.println("Road added");
                case 2 -> System.out.println("Road deleted");
                case 3 -> System.out.println("System opened");
                default -> System.out.println("Incorrect option");
            }scanner.nextLine();
        }
    }

    static Scanner scanner = new Scanner(System.in);

    static int input() {
        String in = scanner.nextLine();
        while (!in.matches("\\d+") || in.matches("0")) {
            System.out.println("Error! Incorrect input. Try again:");
            in = scanner.nextLine();
        }
        return Integer.parseInt(in);
    }
}