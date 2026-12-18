import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

/**
 * Bộ test mong đợi (bản cuối, gộp Hán + Chính) cho SWT19: CharacterCounter.countCharacters.
 * 4 test: ít nhất để đạt 12/12 nhánh JaCoCo và cho mỗi bộ đếm cả giá trị 0 lẫn >= 1.
 */
public class ExpectedTest {

    // TC01 | input == null -> D1 vế trái true
    @Test
    public void tc01_rejectsNullInput() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> CharacterCounter.countCharacters(null));
        assertEquals("Input cannot be null or empty", error.getMessage());
    }

    // TC02 | "" -> D1 vế trái false, vế phải (isEmpty) true; biên độ dài 0
    @Test
    public void tc02_rejectsEmptyInput() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> CharacterCounter.countCharacters(""));
        assertEquals("Input cannot be null or empty", error.getMessage());
    }

    // TC03 | "A" -> D1 false, biên độ dài 1, isUpperCase true; 3 bộ đếm còn lại = 0
    @Test
    public void tc03_countsOneUppercaseCharacter() {
        Map<String, Integer> expected = Map.of(
                "UpperCase", 1,
                "LowerCase", 0,
                "Numeric", 0,
                "SpecialCharacter", 0);
        assertEquals(expected, CharacterCounter.countCharacters("A"));
    }

    // TC04 | "aaa55!" -> isUpperCase false, isLowerCase T/F, isDigit T/F; UpperCase = 0, 3 bộ đếm khác nhau (3, 2, 1)
    @Test
    public void tc04_countsLowercaseDigitsAndSpecialCharacters() {
        Map<String, Integer> expected = Map.of(
                "UpperCase", 0,
                "LowerCase", 3,
                "Numeric", 2,
                "SpecialCharacter", 1);
        assertEquals(expected, CharacterCounter.countCharacters("aaa55!"));
    }
}
