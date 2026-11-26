import java.util.Scanner;

public class J04015 {
    static class giavien{
        private String mgv;
        private String hoten;
        private int lcb;
        private int pc;
        private int mangach;
        private int thunhap;

        public giavien() {
        }

        public giavien(String mgv, String hoten, int lcb) {
            this.mgv = mgv;
            this.hoten = hoten;
            this.lcb = lcb;
        }
        private void setpc(){
            String tmp = mgv.substring(0, 2);
            if(tmp.equals("HT")){
                pc = 2000000;
            }
            else if(tmp.equals("HP")){
                pc = 900000;
            }
            else pc = 500000;
        }
        private void setMangach(){
            int tmp = Integer.parseInt(mgv.substring(2));
            mangach = tmp;
        }
        private void setThunhap(){
            thunhap = lcb * mangach + pc;
        }

        @Override
        public String toString() {
            return String.format("%s %s %d %d %d", mgv, hoten, mangach, pc, thunhap);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ma = sc.nextLine();
        String hoten = sc.nextLine();
        int lcb = sc.nextInt();
        giavien gv = new giavien(ma, hoten, lcb);
        gv.setMangach();
        gv.setpc();
        gv.setThunhap();
        System.out.println(gv.toString());
    }
}
