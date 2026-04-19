import java.util.Arrays;
//import java.util.Scanner ;
class sel_sort{
 public static void main(String args[]){


    int[]  my_array = {8, 3, 9, 1, 5};

    for(int i = 0 ; i<my_array.length-1; i++){
        int smallest = i;

        for(int j = i+1; j<my_array.length; j++){
            if(my_array[smallest] > my_array[j]){
                smallest = j;
            }
        }
// Place the smallest element (from unsorted part) to its correct position in the sorted part.
        int swaping = my_array[smallest];
        my_array[smallest] = my_array[i];
        my_array[i] = swaping;
        System.out.println(Arrays.toString(my_array));
    }



     
//  Scanner sc = new Scanner(System.in);

//   int[] arr = new int[5];

//         System.out.println("Please enter any 5 numbers:");

//         // User se array ke elements lena
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print("Enter number " + (i + 1) + ": ");
//             arr[i] = sc.nextInt();
//         }

//         // Array print karna
//         System.out.println("You entered:");
        
//             System.out.print(Arrays.toString(arr));
// sc.close();
    
//     for(int i = 0; i<arr.length; i++){
//         int smallest = i;

//     for(int j = i+1; j<arr.length;j++){
//         if (arr[smallest] > arr[j]){
//             smallest = j;
//         }
//     }
//     int temporary = arr[smallest];
//     arr[smallest] = arr[i];
//     arr[i] = temporary;
//     }
//     System.err.println("\n sorted: "+Arrays.toString(arr));}}
 }}