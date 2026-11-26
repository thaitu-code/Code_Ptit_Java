import java.util.Arrays;
import java.util.Scanner;

public class J05029 {
    static class dn{
        private String mdn;
        private String ten;
        private int sl;

        public dn() {
        }

        public dn(String mdn, String ten, int sl) {
            this.mdn = mdn;
            this.ten = ten;
            this.sl = sl;
        }

        @Override
        public String toString() {
            return String.format("%s %s %d", mdn, ten, sl);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        dn[] DN = new dn[n];
        for(int i = 1; i<= n; i++){
            sc.nextLine();
            String mdn = sc.nextLine();
            String ten = sc.nextLine();
            int sl = sc.nextInt();
            dn DN1 = new dn(mdn, ten, sl);
            DN[i - 1] = DN1;
        }
        Arrays.sort(DN, (x, y) -> {
            if(x.sl != y.sl){
                return Integer.compare(y.sl, x.sl);
            }
            else return x.mdn.compareTo(y.mdn);
        });
        int q = sc.nextInt();
        while(q-->0){
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println(String.format("DANH SACH DOANH NGHIEP NHAN TU %d DEN %d SINH VIEN:", a, b));
            for(int i = 0; i < n; i++){
                if(DN[i].sl >= a && DN[i].sl <= b){
                    System.out.println(DN[i].toString());
                }
            }
        }
    }
}
