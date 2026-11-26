import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class J07002 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        ArrayList<Integer> arr = new ArrayList<>();
        while(sc.hasNextLine()){
            String[] tmp = sc.nextLine().split("\\s+");
            for(int i = 0; i < tmp.length; i++){
                try{
                    Integer t = Integer.parseInt(tmp[i]);
                    arr.add(t);
                }
                catch (Exception e){
                    continue;
                }
            }
        }
        Long sum = 0L;
        for(int i = 0; i < arr.size(); i++){
            sum += arr.get(i);
        }
        System.out.println(sum);
    }
}
