import java.util.Scanner;

public class J04017 {
    static class Matrix{
        private int n;
        private int m;
        private int[][] a;

        public Matrix() {
        }

        public Matrix(int n, int m) {
            this.n = n;
            this.m = m;
        }
        public void nextMatrix(Scanner sc){
            a = new int[n + 1][m + 1];
            for(int i = 1; i <= n; i++){
                for(int j = 1; j <= m; j++){
                    a[i][j] = sc.nextInt();
                }
            }
        }
        public Matrix trans(){
            Matrix b = new Matrix(m, n);
            b.a = new int[b.n + 1][b.m + 1];
            for(int i = 1; i <= b.n; i++){
                for(int j = 1; j <= b.m; j++){
                    b.a[i][j] = this.a[j][i];
                }
            }
            return b;
        }
        public String mul(Matrix b){

            for(int i = 1; i <= this.n; i++){
                for(int j = 1; j <= b.m; j++){
                    int tmp = 0;
                    for(int k = 1; k <= this.m; k++){
                        tmp += (this.a[i][k] * b.a[k][j]);
                    }
                    System.out.print(tmp + " ");
                }
                System.out.println();
            }
            return "\n";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt(), m = sc.nextInt();
            Matrix a = new Matrix(n,m);
            a.nextMatrix(sc);
            Matrix b = a.trans();
            System.out.println(a.mul(b));
        }
    }
}
