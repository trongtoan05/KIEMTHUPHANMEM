package fpoly;

public class ChuoiTienIch {
    public String daoNguoc(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public boolean laDoiXung(String s) {
        String normalized = s.toLowerCase();
        return normalized.equals(daoNguoc(normalized));
    }

    public int demNguyenAm(String s) {
        int count = 0;
        String lower = s.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            if ("aeiouy".indexOf(lower.charAt(i)) >= 0) {
                count++;
            }
        }
        return count;
    }
}
