import java.util.Scanner;

public class J04012 {
    static class nhanvien{
        private String mnv = "NV01";
        private String hoten;
        private int luongngay;
        private int songay;
        private String chucvu;
        private int luongthang;
        private int phucap;
        private double thuong;
        private double thunhap;

        public nhanvien() {
        }

        public nhanvien(String hoten, int luongngay, int songay, String chucvu) {
            this.hoten = hoten;
            this.luongngay = luongngay;
            this.songay = songay;
            this.chucvu = chucvu;
        }
        public void setluongthang(){
            luongthang = songay * luongngay;
            if(songay >= 25){
                thuong = luongthang * 0.2;
            }
            else if(songay >= 22){
                thuong = luongthang * 0.1;
            }
            else thuong = 0;
        }
        public void pc(){
            if(chucvu.equals("GD")){
                phucap = 250000;
            }
            else if(chucvu.equals("PGD")){
                phucap = 200000;
            }
            else if(chucvu.equals("TP")){
                phucap = 180000;
            }
            else phucap = 150000;
        }
        public void setThunhap(){
            thunhap = luongthang + thuong + phucap;
        }
        @Override
        public String toString() {
            return String.format("%s %s %d %.0f %d %.0f", mnv, hoten, luongthang, thuong, phucap, thunhap);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String hoten = sc.nextLine();
        int ln = sc.nextInt();
        int sn = sc.nextInt();
        sc.nextLine();
        String cv = sc.nextLine();
        nhanvien nv = new nhanvien(hoten, ln, sn, cv);
        nv.setluongthang();
        nv.pc();
        nv.setThunhap();
        System.out.println(nv.toString());
    }
}
