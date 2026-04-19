 class LL {
    Node head; // cant update head
    class Node{

    String data;
    Node next; //agla wala

    Node(String data){
        this.data = data;
        this.next = null; // initaily koi next node nahi 
    }
}

// naya node bnaye gy us k next  ko head ki taraf point kar wa dein gy 
public void add_Firstelement(String data){
    Node newNode = new Node(data);   //making new node
    if (head == null){
        head = newNode;
        return;
    }
    newNode.next = head;  //new node point to head
    head = newNode;

}
// last node ka jo next hoga us ko point kar wae gy new node ki taraf
public void add_Lastelement(String data){
    Node newNode = new Node(data);
    if (head == null){
        head = newNode;
        return;
    }
    
 // list ko traverse karne ke liye head se start
    Node currNode = head; //Taking Currnode which is equal to head 
    while(currNode.next != null){  //uses next here bcz last waly node ko bahir nikal saky
        currNode = currNode.next;
    }

    currNode.next = newNode;   // last node ka next ab new node ko point karega
    // addLast completed

}

public void delete_first(){
    head = head.next;
    if(head == null){
        System.out.println("LL is empty");
    }
}

public void delete_last(){
    //Traversing
    Node snd_Lnode = head; 
    Node lst_node = head.next;
    while (lst_node.next != null){
        lst_node = lst_node.next;
        snd_Lnode = snd_Lnode.next;
    }
    snd_Lnode.next = null;
    
    if(head.next == null){
        head = null;
        return;
    } 
    if(head == null){
        System.out.println("LL is empty");
        return;
    }
}

public void printlist(){
    if(head == null){
        System.out.println("LL is empty");
    }
    Node currNode = head; //Taking Currnode which is equal to head 
    while(currNode != null){
        System.out.print(currNode.data + " --> ");
        currNode = currNode.next;   //update currNode
    }
    System.out.println("Null");
}
public static void main(String args[]){
        System.out.println("Linked list ");
        LL list = new LL();
        
        list.add_Firstelement("node 1 "); 
        list.add_Firstelement("my"); 
        list.printlist(); 

        list.add_Lastelement("node 2");
        //list.printlist(); //Null

        list.add_Lastelement("node 3");
        list.add_Lastelement("node 4");
        list.add_Lastelement("node 5");
        list.add_Lastelement("node 6");
        list.printlist();

        list.delete_first();
        list.printlist();

        list.delete_last();
        list.printlist();

        
}}
