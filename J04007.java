import java.util.Scanner;

public class J04007 {
    static class nhanvien{
        private String hoten;
        private String gtinh;
        private String ns;
        private String dc;
        private String mst;
        private String nkhd;

        public nhanvien(String hoten, String gtinh, String ns, String dc, String mst, String nkhd) {
            this.hoten = hoten;
            this.gtinh = gtinh;
            this.ns = ns;
            this.dc = dc;
            this.mst = mst;
            this.nkhd = nkhd;
        }

        @Override
        public String toString() {
            return String.format("00001 %s %s %s %s %s %s", hoten, gtinh, ns, dc, mst, nkhd);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String hoten = sc.nextLine();
        String gt = sc.nextLine();
        String ns = sc.nextLine();
        String dc = sc.nextLine();
        String mst = sc.nextLine();
        String nkhd = sc.nextLine();
        nhanvien nv = new nhanvien(hoten, gt, ns, dc, mst, nkhd);
        System.out.println(nv.toString());
    }
}
