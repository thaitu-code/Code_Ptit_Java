import java.util.Scanner;

class TaiLieu {
    protected String ma;
    protected String tenNXB;
    protected int soBanPH;
    protected static int sMa = 0;

    public TaiLieu() {
        ma = "";
        tenNXB = "";
        soBanPH = 0;
    }

    protected String layChuCaiDau(String s) {
        StringBuilder sb = new StringBuilder();
        String[] words = s.trim().split("\\s+");
        for (String w : words) {
            if (!w.isEmpty()) {
                sb.append(Character.toUpperCase(w.charAt(0)));
            }
        }
        return sb.toString();
    }
}

class Sach extends TaiLieu {
    private String tenTacGia;
    private int soTrang;

    public Sach() {
        super();
        tenTacGia = "";
        soTrang = 0;
    }

    public void nhap(Scanner in) {
        sMa++;
        tenTacGia = in.nextLine().trim();
        soTrang = Integer.parseInt(in.nextLine().trim());
        tenNXB = in.nextLine().trim();
        soBanPH = Integer.parseInt(in.nextLine().trim());
        ma = layChuCaiDau(tenTacGia) + String.format("%03d", sMa);
    }

    public String toString() {
        return ma + " " + tenTacGia + " " + soTrang + " " + tenNXB + " " + soBanPH;
    }
}

class Truyen extends TaiLieu {
    private String tenTruyen;
    private String theLoai;

    public Truyen() {
        super();
        tenTruyen = "";
        theLoai = "";
    }

    public void nhap(Scanner in) {
        sMa++;
        tenTruyen = in.nextLine().trim();
        theLoai = in.nextLine().trim();
        tenNXB = in.nextLine().trim();
        soBanPH = Integer.parseInt(in.nextLine().trim());
        ma = layChuCaiDau(theLoai) + String.format("%03d", sMa);
    }

    public String toString() {
        return ma + " " + tenTruyen + " " + theLoai + " " + tenNXB + " " + soBanPH;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        TaiLieu tl = new Sach();
        ((Sach) tl).nhap(in);
        System.out.println(tl);
        tl = new Truyen();
        ((Truyen) tl).nhap(in);
        System.out.println(tl);
    }
}