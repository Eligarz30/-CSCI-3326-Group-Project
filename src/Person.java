public class Person {
    private String sex;
    private int age;
    private double weight;
    private double height;
    private String goal;

    public Person(String sex, int age, double weight, double height, String goal) {

        this.sex = sex;
        this.age = age;
        this.weight = weight;
        this.height = height;
        this.goal = goal;
    }
    public String getSex() {
        return sex;
    }

    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }

    public double getHeight() {
        return height;
    }

    public String getGoal() {
        return goal;
    }
    public void displayType() {
        System.out.println("User Type: Regular Person");
    }
}
