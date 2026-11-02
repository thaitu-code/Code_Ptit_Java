import java.util.Scanner;


public class J04004 {
    static class pso{
        private long a;
        private long b;

        private static long gcd(long a, long b){
            if(b == 0) return a;
            return gcd(b, a % b);
        }

        public pso(long a, long b){
            this.a = a;
            this.b = b;
        }

        public void rutgon(){
            long tmp = gcd(a, b);
            a /= tmp;
            b /= tmp;
        }
        public pso tongps(pso ps2){
            long tmp = this.b * ps2.b;
            long tu1 = this.a * ps2.b;
            long tu2 = ps2.a * this.b;
            long tu = tu1 + tu2;
            return new pso(tu, tmp);
        }

        @Override
        public String toString() {
            return a + "/" + b + "\n";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long d = sc.nextLong();
        pso ps1 = new pso(a, b);
        pso ps2 = new pso(c, d);
        ps1.rutgon();
        ps2.rutgon();
        pso ps = ps1.tongps(ps2);
        ps.rutgon();
        System.out.print(ps.toString());
    }
}
