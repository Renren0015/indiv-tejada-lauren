package com.joysistvi.s17.discussion;

import java.util.ArrayList;
import java.util.List;

public class ArrayListStudent {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        students.add(new Student(52601, "Ren",
                "BSIT", 3));
        students.add(new Student(52601, "Ren",
                "BSIT", 3));
        students.add(new Student(52601, "Ren",
                "BSIT", 3));

        students.forEach(System.out::println);


    }

}
