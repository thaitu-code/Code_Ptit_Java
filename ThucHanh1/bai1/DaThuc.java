package ThucHanh1.bai1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class DaThuc {


    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("DATA.IN");
        Scanner sc = new Scanner(file);
        sc.nextLine();
        LinkedHashMap<String, Integer> mp = new LinkedHashMap<>();
        while(sc.hasNextLine()){
            String tmp = sc.nextLine().toLowerCase();
            String[] words = tmp.split("[^a-z0-9]+");
            for(int i = 0; i < words.length; i++){
                if (words[i].isEmpty()) continue;
                if(mp.containsKey(words[i]) == false){
                    mp.put(words[i], 1);
                }
                else{
                    mp.replace(words[i], mp.get(words[i]), mp.get(words[i]) + 1);
                }
            }
        }
        for(String x : mp.keySet()){
            System.out.printf("%s: %d\n", x, mp.get(x));
        }

    }
}
