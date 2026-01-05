package laba7;

import java.util.Scanner;

public class timus1068 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int sum = 0;
        if (N >= 1) {
            sum = N * (N + 1) / 2;
        } else {
            for (int i = N; i <= 1; i++) {
                sum += i;
            }
        }
        System.out.println(sum);
    }
}

