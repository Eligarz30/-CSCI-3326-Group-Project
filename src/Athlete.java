public class Athlete extends Person {

    public Athlete(String sex, int age, double weight, double height, String goal) {

        super(sex, age, weight, height, goal);
    }
    @Override
    public void displayType() {
        System.out.println("User Type: Athlete");
    }
}