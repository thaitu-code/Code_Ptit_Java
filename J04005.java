import java.util.Scanner;

public class J04005 {
    static class Thisinh{
        private String hoten;
        private String ns;
        private float a, b, c;

        public Thisinh() {
        }

        public Thisinh(String hoten, String ns, float a, float b, float c) {
            this.hoten = hoten;
            this.ns = ns;
            this.a = a;
            this.b = b;
            this.c = c;
        }

        public float tongdiem(){
            return a + b + c;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String hoten = sc.nextLine();
        String ns = sc.nextLine();
        float a = sc.nextFloat();
        float b = sc.nextFloat();
        float c = sc.nextFloat();
        Thisinh ts = new Thisinh(hoten, ns, a, b, c);
        System.out.printf(hoten + " " + ns + " " + ts.tongdiem());


    }
}
