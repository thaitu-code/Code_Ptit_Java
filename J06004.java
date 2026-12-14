import java.util.Arrays;
import java.util.Scanner;

public class J06004 {
    static class sinhvien{
        private String msv;
        private String hoten;
        private String sdt;
        private int sn;

        public sinhvien() {
        }

        public sinhvien(String msv, String hoten, String sdt, int sn) {
            this.msv = msv;
            this.hoten = hoten;
            this.sdt = sdt;
            this.sn = sn;
        }

        public String toString(String S) {
            return String.format("%s %s %s %d %s", msv, hoten, sdt, sn, S);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        sinhvien[] sv = new sinhvien[n];
        for(int i = 0; i < n; i++){
            sc.nextLine();
            String msv = sc.nextLine();
            String hoten = sc.nextLine();
            String sdt = sc.nextLine();
            int sn = sc.nextInt();
            sinhvien SV = new sinhvien(msv, hoten, sdt, sn);
            sv[i] = SV;
        }
        String[] nhom= new String[m];
        sc.nextLine();
        for(int i = 0; i < m; i++){
            nhom[i] = sc.nextLine();
        }
        Arrays.sort(sv, (x, y) -> {
            return x.msv.compareTo(y.msv);
        });
        for(int i = 0; i < n; i++){
            System.out.println(sv[i].toString(nhom[sv[i].sn - 1]));

        }
    }
}
