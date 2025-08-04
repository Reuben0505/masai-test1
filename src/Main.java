public class Main {
    public static void main(String[] args) {
        // Create employee object
        Employee emp = new Employee("Priya Mehra", 22, "Pune", 86.7f);

        // Print employee profile
        emp.printProfile();

        // Assign and print performance grade
        char grade = Performance.assignGrade(emp.getJoiningPercentage());
        emp.setPerformanceGrade(grade);
        System.out.println("Performance Grade: " + grade);

        // Print HR feedback
        Performance.printHRFeedback(grade);

        // Utility tools usage
        UtilityTools.printPrimeCodes(1, 50);
        UtilityTools.printBadgePattern(5);
        UtilityTools.calculateCompensation(58000.50f);
    }
}
