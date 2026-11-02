import java.util.Scanner;



public class J04003 {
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

        @Override
        public String toString() {
            return a + "/" + b + "\n";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        pso ps = new pso(a, b);
        ps.rutgon();
        System.out.print(ps.toString());
    }
}