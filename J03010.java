import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class J03010 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> mp = new HashMap<>();
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){

            String s = sc.nextLine();
            String[] arr1 = s.trim().split("\\s+");
            String ans = "";
            ans += arr1[arr1.length - 1].toLowerCase();
            for(int i = 0; i < arr1.length - 1; i ++){
                StringBuilder tmp = new StringBuilder(arr1[i].toLowerCase());
                ans += tmp.charAt(0);
            }
            if(mp.containsKey(ans)){
                mp.put(ans, mp.get(ans) + 1);
                ans += mp.get(ans);
                ans += "@ptit.edu.vn";
            }
            else{
                mp.put(ans, 1);
                ans += "@ptit.edu.vn";
            }
            System.out.println(ans);
        }
    }
}
