import java.util.Scanner;

public class J05004 {
    static class SV2{
        private String ten,ma,lop,ns;
        private Float gpa;
        static int  cnt = 1;
        public SV2(String ten,String lop,String ns,Float gpa){
            this.ten = ten;
            this.lop = lop;
            this.ns = ns;
            this.gpa = gpa;
            this.ma = "B20DCCN"+ String.format("%03d",cnt++);
            StringBuilder sb1 = new StringBuilder(this.ns);
            if(sb1.charAt(2) != '/'){
                sb1.insert(0,'0');
            }
            if( sb1.charAt(5) != '/'){
                sb1.insert(3,'0');
            }
            this.ns = sb1.toString();
            String[] words = this.ten.trim().split("\\s+");
            StringBuilder sb2 = new StringBuilder();
            for (String x : words){
//                if(!)
                String tmp = Character.toUpperCase(x.charAt(0)) + x.substring(1).toLowerCase();
                sb2.append(tmp).append(" ");
            }
            this.ten = sb2.toString().trim();
        }
        public void display(){
            System.out.println(this.ma + " " + this.ten + " " + this.lop + " " + this.ns + ' ' + String.format("%.2f",this.gpa));
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        for(int i = 0; i < t ; i++){
            SV2 x = new SV2(sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextFloat());
            sc.nextLine();
            x.display();
        }
    }
}
