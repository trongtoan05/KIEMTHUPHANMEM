package fpoly;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MayTinhTest {
    private final MayTinh mt = new MayTinh();

    @Test
    void testCong() {
        int ketQua = mt.cong(2, 3);
        assertEquals(5, ketQua);
    }

    @Test
    void testTru() {
        assertEquals(-1, mt.tru(2, 3));
    }

    @Test
    void testNhan() {
        assertEquals(0, mt.nhan(7, 0));
    }

    @Test
    void testLaSoDuong() {
        assertTrue(mt.laSoDuong(10));
        assertFalse(mt.laSoDuong(0));
        assertFalse(mt.laSoDuong(-4));
    }
}
