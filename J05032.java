import java.util.Arrays;
import java.util.Scanner;

public class J05032 {
    static class nguoi{
        private String hoten;
        private String ns;
        private int ngay, thang, nam;

        public nguoi(String hoten, String ns) {
            this.hoten = hoten;
            this.ns = ns;
        }

        public void setntn(){
            String[] a = ns.split("/");
            ngay = Integer.parseInt(a[0]);
            thang = Integer.parseInt(a[1]);
            nam = Integer.parseInt(a[2]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        nguoi[] ng = new nguoi[n];
        sc.nextLine();
        for(int i = 0; i < n; i++){
            String ten = sc.next();
            String ns = sc.next();
            nguoi NG = new nguoi(ten, ns);
            NG.setntn();
            ng[i] = NG;
        }
        Arrays.sort(ng, (x, y) -> {
            if(x.nam != y.nam){
                return Integer.compare(x.nam, y.nam);
            }
            else if(x.thang != y.thang){
                return Integer.compare(x.thang, y.thang);
            }
            else if(x.ngay != y.ngay){
                return Integer.compare(x.ngay, y.ngay);
            }
            return 0;
        });
        System.out.println(String.format("%s\n%s", ng[n - 1].hoten, ng[0].hoten));

    }
}
