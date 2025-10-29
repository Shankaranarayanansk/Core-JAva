package Collections.Cursors;

import java.util.ArrayList;

public class Cursors {
    public static void main(String[] args) {
        ArrayList <Integer>  arr= new ArrayList<>();
        arr.add(100);
        arr.add(200);
        arr.add(300);
        System.out.println(arr);
        //loop
        for(int i = 0;i<=arr.size()-1;i++)
        {
            System.out.println(arr.get(i));
        }
        //for each 
        for(Integer a : arr)
        {
            System.out.println(a);
        }
        ArrayList  arr2 = new ArrayList();
        arr2.add("str");
        arr2.add(102);
         
        for (Object elem : arr2) {//for hetro need to assign objects
            System.out.println(elem);
        }

    }
}
