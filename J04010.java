import java.util.Locale;
import java.util.Scanner;



public class J04010 {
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
        public String dtich(Point a, Point b){
            double c1 = this.distance(a);
            double c2 = a.distance(b);
            double c3 = b.distance(this);
            double ans = 0.25 * Math.sqrt((c1 + c2 + c3) * (c1 + c2 - c3) * (c1 + c3 - c2) *(c2 + c3 - c1));
            double bankinh = (c1 * c2 * c3) / (4 * ans);
            double dientich = Math.PI * Math.pow((bankinh), 2);
            return String.format("%.3f", dientich);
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
            if(c1 <= 0 || c2 <= 0 || c3 <= 0 || c1 + c2 <= c3 || c2 + c3 <= c1 || c1 + c3 <= c2){
                System.out.println("INVALID");
            }
            else System.out.println(p1.dtich(p2, p3));
        }
    }
}
