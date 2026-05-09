package Solve;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Spell_Check {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {   
            int n = sc.nextInt();
            String s = sc.next();

            if (n != 5) {   
                System.out.println("No");
                continue;
            }

            Map<Character, Integer> map = new HashMap<>();
            map.put('T', 1);
            map.put('i', 1);
            map.put('m', 1);
            map.put('u', 1);
            map.put('r', 1);

            Map<Character, Integer> map1 = new HashMap<>();

            for (char c : s.toCharArray()) {
                map1.put(c, map1.getOrDefault(c, 0) + 1);
            }

            if (map.equals(map1)) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}