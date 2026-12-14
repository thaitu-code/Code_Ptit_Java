import java.util.Scanner;

public class J06003 {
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

        @Override
        public String toString() {
            return String.format("%s %s %s", msv, hoten, sdt);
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
        int q = sc.nextInt();
        for(int i = 1; i <= q; i++){
            int x = sc.nextInt();
            System.out.printf("DANH SACH NHOM %d:\n", i);
            for(int j = 0; j < n; j++){
                if(x == sv[j].sn){
//                    System.out.println("1");
                    System.out.println(sv[j].toString());
                }
            }

            System.out.printf("Bai tap dang ky: %s\n", nhom[x - 1]);
        }
    }
}
