public class ScholarshipEvaluator {
    public static String evaluateScholarship(double gpa, int credits, boolean hasDiscipline) {
        if (gpa < 0 || gpa > 4.0) {
            return "Invalid GPA";
        }
        if (credits < 0) {
            return "Invalid Credits";
        }
        if (hasDiscipline) {
            return "Not Eligible (Discipline)";
        }
        if (credits < 12) {
            return "Not Eligible (Credits)";
        }
        if (gpa >= 3.6) {
            return "Full Scholarship";
        }
        if (gpa >= 3.2) {
            return "Partial Scholarship";
        }
        if (gpa >= 2.5) {
            return "Encouragement";
        }
        return "Not Eligible (GPA)";
    }
}
