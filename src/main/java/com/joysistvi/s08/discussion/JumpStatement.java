package com.joysistvi.s08.discussion;

public class JumpStatement {

    public static void main(String[] args) {

        for (int i = 1; i < 10; i++) {

            if (i == 3 || i == 6 || i == 9) {
                System.out.println();
                continue;
            }

            System.out.println(i);
        }

        for (int i = 1; i <= 10; i++) {

            if (i % 2 == 0) {
                System.out.println(i);
            }

        }


        for (int i = 0; i <= 10; i += 2) {
            System.out.println(i);
        }
    }
}

