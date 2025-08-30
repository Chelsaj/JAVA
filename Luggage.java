import javax.swing.JOptionPane;
import java.time.LocalDate;
public class Luggage {

    private static final int FIRSTOPTIONCOST = 200; //initialized with the cost of the first option (200) and cannot be changed
    public static void main(String[] args){
        String spring = springCollection(); //It calls the method that asks for the name of the Spring collection and assigns the returned information to a method variable.
        String fall = fallCollection();
        String winter = winterCollection();
    
    LocalDate today = LocalDate.now();
    System.out.println("As of " + today);

    LuggageDisplay one = new LuggageDisplay (spring);
    System.out.println("The " + spring + " collection would sell for " + FIRSTOPTIONCOST);
    LuggageDisplay two = new LuggageDisplay (fall,(byte)100);
    System.out.println("The " +fall + " collection would sell for " + two.returncostOfCollection());
    LuggageDisplay three = new LuggageDisplay (winter,(short)700);
    System.out.println("The " +winter + " collection would sell for " + three.returncostOfCollection());
    three.displayOrder(); //12.	It calls the method in this third Class 2 instance that displays the names of all 3 collections.
    
    }

    private static String springCollection() { //method asks for the name of the spring collection 
        return JOptionPane.showInputDialog("What is name of Spring collection");
    }
    private static String fallCollection() { //method asks for the name of the fall collection 
        return JOptionPane.showInputDialog("What is the name of fall collection");
    }
    private static String winterCollection() { //method asks for the name of the winter collection 
        return JOptionPane.showInputDialog("What is the name of winter collection");
    }


}


class LuggageDisplay{
    private static String nameLuggage;
    private int costOfCollection;

    LuggageDisplay(String springName){
        nameLuggage = "The 3 names of the luggage collection are " + springName + ",";
    }

    LuggageDisplay(String fallName, byte costOfCollection){
        this.costOfCollection = costOfCollection;
        nameLuggage = nameLuggage + fallName + ",and ";
    }

    LuggageDisplay(String winterName, short costOfCollection ){
        this.costOfCollection = costOfCollection;
        nameLuggage = nameLuggage + winterName + ".";
    }


    public void displayOrder()
    {
        System.out.println(nameLuggage);
    }
    public int returncostOfCollection(){
        return costOfCollection;
    }

}