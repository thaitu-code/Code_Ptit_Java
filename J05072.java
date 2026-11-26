import java.util.Arrays;
import java.util.Scanner;

public class J05072 {
    static class dthoai{
        private int sotinh;
        private String tentinh;
        private int giacuoc;

        public dthoai(int sotinh, String tentinh, int giacuoc) {
            this.sotinh = sotinh;
            this.tentinh = tentinh;
            this.giacuoc = giacuoc;
        }
    }
    static class cuoc{
        private String sothue;
        private String tentinh;
        private int sotinh;
        private String start;
        private String end;
        private int sophut;
        private int gia;

        public cuoc(String sothue, String start, String end) {
            this.sothue = sothue;
            this.start = start;
            this.end = end;
        }
        public void setphut(){
            String[] a = start.split(":");
            String[] b = end.split(":");
            sophut = ((Integer.parseInt(b[0]) - Integer.parseInt(a[0])) * 60 + (Integer.parseInt(b[1]) - Integer.parseInt(a[1])));
        }
        public void setgia(int tmp){
            gia = sophut * tmp;
        }
        public void setTentinh(String tmp){
            tentinh = tmp;
        }
        public void setSoTinh(){
            String[] a = sothue.split("-");
            if(a.length == 1){
                sotinh = 0;
            }
            else{
                sotinh = Integer.parseInt(a[0]);
            }
        }
        public void setgianoimang(int tmp){
            sophut = (int)Math.ceil(sophut / 3.0);
            gia = sophut * tmp;
        }

        @Override
        public String toString() {
            return String.format("%s %s %d %d", sothue, tentinh, sophut, gia);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        dthoai[] DT = new dthoai[n];
        for(int i = 0; i < n; i++){
            int so = sc.nextInt();
            sc.nextLine();
            String tentinh = sc.nextLine();
            int gia = sc.nextInt();
            dthoai dt = new dthoai(so, tentinh, gia);
            DT[i] = dt;
        }
        int q = sc.nextInt();
        sc.nextLine();
        cuoc[] cg = new cuoc[q];
        for(int i = 0; i < q; i++){
            String so = sc.next();
            String start = sc.next();
            String end = sc.next();
            cuoc CG = new cuoc(so, start, end);
            CG.setphut();
            CG.setSoTinh();
            int ok = 0;
            for(int j = 0; j < n; j++){
                if(DT[j].sotinh ==CG.sotinh){
//                    System.out.println(CG.sotinh + " " + DT[j].sotinh + " " + i);
                    CG.setTentinh(DT[j].tentinh);
                    CG.setgia(DT[j].giacuoc);
                    ok = 1;
                    break;
                }
            }
            if(ok == 0){
                CG.setTentinh("Noi mang");
                CG.setgianoimang(800);
            }
            cg[i] = CG;
        }
        Arrays.sort(cg, (x, y) -> {
            if(x.gia != y.gia){
                return Integer.compare(y.gia, x.gia);
            }
            return 0;
        });
        for(int i = 0; i < q; i++){
            System.out.println(cg[i].toString());
        }
    }


}
