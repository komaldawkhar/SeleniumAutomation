package org.example;

import java.util.ArrayList;

public class ArrayListDemo
{
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<String>();
        a.add("Komal");
        a.add("Kaustubh");
        a.add("Krunal");

        System.out.println(a.get(2));

        for(int i=0; i<a.size(); i++)
        {
            System.out.println(a.get(i));
        }
        System.out.println("**********************");
        for(String val: a)
        {
            System.out.println(val);
        }
    }
}
