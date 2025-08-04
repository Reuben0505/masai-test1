public class Performance {

    public static char assignGrade(float joiningPercentage) {
        if (joiningPercentage > 90) {
            return 'A';
        } else if (joiningPercentage >= 75) {
            return 'B';
        } else if (joiningPercentage >= 60) {
            return 'C';
        } else {
            return 'D';
        }
    }

    public static void printHRFeedback(char grade) {
        switch (grade) {
            case 'A':
                System.out.println("HR Feedback: Star Performer");
                break;
            case 'B':
                System.out.println("HR Feedback: Strong Start");
                break;
            case 'C':
                System.out.println("HR Feedback: Satisfactory");
                break;
            case 'D':
                System.out.println("HR Feedback: Needs Mentorship");
                break;
            default:
                System.out.println("HR Feedback: Not Available");
        }
    }
}

