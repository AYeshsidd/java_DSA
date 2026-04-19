import java.util.ArrayList;
import java.util.Collections;
class Arraylist{
    public static void main(String args[]){
        System.out.println("Making ArrayList: ");
        
        ArrayList <Integer> list = new ArrayList<Integer>();
        
        // add (insert element at end)
        list.add(8);
        list.add(10);
        list.add(5);
        list.add(4);
        System.err.println(list);

        // get index element

        System.err.println( list.get(3)+" is get at index 3");


        list.add(3,0);
        System.err.println("0 is inserted "+list);

        //Set replace element

        list.set(0, 100);

        System.err.println("8 is replaced "+list);

        // Remove element

        list.remove(2);
        System.out.println("5 is removed " + list);

        // size of array

        int length = list.size();
        System.out.println("size of an array is "+length);

        
        // Sorting
        Collections.sort(list);

        System.out.println("sorted list = "+ list);

        
        // delete array

        list.clear();

        
        System.err.println("modified array = "+list);
    
    }
}