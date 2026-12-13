package com.joysistvi.s15.discussion;

public class JumpFunction {

    public static void main(String[] args) {
        JumpFunction function =  new JumpFunction();
        function.jump();
        function.jump();
        function.jump();
        function.jump();
        function.jump();
        function.jump();
        function.jump();
    }


    public void jump() {
        System.out.println("Normal Jump");
    }

    public void jump(int noOfJump) {
        System.out.println("Jump " + noOfJump + "x");
    }


    public void jump(double spin) {
        System.out.println("Jump with " + spin + " spin(s)");
    }


    public void jump(int noOfJump, double height) {
        System.out.println("Jump " + noOfJump + "x at " + height + "meter(s) high.");

    }

    public void jump(double height, int noOfJump) {
        System.out.println("Jump at " + height + "meter(s) high, repeated " + noOfJump + "x");
    }

    public void jump(int noOfJump, double height, long spin) {
        System.out.println("Jump " + noOfJump + "x at " + height + "meter(s) high with " + spin + "spin(s)");
    }

    public void jump(int noOfJump, double height, long spin, String direction) {
        System.out.println("Jump " + noOfJump + "x at " + height + "meter(s) high with " + spin +
                "spin(s) facing " + direction);

    }

    /*

                  Method Overloading            Method Overriding
                  Compile-time Polymorphism     Runtime Polymorphism
    Who Chooses:  The Compiler                  The JVM
    When:         Before the Program Runs       While the Program Runs
    Chosen Based: The Argument Passed           The Actual Object Type
    Parameters:   Must be Different             Must be the Same
    Where:        Same Class                    Parent and Child Class

    */


}
