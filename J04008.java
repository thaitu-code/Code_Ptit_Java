import java.util.Scanner;



public class J04008 {
    static class Point{
        private double a;
        private double b;

        public Point(){
            this.a = 0;
            this.b = 0;
        }

        public Point(double a, double b){
            this.a = a;
            this.b = b;
        }

        public Point(Point p){
            this.a = p.a;
            this.b = p.b;
        }

        public double getA() {
            return a;
        }

        public double getB() {
            return b;
        }

        public double distance(Point secondPoint){
            double dis = Math.sqrt((this.a - secondPoint.a) * (this.a - secondPoint.a) + (this.b
                    - secondPoint.b) * (this.b - secondPoint.b));
            return dis;
        }

        @Override
        public String toString() {
            return "Point{" +
                    "a=" + a +
                    ", b=" + b +
                    '}';
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n-->0){
            double a = sc.nextDouble();
            double b = sc.nextDouble();
            double c = sc.nextDouble();
            double d = sc.nextDouble();
            double e = sc.nextDouble();
            double f = sc.nextDouble();
            Point p1 = new Point(a, b);
            Point p2 = new Point(c, d);
            Point p3 = new Point(e, f);
            double c1 = p1.distance(p2);
            double c2 = p2.distance(p3);
            double c3 = p3.distance(p1);
            if(c1 + c2 <= c3 || c2 + c3 <= c1 || c1 + c3 <= c2){
                System.out.println("INVALID");
            }
            else System.out.printf("%.3f\n", c1 + c2 + c3);
        }
    }
}
