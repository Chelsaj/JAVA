import java.util.ArrayList;
public class ToDo {
    public static void main(String[] args) {
    
    // Sherlock
    ArrayList<String> sherlocksToDos = new ArrayList<String>();
    
    sherlocksToDos.add("visit the crime scene");
    sherlocksToDos.add("play violin");
    sherlocksToDos.add("interview suspects");
    sherlocksToDos.add("listen to Dr. Watson for amusement");
    sherlocksToDos.add("solve the case");
    sherlocksToDos.add("apprehend the criminal");
    
    sherlocksToDos.remove("visit the crime scene");
    
   
    System.out.println("PRINT THE ANSWER HERE");

    System.out.println(sherlocksToDos.size());// Print the size of the ArrayList
    System.out.println(sherlocksToDos.get(2)); // Print the third item in the ArrayList
    System.out.println(sherlocksToDos.set(0, "play violin")); // Change the first item in the ArrayList to "play violin"
    System.out.println(sherlocksToDos.remove (1)); // Remove the second item in the ArrayList and print it
    System.out.println(sherlocksToDos.remove("interview suspects")); // Remove the item "interview suspects" from the ArrayList and print it
    System.out.println(sherlocksToDos.indexOf("solve the case")); // Print the index of the item "solve the case"

  }
  
}

