public class Employee {
    private String name;
    private int age;
    private String city;
    private float joiningPercentage;
    private char performanceGrade;

    public static final String COMPANY_NAME = "HDFC Life";

    public Employee(String name, int age, String city, float joiningPercentage) {
        this.name = name;
        this.age = age;
        this.city = city;
        this.joiningPercentage = joiningPercentage;
        this.performanceGrade = 'D'; // default grade
    }

    // Getters and Setters
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCity() { return city; }
    public float getJoiningPercentage() { return joiningPercentage; }
    public char getPerformanceGrade() { return performanceGrade; }

    public void setPerformanceGrade(char grade) {
        this.performanceGrade = grade;
    }

    public void printProfile() {
        System.out.println("Welcome to " + COMPANY_NAME + "!");
        System.out.println("Employee: " + name + " | Age: " + age + " | City: " + city);
        System.out.println("Joining Percentage: " + joiningPercentage);
    }
}
