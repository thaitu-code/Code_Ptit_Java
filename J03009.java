import java.util.*;

public class J03009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s1 = sc.nextLine();
            String s2 = sc.nextLine();
            Set<String> se1 = new HashSet<>();
            Set<String> se2 = new HashSet<>();
            String[] words = s1.trim().split("\\s+");
            for(int i = 0; i < words.length; i++){
                se1.add(words[i]);
            }
            words = s2.trim().split("\\s+");
            for(int i = 0; i < words.length; i++){
                se2.add(words[i]);
            }
            for(String x1 : se1){
                int ok = 0;
                for(String x2 : se2){
                    if(x1.equals(x2)){
                        ok = 1;
                        break;
                    }
                }
                if(ok == 0){
                    System.out.print(x1 + " ");
                }
            }
            System.out.println();
        }
    }
}
