package service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BarangServiceTest {
    BarangService service = new BarangService();

    @Test
    void testSukses() {
        assertEquals(50000, service.hitungNilaiStok(10, 5000)); // Sukses
        assertEquals(0, service.hitungNilaiStok(0, 5000));      // Sukses
        assertEquals(1000, service.hitungNilaiStok(1, 1000));   // Sukses
    }

    @Test
    void testGagal() {
        // Test gagal karena input negatif
        assertThrows(IllegalArgumentException.class, () -> service.hitungNilaiStok(-1, 5000));
        // Test gagal karena hasil tidak sesuai
        assertNotEquals(100, service.hitungNilaiStok(10, 5000)); 
    }
}