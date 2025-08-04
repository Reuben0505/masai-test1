public class UtilityTools {

    // a. Prime Employee Code Generator
    public static void printPrimeCodes(int start, int end) {
        System.out.println("\n--- Prime Employee Codes ---");
        outerLoop:
        for (int num = start; num <= end; num++) {
            if (num < 2) continue;
            for (int div = 2; div <= num / 2; div++) {
                if (num % div == 0) {
                    continue outerLoop;
                }
            }
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // b. ID Card Pattern Generator
    public static void printBadgePattern(int levels) {
        System.out.println("\n--- Badge Pattern ---");
        for (int i = 1; i <= levels; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // c. Compensation Calculator
    public static void calculateCompensation(float monthlyCTC) {
        int monthlyCTCInt = (int) monthlyCTC;
        System.out.println("\nMonthly CTC (float): " + monthlyCTC);
        System.out.println("Monthly CTC (int): " + monthlyCTCInt);

        int annualCTC = monthlyCTCInt * 12;
        annualCTC += 10000; // bonus
        System.out.println("Annual CTC (after bonus): " + annualCTC);
    }
}
