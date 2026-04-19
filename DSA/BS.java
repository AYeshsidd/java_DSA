import java.util.Arrays;
class BS{
 public static void main(String args[]){
       
 int[] already_Sorted = {7, 13, 19, 24, 31, 42, 56, 67, 75, 88, 93};
System.out.println("Sorted array = "+Arrays.toString(already_Sorted));

int Finding_Value  = 67;
int start = 0;
int end = already_Sorted.length - 1;

while(start<=end){
   int mid_Point = (start + end) / 2;
    System.out.println("Midpoint = "+ mid_Point);
    

    if (already_Sorted[mid_Point]==Finding_Value){
        System.out.println("Element found at index = "+ mid_Point);
        break;
} 

else if(already_Sorted[mid_Point]<Finding_Value){
    start = mid_Point + 1;
}

else if(already_Sorted[mid_Point]>Finding_Value){
    end = mid_Point - 1;
}


}
  // int[] arr = {2, 5, 8, 12, 16, 23, 38, 45, 56, 72, 91 };
        // int k = 38;
        // //sorting array
        // Arrays.sort(arr);
        // System.out.println(Arrays.toString(arr));

        // //Finding mid point
        // int start = 0;
        // int low = arr.length - 1;

        // while (start<=low) {
        //     int mid = (start + low) / 2;
        // System.out.println("Mid = "+ mid);


        //     if (arr[mid]==k){
        //         System.out.println("Elememnt found at index " + mid);
        //         break;
        //     }
        //     else if(arr[mid]<k){
        //         start = mid + 1;
        //     }
            
        //     else if(arr[mid]>k){
        //         low = mid - 1;
        //     }
        // }
        
    
    
    
    }
}