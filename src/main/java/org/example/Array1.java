package org.example;

public class Array1
{

    public static void main(String[] args) {

         //1st method to declare array
         int[] arr = new int[5];
         arr[0] = 11;
         arr[1] = 12;
         arr[2] = 13;
         arr[3] = 21;
         arr[4] = 80;

         //2nd method to declare array
        int[] arr2 = {32,55,11,12,45};

        System.out.println(arr2[2]);

        String[] name = {"Komal", "Krunal", "Golekar1"};
        for(int i=0;i<name.length;i++)
        {
            System.out.print(name[i]);
        }

        for(String s:name)
        {
            System.out.println(s);
        }


    }
}

