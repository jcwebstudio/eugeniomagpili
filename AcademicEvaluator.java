public class AcademicEvaluator {
    public static void main(String[] args) {
        double gwa = 94.5;
        int lowestGrade = 88;

        String status = evaluateStatus(gwa, lowestGrade);
        System.out.println("Academic Status: " + status);
    }

    private static String evaluateStatus(double gwa, int lowestGrade) {
        if (gwa < 90.0) {
            return "Regular Passing Grade";
        }

        if (lowestGrade < 85) {
            return "Honors Disqualified due to grade below minimum requirement";
        }

        int tier = (gwa >= 98.0) ? 3 : (gwa >= 95.0) ? 2 : 1;

        return switch (tier) {
            case 3 -> "With Highest Honors";
            case 2 -> "With High Honors";
            default -> "With Honors";
        };
    }
}
