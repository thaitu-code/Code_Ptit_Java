import java.util.Arrays;
import java.util.Scanner;

public class J05005 {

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
        public void chten(){
            StringBuilder sb = new StringBuilder();
            String[] arr = hoten.split(" ");
            for(int i = 0; i < arr.length; i++){
                if(arr[i].compareTo("") != 0){
                    arr[i] = Character.toUpperCase(arr[i].charAt(0)) + arr[i].substring(1).toLowerCase();
                    sb.append(arr[i]).append(" ");
                }
            }
            hoten = String.valueOf(sb);
        }
        public int Compare(sv other){
            return Float.compare(this.gpa, other.gpa);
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
        sv[] Sv = new sv[n];
        while(i <= n){
            sc.nextLine();
            String hoten = sc.nextLine();
            String ml = sc.nextLine();
            String ns = sc.nextLine();
            float gpa = sc.nextFloat();
            sv sv1 = new sv(hoten, ml, ns, gpa);
            sv1.setMsv(i);
            sv1.chns();
            sv1.chten();
            Sv[i - 1] = sv1;
            i+=1;
        }
        Arrays.sort(Sv, (a, b) -> {
            return Float.compare(a.gpa, b.gpa);
            });
        for(sv x : Sv){
            System.out.print(x.toString());
        }

    }

}
