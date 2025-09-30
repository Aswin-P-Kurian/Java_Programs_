import java.util.Deque; 
import java.util.LinkedList; 
import java.util.Scanner; 
public class dequeEx1 { 
public static void main(String[] args) { 
Deque<String> deque = new LinkedList<>(); 
Scanner scanner = new Scanner(System.in); 
int choice;
System.out.println("\n--- Deque Menu ---"); 
System.out.println("1. Add the element at front"); 
System.out.println("2. Add the element at  rear"); 
System.out.println("3. Remove the element from front"); 
System.out.println("4. Remove the element from rear"); 
System.out.println("5. Display deque"); 
System.out.println("6. Exit");
 while (true)  
{ 
    System.out.print("Ente your choice: "); 
    if (!scanner.hasNextInt())  
{ 
System.out.println("please insert the valid choice"); 
scanner.next();  
continue; } 
choice = scanner.nextInt();
 scanner.nextLine(); 
  switch (choice)  
{ 
    case 1: 
System.out.print("Enter element to add at front : ");
 String frontElement = scanner.nextLine(); 
 deque.addFirst(frontElement); 

System.out.println("'" + frontElement + "' added to front."); 


break; 
 
case 2: 
System.out.print("Enter element to add to rear: "); String rearElement = scanner.nextLine(); deque.addLast(rearElement); 
System.out.println("'" + rearElement + "' added to rear."); 

break; 
 

case 3: if (!deque.isEmpty()) { 
String removedFront = deque.removeFirst(); 
System.out.println("'" + removedFront + "' removed from front."); 

} else { 

System.out.println("empty cannot remove from front "); 
} 
break; 

case 4: if (!deque.isEmpty()) { 

String removedRear = deque.removeLast(); 
System.out.println("'" + removedRear + "' removed from rear.");

 } else { 
System.out.println("Deque is empty cannot delete from rear"); 
}
 break; 
 
 case 5: 
System.out.println("Deque: " + deque);

 break; 
 
case 6: 
System.out.println("Exiting from the prg"); scanner.close(); 
return; 

default: 
System.out.println("Invalid choice. enter the valid choice insertion enter between 1 to 2 and to deletion insert 3 to 4...................."); 
} 
} 
} 
} 
