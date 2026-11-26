import java.util.Scanner;

public class J05006 {
    static class nv{
        private String mnv;
        private String hoten;
        private String gioitinh;
        private String ns;
        private String dc;
        private String mst;
        private String nkhd;

        public nv() {
        }

        public nv(String hoten, String gioitinh, String ns, String dc, String mst, String nkhd) {
            this.hoten = hoten;
            this.gioitinh = gioitinh;
            this.ns = ns;
            this.dc = dc;
            this.mst = mst;
            this.nkhd = nkhd;
        }
        public void setMnv(int i){
            mnv = String.format("%05d", i);
        }

        @Override
        public String toString() {
            return String.format("%s %s %s %s %s %s %s", mnv, hoten, gioitinh, ns, dc, mst, nkhd);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = 1;
        sc.nextLine();
        while(i <= n){
            String hoten = sc.nextLine();
            String gt = sc.nextLine();
            String ns = sc.nextLine();
            String dc = sc.nextLine();
            String mst = sc.nextLine();
            String nk = sc.nextLine();
            nv Nv = new nv(hoten, gt, ns, dc, mst, nk);
            Nv.setMnv(i);
            System.out.println(Nv.toString());
            i+=1;
        }
    }
}
