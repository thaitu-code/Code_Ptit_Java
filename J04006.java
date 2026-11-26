import java.util.Scanner;

public class J04006 {
    static class Thisinh{
        private String hoten;
        private String msv;
        private String ns;
        private float gpa;

        public Thisinh() {
        }

        public Thisinh(String hoten, String msv, String ns, float gpa) {
            this.hoten = hoten;
            this.msv = msv;
            this.ns = ns;
            this.gpa = gpa;
        }
        public void chns(){
            String[] tmp = ns.split("/");
            if(tmp[0].length() == 1){
                tmp[0] = "0" + tmp[0];
            }
            if(tmp[1].length() == 1){
                tmp[1] = "0" + tmp[1];
            }
            ns = tmp[0] + "/" + tmp[1] + "/" + tmp[2];
        }

        @Override
        public String toString() {
            chns();
            return String.format("B20DCCN001 %s %s %s %.2f", hoten, msv, ns, gpa);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String hoten = sc.nextLine();
        String msv = sc.nextLine();
        String ns = sc.nextLine();
        float a = sc.nextFloat();
        Thisinh ts = new Thisinh(hoten,msv, ns, a);
        System.out.println(ts.toString());


    }
}
