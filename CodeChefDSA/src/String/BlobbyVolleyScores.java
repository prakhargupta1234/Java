package String;

import java.util.Scanner;

public class BlobbyVolleyScores {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();
            
            int a=0;
            int b=0;
            char server = s.charAt(0);
            if (server=='A') {
            
                a++;
            }
            
            for (int i=1;i<s.length() ;i++ ){
                if (s.charAt(i)== server){
                    if (s.charAt(i)=='A'){
                        a++;
                    } else{
                        b++;
                    }
                } else{
                    server= s.charAt(i);
                }
            } 
            
            System.out.println(a+" "+b);
            // your code goes here
        }
    }

}
