import java.util.*;
import java.lang.*;
import java.io.*;

class main
{
	public static void main (String[] args) throws java.lang.Exception
	{
		class LinkedListt{
		   class node{
		     int data;
		     node next;
		     node(int data) {
		        this.data=data;
		        this.next=null;

	}
	
}      node head;
       public void insertAtBegin(int data){
            node newnode=new node(data);
            newnode.next=head;
            head=newnode;
            
            }
       public void PrintList() {
        node temphead=head;
        System.out.print("[");
        while (temphead !=null) {
            System.out.print(temphead.data+" ");
            temphead=temphead.next;
        }System.out.println("]");
        }
    public static void main (String[] args) {
       LinkedListt l=new LinkedListt();
       l.insertAtBegin(data:10);
       l.insertAtBegin(data:20);
       l.insertAtBegin(data:30);
       l.insertAtBegin(data:40);
       l.PrintList();
       }
    
        
