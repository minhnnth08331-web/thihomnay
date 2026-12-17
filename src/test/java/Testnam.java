import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
public class Testnam {
    @Test
    void namminhople() {
        assertEquals(true,nam.nam(4));
    }
    @Test
    void nammaxhople() {
        assertEquals(true,nam.nam(400));
    }
    @Test
    void namkhonghople() {
        assertEquals(false, nam.nam(2023));
    }
    @Test
    void namkhonghople2() {
        assertEquals(false, nam.nam(2022));
    }
    @Test
    void nammaxkhonghople() {
        assertThrows(IllegalArgumentException.class, () -> nam.nam(10000));
    }
    @Test
    void namminkhonghople() {
        assertThrows(IllegalArgumentException.class, () -> nam.nam(0));
    }
}
