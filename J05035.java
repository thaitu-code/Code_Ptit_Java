import java.util.Arrays;
import java.util.Scanner;

public class J05035 {
    static class tt{
        private int stt;
        private String msv;
        private String hoten;
        private String lop;
        private String email;
        private String dn;

        public tt() {
        }

        public tt(String msv, String hoten, String lop, String email, String dn) {
            this.msv = msv;
            this.hoten = hoten;
            this.lop = lop;
            this.email = email;
            this.dn = dn;
        }
        public void setstt(int i){
            this.stt = i;
        }
        @Override
        public String toString() {
            return String.format("%d %s %s %s %s %s", stt, msv, hoten, lop, email, dn);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        tt[] TT = new tt[n];
        sc.nextLine();
        for(int i = 0; i < n; i++){
            String msv = sc.nextLine();
            String ten = sc.nextLine();
            String ml = sc.nextLine();
            String mail = sc.nextLine();
            String dn = sc.nextLine();
            tt Tt1 = new tt(msv, ten, ml, mail, dn);
            Tt1.setstt(i + 1);
            TT[i] = Tt1;

        }
        Arrays.sort(TT, (x, y) -> {
            if(x.msv != y.msv){
                return x.msv.compareTo(y.msv);
            }
            else return 0;
        });
        int q = sc.nextInt();
        sc.nextLine();
        while(q-- > 0){
            String dn = sc.nextLine();
            for(int i = 0; i < n; i++){
                if(TT[i].dn.compareTo(dn) == 0){
                    System.out.println(TT[i].toString());
                }
            }
        }
    }
}

