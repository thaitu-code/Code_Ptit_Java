import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;
import java.util.TreeMap;

public class J07003 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
//        Scanner sc = new Scanner(System.in);
        TreeMap<Integer, Integer> mp = new TreeMap<>();
        while(sc.hasNextLine()){
            String[] s = sc.nextLine().split("\\s+");
            for(int i = 0; i < s.length; i++){
                try{
                    int tmp = Integer.parseInt(s[i]);
                    if(mp.containsKey(tmp) == false){
                        mp.put(tmp, 1);
                    }
                    else{
                        mp.replace(tmp, mp.get(tmp), mp.get(tmp) + 1);
                    }
                }
                catch(Exception e){
                    continue;
                }
            }
        }
        for(Integer x : mp.keySet()){
            System.out.printf("%d %d\n", x, mp.get(x));
        }
    }
}

