import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.HashMap;
import org.junit.jupiter.api.Test;

/**
 * Bộ test mong đợi (bản gộp Quang + Kiều Anh) cho SWT12: CharacterCounter.countCharacters.
 * Lập từ spec.md. ID khớp design_KieuAnh.md.
 */
public class ExpectedTest {

    // TC01 | đủ 4 loại ký tự -> D1–D4 true/false, mỗi bộ đếm = 1
    @Test
    public void tc01_allCharacterTypes() {
        HashMap<String, Integer> result = CharacterCounter.countCharacters("Aa1!");
        assertEquals(4, result.size());
        assertEquals(1, result.get("UpperCase"));
        assertEquals(1, result.get("LowerCase"));
        assertEquals(1, result.get("Numeric"));
        assertEquals(1, result.get("SpecialCharacter"));
    }

    // TC02 | chuỗi rỗng -> vòng lặp 0 lần, mỗi bộ đếm = 0
    @Test
    public void tc02_emptyString_allZero() {
        HashMap<String, Integer> result = CharacterCounter.countCharacters("");
        assertEquals(4, result.size());
        assertEquals(0, result.get("UpperCase"));
        assertEquals(0, result.get("LowerCase"));
        assertEquals(0, result.get("Numeric"));
        assertEquals(0, result.get("SpecialCharacter"));
    }

    // TC03 | input null -> NullPointerException (hành vi hiện tại của code, đề không quy định)
    @Test
    public void tc03_nullInput_throwsNpe() {
        assertThrows(NullPointerException.class, () -> CharacterCounter.countCharacters(null));
    }
}
