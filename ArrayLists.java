import java.util.*;
//import java.util.Collections;

class ArrayLists {
    public static void main(String[] args) {
        List <Integer> list= new ArrayList <Integer>();
         // add element
         list.add(0);
         list.add(4);
         list.add(7);
         list.add(3);
        
         System.out.println(list);

         // get elements
        int element=list.get(0);
        System.out.println(element);

        // add el in between

        list.add(2,9);
        System.out.println(list);

        // set element
        list.set(3,5);
        System.out.println(list);

        // delete element
        list.remove(1);
        System.out.println(list);

        // size
        int size=list.size();
        System.out.println(size);

        // loop
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i));
        }
        System.out.println();

        // sorting
        Collections.sort(list);
        System.out.println(list);
    }
    
}
