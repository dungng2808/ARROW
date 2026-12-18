import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Bộ test mong đợi (bản cuối, gộp Quang + Kiều Anh) cho SWT02: TriangleClassifier.classifyTriangle.
 * 14 test: ít nhất để đạt 100% statement, 100% decision và 100% nhánh JaCoCo (28/28).
 */
public class ExpectedTest {

    // TC01 | a <= 0 (biên 0) -> D1 vế 1 true
    @Test
    public void tc01_aZero_invalidSide() {
        assertEquals("Invalid Side", TriangleClassifier.classifyTriangle(0, 5, 5));
    }

    // TC02 | b <= 0 -> D1 vế 1 false, vế 2 true
    @Test
    public void tc02_bZero_invalidSide() {
        assertEquals("Invalid Side", TriangleClassifier.classifyTriangle(5, 0, 5));
    }

    // TC03 | c <= 0 -> D1 vế 1, 2 false, vế 3 true
    @Test
    public void tc03_cZero_invalidSide() {
        assertEquals("Invalid Side", TriangleClassifier.classifyTriangle(5, 5, 0));
    }

    // TC04 | a > 200 (biên 201) -> D1 false, D2 vế 1 true
    @Test
    public void tc04_aAbove200_outOfRange() {
        assertEquals("Out of Range", TriangleClassifier.classifyTriangle(201, 5, 5));
    }

    // TC05 | b > 200 -> D2 vế 1 false, vế 2 true
    @Test
    public void tc05_bAbove200_outOfRange() {
        assertEquals("Out of Range", TriangleClassifier.classifyTriangle(5, 201, 5));
    }

    // TC06 | c > 200 -> D2 vế 1, 2 false, vế 3 true
    @Test
    public void tc06_cAbove200_outOfRange() {
        assertEquals("Out of Range", TriangleClassifier.classifyTriangle(5, 5, 201));
    }

    // TC07 | a + b <= c (1 + 2 == 3, biên 1) -> D2 false, D3 vế 1 true
    @Test
    public void tc07_abNotGreaterThanC_notATriangle() {
        assertEquals("Not a Triangle", TriangleClassifier.classifyTriangle(1, 2, 3));
    }

    // TC08 | a + c <= b (1 + 2 == 3) -> D3 vế 1 false, vế 2 true
    @Test
    public void tc08_acNotGreaterThanB_notATriangle() {
        assertEquals("Not a Triangle", TriangleClassifier.classifyTriangle(1, 3, 2));
    }

    // TC09 | b + c <= a (1 + 2 == 3) -> D3 vế 1, 2 false, vế 3 true
    @Test
    public void tc09_bcNotGreaterThanA_notATriangle() {
        assertEquals("Not a Triangle", TriangleClassifier.classifyTriangle(3, 1, 2));
    }

    // TC10 | a == b && b == c (biên 200) -> D3 false, D4 true
    @Test
    public void tc10_allEqual_equilateral() {
        assertEquals("Equilateral", TriangleClassifier.classifyTriangle(200, 200, 200));
    }

    // TC11 | a == b, b != c -> D4 false (vế 2), D5 vế 1 true
    @Test
    public void tc11_aEqualsB_isosceles() {
        assertEquals("Isosceles", TriangleClassifier.classifyTriangle(5, 5, 3));
    }

    // TC12 | b == c, a != b -> D4 false (vế 1), D5 vế 2 true
    @Test
    public void tc12_bEqualsC_isosceles() {
        assertEquals("Isosceles", TriangleClassifier.classifyTriangle(3, 5, 5));
    }

    // TC13 | a == c, a != b, b != c -> D5 vế 3 true
    @Test
    public void tc13_aEqualsC_isosceles() {
        assertEquals("Isosceles", TriangleClassifier.classifyTriangle(5, 3, 5));
    }

    // TC14 | 3 cạnh khác nhau -> D5 false
    @Test
    public void tc14_allDifferent_scalene() {
        assertEquals("Scalene", TriangleClassifier.classifyTriangle(3, 4, 5));
    }
}
