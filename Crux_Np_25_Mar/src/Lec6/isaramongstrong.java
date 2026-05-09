

package Lec6;

import java.util.Scanner;

public class isaramongstrong {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int rem;
        int save = n1;
      int  temp = n1;
        int sum = 0;
        int count = 0;

        // Count number of digits
        while (temp > 0) {
            rem = temp % 10;
            count++;
            temp = temp / 10;
        }

        temp = n1; // Reset temp for sum calculation

        // Sum of each digit raised to power of count
        while (temp > 0) {
            int last = temp % 10;
            sum += Math.pow(last, count);
            temp = temp / 10;
        }

        if (sum == save) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }

       
    }
}



