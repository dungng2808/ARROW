import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Bộ test mong đợi (bản cuối, gộp Quang + Kiều Anh) cho SWT01: ScholarshipEvaluator.evaluateScholarship.
 * 9 test: ít nhất để đạt 100% statement, 100% decision và 100% nhánh JaCoCo (16/16).
 */
public class ExpectedTest {

    // TC01 | gpa < 0 (biên -0.01) -> D1 vế trái true
    @Test
    public void tc01_negativeGpa_invalidGpa() {
        assertEquals("Invalid GPA", ScholarshipEvaluator.evaluateScholarship(-0.01, 15, false));
    }

    // TC02 | gpa > 4.0 (biên 4.01) -> D1 vế trái false, vế phải true
    @Test
    public void tc02_gpaAbove4_invalidGpa() {
        assertEquals("Invalid GPA", ScholarshipEvaluator.evaluateScholarship(4.01, 15, false));
    }

    // TC03 | credits < 0 (biên -1) -> D1 false, D2 true
    @Test
    public void tc03_negativeCredits_invalidCredits() {
        assertEquals("Invalid Credits", ScholarshipEvaluator.evaluateScholarship(3.5, -1, false));
    }

    // TC04 | hasDiscipline = true -> D2 false, D3 true
    @Test
    public void tc04_hasDiscipline_notEligible() {
        assertEquals("Not Eligible (Discipline)", ScholarshipEvaluator.evaluateScholarship(3.5, 15, true));
    }

    // TC05 | credits < 12 (biên 11) -> D3 false, D4 true
    @Test
    public void tc05_creditsBelow12_notEligible() {
        assertEquals("Not Eligible (Credits)", ScholarshipEvaluator.evaluateScholarship(3.5, 11, false));
    }

    // TC06 | gpa >= 3.6, credits >= 12 (biên 3.6, 12) -> D4 false, D5 true
    @Test
    public void tc06_gpaFull_fullScholarship() {
        assertEquals("Full Scholarship", ScholarshipEvaluator.evaluateScholarship(3.6, 12, false));
    }

    // TC07 | 3.2 <= gpa < 3.6 (biên 3.2) -> D5 false, D6 true
    @Test
    public void tc07_gpaPartial_partialScholarship() {
        assertEquals("Partial Scholarship", ScholarshipEvaluator.evaluateScholarship(3.2, 15, false));
    }

    // TC08 | 2.5 <= gpa < 3.2 (biên 2.5) -> D6 false, D7 true
    @Test
    public void tc08_gpaEncouragement_encouragement() {
        assertEquals("Encouragement", ScholarshipEvaluator.evaluateScholarship(2.5, 15, false));
    }

    // TC09 | gpa < 2.5 (biên 2.49) -> D7 false
    @Test
    public void tc09_gpaLow_notEligible() {
        assertEquals("Not Eligible (GPA)", ScholarshipEvaluator.evaluateScholarship(2.49, 15, false));
    }
}
