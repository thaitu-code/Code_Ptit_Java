import java.util.Scanner;

public class J05003 {

    static class sv{
        private String msv;
        private String hoten;
        private String lop;
        private String ns;
        private float gpa;

        public sv() {
        }

        public sv(String hoten, String lop, String ns, float gpa) {
            this.hoten = hoten;
            this.lop = lop;
            this.ns = ns;
            this.gpa = gpa;
        }
        public void setMsv(int i){
            String tmp = String.format("B20DCCN" + "%03d", i);
            msv = tmp;
        }
        public void chns(){
            String[] a = ns.split("/");
            ns =String.format("%02d/%02d/%s", Integer.parseInt(a[0]), Integer.parseInt(a[1]), a[2]);
        }

        @Override
        public String toString() {
            return String.format("%s %s %s %s %.2f\n", msv, hoten, lop, ns, gpa);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = 1;

        while(i <= n){
            sc.nextLine();
            String hoten = sc.nextLine();
            String ml = sc.nextLine();
            String ns = sc.nextLine();
            float gpa = sc.nextFloat();
            sv sv1 = new sv(hoten, ml, ns, gpa);
            sv1.setMsv(i);
            sv1.chns();
            System.out.print(sv1.toString());
            i+=1;

        }
    }

}
