import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
public class testDiem {
    KhachHangServiece s;
    KhachHang kh(int diem) {
        return new KhachHang("KH1", "nguyen", 20, diem, "bac");
    }
    @BeforeEach
    void init() {
        s = new KhachHangServiece();
    }
    @Test
    void themDiemBienMin() {
        s.them(kh(1));
        assertEquals(1, s.getList().size());
    }
    @Test
    void themDiemBienMax() {
        s.them(kh(10000));
        assertEquals(1, s.getList().size());
    }
    @Test
    void themDiemHopLe() {
        s.them(kh(5000));
        assertEquals(1, s.getList().size());
    }
    @Test
    void themDiemkhonghopBienMin() {
        assertThrows(IllegalArgumentException.class, () -> s.them(kh(-1)));
    }
    @Test
    void themDiemkhonghopBienMax() {
        assertThrows(IllegalArgumentException.class, () -> s.them(kh(10001)));
    }
    @Test
    void themtrong1() {
        assertThrows(IllegalArgumentException.class, () -> s.them(new KhachHang(" ", "minh", 20, 5000, "ads")));
    }
    @Test
    void themtrong2() {
        assertThrows(IllegalArgumentException.class, () -> s.them(new KhachHang("kh12", "", 20, 5000, "ads")));
    }
    @Test
    void themtrong3() {
        assertThrows(IllegalArgumentException.class, () -> s.them(new KhachHang("Kh12", "minh", 20, 5000, null)));
    }
}
