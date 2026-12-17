public class nam {
    public static boolean nam(int nam) {
        if (nam <1 || nam  > 9999) {
            throw new IllegalArgumentException("nam tu 1 - 9999");
        }
        if (nam % 4 == 0 && nam % 100 !=0 || nam % 400 == 0) {
            return true;
        }   else {
            return false;
        }
    }
}
