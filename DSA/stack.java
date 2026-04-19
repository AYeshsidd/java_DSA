// REVERSE A STACK
import java.util.*;
 public class stack{
     public static void pushBottom(int data , Stack <Integer>st){
         if(st.isEmpty()){
             st.push(data);
             return;
         }

             int top = st.pop();
             pushBottom(data, st);
             st.push(top);
         }

         public static void rev(Stack <Integer>st){
            if(st.isEmpty()){
                return;
            }
            int top = st.pop();
            rev(st); //reverse your stack
            st.push(top);
            pushBottom(top, st);


         }

     public static void main(String[] args){
         Stack <Integer> st = new Stack<>();
    
         st.push(4);
         st.push(6);
         st.push(10);
         rev(st);
    

         while(!st.isEmpty()){
       System.out.println(st.peek());
       st.pop();

             }

//     }
     }}

        
// PUSH AT BOTTOM 
// import java.util.*;

//  public class stack{
//     public static void pushBottom(int data , Stack <Integer>st){
//         if(st.isEmpty()){
//             st.push(data);
//             return;
//         }

//             int top = st.pop();
//             pushBottom(data, st);
//             st.push(top);
//         }

//     public static void main(String[] args){
//         Stack <Integer> st = new Stack<>();
    
//         st.push(4);
//         st.push(6);
//         st.push(10);
//         pushBottom(100,st);

//         while(!st.isEmpty()){
//       System.out.println(st.peek());
//       st.pop();

//             }

//     }
//     }



//  import java.util.*;

//  public class stack{
//     public static void main(String[] args) {
//         Stack <Integer> st = new Stack<>();

//         st.push(4);
//         st.push(6);
//         st.push(8);

//         while (!st.isEmpty()) {
//             System.out.println(st.peek());
//             st.pop();
            
//         }

//     }
//  }


//STACK USING ARRAYLIST


 // public class stack {
//      static class stack_Array{
//      ArrayList <Integer> stacklist = new ArrayList<Integer>();

//     public boolean Empty(){
//         return stacklist.size() == 0;
//     }

//     public void push(int data){
//         stacklist.add(data);
//     }
    

//     public int pop(){
//         int stack_Top = stacklist.get(stacklist.size() - 1);
//         stacklist.remove(stacklist.size() - 1);
//         return stack_Top;
//     }


//     public  int peek(){
//         return  stacklist.get(stacklist.size() - 1);
//     }

    
//     }
// public static void main(String[] args) {
//         stack_Array print_stack = new stack_Array();
//         print_stack.push(10);
//         print_stack.push(20);
//         print_stack.push(30);
//         print_stack.push(40);
       
       

//         while (!print_stack.Empty()) { 
//             System.out.println(print_stack.peek());
//             print_stack.pop();
            
//         }
// }}


// public class stack {
//     static class Node{
//         Node next;
//         int data;
//         public Node(int data){
//             this.data = data;
//             next = null;
//         }
//     }
    
//     static class push_stack{
//         public static Node head;   // stack ka top
//         public static boolean isEmpty(){ 
//         return head == null;
//         }
//         public static void push(int data){  // data ko LL k head pe push krna he hame
//             Node newnode = new Node(data);
//             newnode.next = head;
//             head = newnode;
       
//             // if(isEmpty()){
//             //     head = newnode;
//             //     return;
//             // }
             
//         }
//         public static int pop(){
//             if(isEmpty()){
//                 return -1;
//             }
//             int top = head.data;
//             head = head.next;
//             return top;
//         }

//         public static int peek(){
//             if(isEmpty()){
//                 return -1;
//             }
//             return head.data;  // only returns top element
//         }
        
//     }
//      public static void main(String[] args) {
//         push_stack my_Stack = new push_stack();
//         my_Stack.push(1);
//         my_Stack.push(2);
//         my_Stack.push(3);

//         while (!my_Stack.isEmpty()) {
//             System.out.println(my_Stack.peek());
//            my_Stack.pop();
            
//         }
     
//      }}


// import java.util.Scanner;
// class MyStack {
//     int maxSize = 100;          
//     int[] stack = new int[maxSize];
//     int top = -1;

//     void push(int value) {
//         if (top == maxSize - 1) {
//             System.out.println("Stack is full.");
//         } else {
//             top++;
//             stack[top] = value;
//         }
//     }

//     void displayStack() {
//         if (top == -1) {
//             System.out.println("Stack is empty.");
//         } else {
//             System.out.println("Stack elements (top to bottom):");
//             for (int i = top; i >= 0; i--) {
//                 System.out.println(stack[i]);
//             }
//         }
//     }
//     // Search a specific element in the stack
//     void searchElement(int key) {
//         boolean found = false;
//         for (int i = top; i >= 0; i--) {
//             if (stack[i] == key) {
//                 System.out.println("Element " + key + " found at position " + i);
//                 found = true;
//                 break;
//             }
//         }
//         if (!found) {
//             System.out.println("Element " + key + " not found in stack.");
//         }
//     }
// }

// public class stack {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         MyStack s = new MyStack();

//         // Push some elements for demo
//         s.push(10);
//         s.push(20);
//         s.push(30);
//         s.push(40);
//         s.displayStack(); 
// sc.close();
// System.out.print("Enter element to search: ");
// int key = sc.nextInt();
// s.searchElement(key); 
//     }}
 

