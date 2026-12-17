package com.joysistvi.s18.discussion;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetColor {


    public static void main(String[] args) {

        Set<String> colors = new HashSet<String>();

        colors.add("Yellow");
        colors.add("Blue");
        colors.add("Red");
        colors.add("Green");
        colors.add("White");
        colors.add("Pink");
        colors.add("Black");
        //System.out.println(colors);

        /*for (String color : colors){
            System.out.println(color);
        }*/

        // Get the Iterator from the Collection
        Iterator<String> color = colors.iterator();

        // Loop while there is still N/A next item
        while (color.hasNext()) {
            // Retrieve the next item and move the pointer forward
            String currentColor = color.next();
            System.out.println(currentColor);
        }

        // colors.forEach(System.out::println);


        /*if (colors.contains("Black"))  {
            System.out.println(("Set has a color Black!"));
        }*/

        // Best Used for Removing Duplicates & Fast Existence Checks




    }


}
