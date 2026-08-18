import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        CalorieCalculator.displayProgramName();

        System.out.println("===== Calorie Calculator =====");

        System.out.print("Enter sex (male/female): ");
        String sex = input.nextLine();

        while (!sex.equalsIgnoreCase("male") && !sex.equalsIgnoreCase("female")) {
            System.out.println("Invalid sex. Try again.");
            System.out.print("Enter sex (male/female): ");
            sex = input.nextLine();
        }

        System.out.print("Enter age (6-100): ");
        int age = input.nextInt();

        while (age < 6 || age > 100) {
            System.out.println("Invalid age. Try again.");
            System.out.print("Enter age (6-100): ");
            age = input.nextInt();
        }


        System.out.print("Enter weight in kg (20-300): ");
        double weight = input.nextDouble();

        while (weight < 20 || weight > 300) {
            System.out.println("Invalid weight. Try again.");
            System.out.print("Enter weight in kg (20-300): ");
            weight = input.nextDouble();
        }


        System.out.print("Enter height in cm (50-250): ");
        double height = input.nextDouble();

        while (height < 50 || height > 250) {
            System.out.println("Invalid height. Try again.");
            System.out.print("Enter height in cm (50-250): ");
            height = input.nextDouble();
        }





        input.nextLine();

        System.out.print("Enter goal (lose/maintain/gain): ");
        String goal = input.nextLine();

        while (!goal.equalsIgnoreCase("lose")
                && !goal.equalsIgnoreCase("maintain")
                && !goal.equalsIgnoreCase("gain")) {

            System.out.println("Invalid goal. Try again.");
            System.out.print("Enter goal (lose/maintain/gain): ");
            goal = input.nextLine();
        }

        System.out.println();
        System.out.println("Activity Level:");
        System.out.println("1 - Sedentary");
        System.out.println("2 - Lightly Active");
        System.out.println("3 - Moderately Active");
        System.out.println("4 - Very Active");
        System.out.println("5 - Extremely Active");

        System.out.print("Choose activity level: ");
        int activityLevel = input.nextInt();

        if (activityLevel < 1 || activityLevel > 5) {
            System.out.println("Invalid activity level.");
            return;
        }

        Person person;

        if (activityLevel == 1 || activityLevel == 2) {
            person = new Person(sex, age, weight, height, goal);
        } else {
            person = new Athlete(sex, age, weight, height, goal);
        }

        CalorieCalculator calculator = new CalorieCalculator();

        double bmr = calculator.calculateBMR(person);
        double maintenance = calculator.calculateMaintenance(bmr, activityLevel);
        double goalCalories = calculator.calculateGoalCalories(maintenance, goal);
        double protein = calculator.calculateProtein(person);
        double fat = calculator.calculateFat(person);
        double carbs = calculator.calculateCarbs(goalCalories, protein, fat);

        System.out.println();
        System.out.println("===== Results =====");
        person.displayType();
        System.out.printf("BMR: %.0f calories%n", bmr);
        System.out.printf("Maintenance Calories: %.0f calories%n", maintenance);
        System.out.printf("Recommended Calories: %.0f calories%n", goalCalories);
        System.out.printf("Recommended Protein: %.0f grams%n", protein);
        System.out.printf("Recommended Fat: %.0f grams%n", fat);
        System.out.printf("Recommended Carbs: %.0f grams%n", carbs);

    }
}

