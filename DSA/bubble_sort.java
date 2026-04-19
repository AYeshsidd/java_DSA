import java.util.Arrays;

class bubble_sort {
    public static void main(String args[]) {

        int[] des_arr = {4, 9, 1, 6, 2};

        System.out.println("Initial array = " + Arrays.toString(des_arr));

        for (int x = 0; x < des_arr.length; x++) {
            for (int y = 0; y < des_arr.length - x - 1; y++) {

                if (des_arr[y] < des_arr[y + 1]) {

                    int des_swap = des_arr[y];
                    des_arr[y] = des_arr[y + 1];
                    des_arr[y + 1] = des_swap;
                }
            }
            System.out.println("Pass " + (x + 1) + ": " + Arrays.toString(des_arr));
        }

        System.out.println("\nSorted Array Descending: " + Arrays.toString(des_arr));


        // =========================
        // SECOND ARRAY (Ascending)
        // =========================

        int[] arr = {9, 3, 7, 1, 5};

        System.out.println("\nOriginal array: " + Arrays.toString(arr));
        System.out.println("Bubble sorting... ");

        int pass = 0;

        for (int x = 0; x < arr.length; x++) {

            for (int y = 0; y < arr.length - x - 1; y++) {
                if (arr[y] > arr[y + 1]) {
                    int go_swap = arr[y];
                    arr[y] = arr[y + 1];
                    arr[y + 1] = go_swap;
                }
            }
            System.out.println("Pass " + (x + 1) + ": " + Arrays.toString(arr));
        }

        System.out.println("Sorted Array Ascending: " + Arrays.toString(arr));
        System.out.println("pass: " + pass);


        // =========================
        // THIRD ARRAY
        // =========================

        int[] arr2 = {45, 23, 78, 1, 12};
        System.out.println("\nThird array original: " + Arrays.toString(arr2));

        for (int a = 0; a < arr2.length; a++) {
            for (int b = 0; b < arr2.length - a - 1; b++) {
                if (arr2[b] > arr2[b + 1]) {
                    int swap = arr2[b];
                    arr2[b] = arr2[b + 1];
                    arr2[b + 1] = swap;
                }
            }
            System.out.println("Pass " + (a + 1) + ": " + Arrays.toString(arr2));
        }

        System.out.println("Sorted arr2: " + Arrays.toString(arr2));


        // =========================
        // FOURTH ARRAY
        // =========================

        int[] myarray = {12, 13, 10, 7, 19};
        System.out.println("\nFourth array original: " + Arrays.toString(myarray));

        for (int i = 0; i < myarray.length; i++) {

            for (int j = 0; j < myarray.length - i - 1; j++) {
                if (myarray[j] > myarray[j + 1]) {
                    int store = myarray[j];
                    myarray[j] = myarray[j + 1];
                    myarray[j + 1] = store;
                }
            }

            System.out.println("Pass " + (i + 1) + ": " + Arrays.toString(myarray));
        }

        System.out.println("Sorted myarray: " + Arrays.toString(myarray));
    }
}