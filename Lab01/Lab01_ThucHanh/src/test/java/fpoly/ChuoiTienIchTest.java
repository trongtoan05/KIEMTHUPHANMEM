package fpoly;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ChuoiTienIchTest {
    private final ChuoiTienIch chuoiTienIch = new ChuoiTienIch();

    @Test
    void daoNguoc_abc_returnsCba() {
        assertEquals("cba", chuoiTienIch.daoNguoc("abc"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"aba", "Level", "radar", "x"})
    void laDoiXung_returnsTrue(String value) {
        assertTrue(chuoiTienIch.laDoiXung(value));
    }

    @ParameterizedTest
    @CsvSource({
        "java, 2",
        "fpoly, 2",
        "xyz, 1",
        "bcd, 0"
    })
    void demNguyenAm_countsAeIouy(String value, int expected) {
        assertEquals(expected, chuoiTienIch.demNguyenAm(value));
    }
}
