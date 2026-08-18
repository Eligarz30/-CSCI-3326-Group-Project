public class CalorieCalculator {
    public static int calculationsPerformed = 0;
    public double calculateBMR(Person person) {
        calculationsPerformed++;
        double bmr;

        if (person.getSex().equalsIgnoreCase("male")) {

            bmr = (10 * person.getWeight())
                    + (6.25 * person.getHeight())
                    - (5 * person.getAge())
                    + 5;

        } else {

            bmr = (10 * person.getWeight())
                    + (6.25 * person.getHeight())
                    - (5 * person.getAge())
                    - 161;
        }

        return bmr;
    }
    public double calculateMaintenance(double bmr, int activityLevel) {

        double calories;

        if (activityLevel == 1) {
            calories = bmr * 1.2;

        } else if (activityLevel == 2) {
            calories = bmr * 1.375;

        } else if (activityLevel == 3) {
            calories = bmr * 1.55;

        } else if (activityLevel == 4) {
            calories = bmr * 1.725;

        } else {
            calories = bmr * 1.9;
        }

        return calories;
    }
    public double calculateGoalCalories(double maintenance, String goal) {

        if (goal.equalsIgnoreCase("lose")) {
            return maintenance - 500;

        } else if (goal.equalsIgnoreCase("gain")) {
            return maintenance + 300;

        } else {
            return maintenance;
        }
    }
    public double calculateProtein(Person person) {

        return person.getWeight() * 1.6;
    }
    public double calculateFat(Person person) {
        return person.getWeight() * 0.8;
    }

    public double calculateCarbs(double goalCalories, double protein, double fat) {

        double proteinCalories = protein * 4;
        double fatCalories = fat * 9;

        double remainingCalories = goalCalories - proteinCalories - fatCalories;

        return remainingCalories / 4;
    }
    public static void displayProgramName() {
        System.out.println("Calorie Calculator Program");
    }
}
