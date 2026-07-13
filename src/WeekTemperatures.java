import java.util.ArrayList;
import java.util.Scanner;

public class WeekTemperatures {

    public static void main(String[] args) {

        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temperatures = new ArrayList<>();

        days.add("Monday");
        temperatures.add(72.5);

        days.add("Tuesday");
        temperatures.add(74.0);

        days.add("Wednesday");
        temperatures.add(71.8);

        days.add("Thursday");
        temperatures.add(75.2);

        days.add("Friday");
        temperatures.add(76.4);

        days.add("Saturday");
        temperatures.add(78.1);

        days.add("Sunday");
        temperatures.add(73.6);

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a day of the week (Monday-Sunday) or type 'week': ");
        String userInput = input.nextLine();

        if (userInput.equalsIgnoreCase("week")) {

            double total = 0;

            System.out.println("\nWeekly Temperatures:");

            for (int i = 0; i < days.size(); i++) {
                System.out.println(days.get(i) + ": " + temperatures.get(i) + "°F");
                total += temperatures.get(i);
            }

            double average = total / temperatures.size();

            System.out.printf("\nWeekly Average Temperature: %.2f°F%n", average);

        } else {

            boolean found = false;

            for (int i = 0; i < days.size(); i++) {

                if (days.get(i).equalsIgnoreCase(userInput)) {
                    System.out.println(days.get(i) + ": " + temperatures.get(i) + "°F");
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Invalid day entered.");
            }
        }

        input.close();
    }
}