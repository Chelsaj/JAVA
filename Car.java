import java.time.LocalDate;
import javax.swing.JOptionPane;

public class Car { //class 1

    public static void main(String[] args){ //main method
        String carOwnerName = carOwnerName(); //calling a methnod 
        byte ownerNumCars = ownerOfNumCars(carOwnerName);

        LocalDate today = LocalDate.now();
        System.out.println("As of  " + today);

        Cars one = new Cars(ownerNumCars, carOwnerName); //creating an object of class Cars
        one.displayInfo(); //It calls the Class 2 method in this object that displays the owner’s name and number of cars desired. 

        Cars two = new Cars("Typical Person");
        two.displayInfo(); //It calls the Class 2 method in this second object that displays the owner’s name and number of cars desired. 

        JOptionPane.showMessageDialog(null,"Cars program finsihed sucessfully.");
    }
    private static byte ownerOfNumCars(String carOwnerName){ //method 1
        //This method prompts the user for the number of cars they own and returns it as a byte.
        return Byte.parseByte(JOptionPane.showInputDialog(null, carOwnerName + " please enter the number of cars that you own"));
    }
    private static String carOwnerName() { //method 2   
        return JOptionPane.showInputDialog (null, "Please enter your name");
    }
    
}

//class 2
class Cars{
    private String ownerName; //attribute 1
    private byte numCarDesired; //attribute 2

    Cars(byte numCarsOwned, String ownerName){ //constructor method 1
        this.ownerName = ownerName; //owner’s name passed to it to the owner’s name attribute
        numCarDesired = (byte)(numCarsOwned * 1.3); //multiplies the number of cars passed to it times 1.3, and assigns the result
    }
    Cars(String typicalPerson){ //constructor method 1
        this.ownerName = typicalPerson; //assigns the String passed to it to owner’s name attribute 
        numCarDesired = (byte) 2; //number 2 to the number of cars desired attribute.
    }
    public void displayInfo(){ //method 
        System.out.println("The " + ownerName + " should like to own " + numCarDesired +  " cars");
    }
    
}