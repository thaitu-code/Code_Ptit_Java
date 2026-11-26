import java.util.Scanner;

public class J04011 {
    static class Point3D {
        private int x, y, z;

        public Point3D(int x, int y, int z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }

        public static boolean check(Point3D p1, Point3D p2, Point3D p3, Point3D p4) {
            int abX = p2.x - p1.x;
            int abY = p2.y - p1.y;
            int abZ = p2.z - p1.z;

            int acX = p3.x - p1.x;
            int acY = p3.y - p1.y;
            int acZ = p3.z - p1.z;

            int adX = p4.x - p1.x;
            int adY = p4.y - p1.y;
            int adZ = p4.z - p1.z;

            int nx = abY * acZ - abZ * acY;
            int ny = abZ * acX - abX * acZ;
            int nz = abX * acY - abY * acX;

            int dotProduct = nx * adX + ny * adY + nz * adZ;

            return dotProduct == 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            Point3D p1 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            Point3D p2 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            Point3D p3 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            Point3D p4 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());

            if(Point3D.check(p1,p2,p3,p4)){
                System.out.println("YES");
            } else{
                System.out.println("NO");
            }
        }
    }
}
