import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.util.*;

public class Main {

    static class Nhanvien {
        private String ma;
        private String hoten;
        private boolean gioitinh;
        private double luong;

        public Nhanvien(String ma, String hoten, boolean gioitinh, double luong) {
            this.ma = ma.trim();
            this.hoten = hoten.trim();
            this.gioitinh = gioitinh;
            this.luong = luong;
        }

        public String getHoten() {
            return hoten;
        }

        // Lấy tên chính (từ cuối cùng)
        public String getTen() {
            String[] a = hoten.trim().split("\\s+");
            return a[a.length - 1];
        }

        // Lấy phần họ và đệm (các từ đứng trước tên) để so sánh khi trùng tên
        public String getHoDem() {
            String[] a = hoten.trim().split("\\s+");
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < a.length - 1; i++) {
                sb.append(a[i]).append(" ");
            }
            return sb.toString().trim();
        }

        public String getHienThiGioiTinh() {
            return this.gioitinh ? "nam" : "nu";
        }

        @Override
        public String toString() {
            // Loại bỏ phần thập phân .0 nếu lương là số nguyên (VD: 20000.0 -> 20000)
            String l = BigDecimal.valueOf(luong)
                    .stripTrailingZeros()
                    .toPlainString();

            return ma + " " + hoten + " " + getHienThiGioiTinh() + " " + l;
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("nhanvien.dat"));
        List<Nhanvien> lis = new ArrayList<>();

        while (sc.hasNextLine()) {
            String tmp = sc.nextLine().trim();
            // Bỏ qua các dòng trống trong file để tránh lỗi
            if (tmp.isEmpty()) {
                continue;
            }

            String[] words = tmp.split("/");
            if (words.length >= 4) {
                Nhanvien nv = new Nhanvien(
                        words[0],
                        words[1],
                        Boolean.parseBoolean(words[2].trim()),
                        Double.parseDouble(words[3].trim())
                );
                lis.add(nv);
            }
        }

        // Sắp xếp theo Tên trước, nếu trùng Tên thì sắp xếp theo Họ Đệm (không phân biệt hoa thường)
        lis.sort(
                Comparator.comparing(Nhanvien::getTen, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(Nhanvien::getHoDem, String.CASE_INSENSITIVE_ORDER)
        );

        for (Nhanvien nv : lis) {
            System.out.println(nv);
        }

        sc.close();
    }
}