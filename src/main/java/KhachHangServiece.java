import java.util.List;
import java.util.ArrayList;
public class KhachHangServiece {
    private final List<KhachHang> list = new ArrayList<>();

    public List<KhachHang> getList() {
        return list;
    }
    private boolean trong(String s) {
        return s == null || s.isBlank();
    }

    public void them(KhachHang kh) {
        if (kh == null || trong(kh.getMaKH()) || trong(kh.getHoTen()) || trong(kh.getHangThanhVien())) {
             throw new IllegalArgumentException("cac truong khong duoc de tronog");
        }
        if (kh.getDiemTichLuy() < 0 || kh.getDiemTichLuy() > 10000) {
            throw new IllegalArgumentException("diem tu 0 - 10000");
        }
        list.add(kh);
    }
}
