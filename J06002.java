import java.util.Arrays;
import java.util.Scanner;

public class J06002 {
    static class sanpham{
        private String maloai;
        private String Tensp;
        private int gia1;
        private int gia2;

        public sanpham() {
        }

        public sanpham(String maloai, String tensp, int gia1, int gia2) {
            this.maloai = maloai;
            Tensp = tensp;
            this.gia1 = gia1;
            this.gia2 = gia2;
        }
    }
    static class hoadon{
        private String mahoadon;
        private String maloai;
        private String tensp;
        private int stt;
        private int loai;
        private int sl;
        private int gia;
        private int giamgia;
        private int tonggia;

        public hoadon() {
        }

        public hoadon(String mahoadon, int sl) {
            this.mahoadon = mahoadon;
            this.sl = sl;
        }
        public void getmaloai(){
            maloai = mahoadon.substring(0, 2);
            loai = Integer.parseInt(mahoadon.substring(2));
        }
        public void getgia(int tmp, String tmp1){
            gia = tmp;
            tensp = tmp1;
        }
        public void gettonggia(){
            int tmp = gia * sl;
            if(sl >= 150){
                giamgia = tmp / 2;
                tonggia = tmp / 2;
            }
            else if(sl >= 100){
                giamgia = tmp * 30 /100;
                tonggia = tmp - giamgia;
            }
            else if(sl >= 50){
                giamgia = tmp * 15 / 100;
                tonggia = tmp - giamgia;
            }
            else{
                giamgia = 0;
                tonggia = tmp;
            }
        }
        public void setstt(int i){
            stt = i;
        }
        @Override
        public String toString() {
            return String.format("%s-%03d %s %d %d", mahoadon, stt, tensp, giamgia, tonggia);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        sanpham[] sp = new sanpham[n];
        for(int i = 0; i < n; i++){
            sc.nextLine();
            String maloai = sc.nextLine();
            String tensp = sc.nextLine();
            int gia1 = sc.nextInt();
            int gia2 = sc.nextInt();
            sanpham tmp = new sanpham(maloai, tensp, gia1, gia2);
            sp[i] = tmp;
        }
        int m = sc.nextInt();
        hoadon[] HD = new hoadon[m];
        for(int i = 0; i < m; i++){
            String mahd = sc.next();
            int sl = sc.nextInt();
            hoadon hd = new hoadon(mahd, sl);
            hd.getmaloai();
            hd.setstt(i + 1);
            for(int j = 0; j < n; j++){
//                System.out.println(hd.maloai);
                if(sp[j].maloai.compareTo(hd.maloai) == 0){
                    if(hd.loai == 1){
                        hd.getgia(sp[j].gia1, sp[j].Tensp);

                    }
                    else hd.getgia(sp[j].gia2, sp[j].Tensp);
                    break;
                }
            }
            hd.gettonggia();
            HD[i] = hd;
        }
        Arrays.sort(HD, (x, y) -> {
            if(x.tonggia != y.tonggia){
                return Integer.compare(y.tonggia, x.tonggia);
            }
            return 0;
        });
        for(int i = 0; i < m; i++){
            System.out.println(HD[i].toString());
        }
    }
}
