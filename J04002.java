import java.util.Scanner;



public class J04002 {
    static class rectangle{
        private double width;
        private double height;
        private String colour;

        public rectangle() {
            width = 1;
            height = 1;
        }

        public rectangle(double width, double height, String colour) {
            this.width = width;
            this.height = height;
            this.colour = colour;
        }

        public double getWidth() {
            return width;
        }

        public void setWidth(double width) {
            this.width = width;
        }

        public double getHeight() {
            return height;
        }

        public void setHeight(double height) {
            this.height = height;
        }

        public String getColour() {
            return colour;
        }

        public void setColour(String colour) {
            this.colour = colour;
        }
        public double findArea(){
            return width * height;
        }
        public double findPerimeter(){
            return (width + height) * 2;
        }
        public String chuanhoa(){
            return Character.toUpperCase(colour.charAt(0)) + colour.substring(1).toLowerCase();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextInt();
        double b = sc.nextInt();
        String c = sc.next();
        rectangle h1 = new rectangle(a, b, c);
        String ch = h1.chuanhoa();
        if(a <= 0 || b <= 0){
            System.out.println("INVALID");
        }
        else{
            System.out.printf("%.0f %.0f %s\n",  h1.findPerimeter(),h1.findArea(),ch);
        }
    }
}
