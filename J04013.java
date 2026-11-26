import java.util.Scanner;

public class J04013 {
    static class thisinh{
        private String mats;
        private String hoten;
        private double d1;
        private double d2;
        private double d3;
        private double dut;
        private double tong;
        private String status;

        public thisinh(String mats, String hoten, double d1, double d2, double d3) {
            this.mats = mats;
            this.hoten = hoten;
            this.d1 = d1;
            this.d2 = d2;
            this.d3 = d3;
        }
        public void settong(){
            tong = d1 * 2 + d2 + d3;
            if(mats.charAt(2) == '1'){
                dut = 0.5;
            }
            else if(mats.charAt(2) == '2'){
                dut = 1;
            }
            else if(mats.charAt(2) == '3'){
                dut = 2.5;
            }
            else dut = 0;
            if(tong + dut < 24){
                status = "TRUOT";
            }
            else{
                status = "TRUNG TUYEN";
            }
        }

        @Override
        public String toString() {
            if(dut == (int)dut){
                if(tong == (int)tong){
                    return String.format("%s %s %.0f %.0f %s", mats, hoten, dut, tong, status);
                }
                else{
                    return String.format("%s %s %.0f %.1f %s", mats, hoten, dut, tong, status);
                }
            }
            else{
                if(tong == (int)tong){
                    return String.format("%s %s %.1f %.0f %s", mats, hoten, dut, tong, status);
                }
                else{
                    return String.format("%s %s %.1f %.1f %s", mats, hoten, dut, tong, status);
                }
            }

        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String mts = sc.nextLine();
        String hoten = sc.nextLine();
        double d1 = sc.nextDouble();
        double d2 = sc.nextDouble();
        double d3 = sc.nextDouble();
        thisinh ts = new thisinh(mts, hoten, d1, d2, d3);
        ts.settong();
        System.out.println(ts.toString());
    }
}
