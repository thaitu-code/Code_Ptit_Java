import java.util.Scanner;

public class J04014 {
    static class phanso{
        private long a;
        private long b;

        public phanso() {
        }

        public phanso(long a, long b) {
            this.a = a;
            this.b = b;
        }
        public long ucln(long x, long y){
            if(y == 0) return x;
            return ucln(y, x % y);
        }
        public phanso rutgon(){
            long tmp = ucln(a, b);
            a /= tmp;
            b /= tmp;
            return this;
        }
        public phanso congpso(phanso ps1, phanso ps2){
            phanso ps = new phanso();
            ps.b = ps1.b * ps2.b;
            ps.a = (ps1.a * ps2.b) + (ps2.a * ps1.b);
            return ps.rutgon();
        }
        public phanso nhanpso(phanso ps1, phanso ps2){
            phanso ps = new phanso();
            ps.a = ps1.a * ps2.a;
            ps.b = ps1.b * ps2.b;
            return ps.rutgon();
        }

        @Override
        public String toString() {
            return a   + "/" + b;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while (n-->0){
            long a = sc.nextLong();
            long b = sc.nextLong();
            long c = sc.nextLong();
            long d = sc.nextLong();
            phanso ps1 = new phanso(a, b);
            phanso ps2 = new phanso(c, d);
            phanso ps3 = new phanso();
            phanso ps4 = new phanso();
            ps3 = ps1.congpso(ps1, ps2);
            ps3 = ps1.nhanpso(ps3, ps3);
            ps4 = ps1.nhanpso(ps1, ps2);
            ps4 = ps1.nhanpso(ps4, ps3);
            System.out.print(ps3.toString() + " ");
            System.out.println(ps4.toString());
        }

    }
}
