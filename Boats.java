import javax.swing.JOptionPane;

public class Boats {
    private static byte runningTotal = (byte)0; // attribute 1, running total 
    
    public Boats(int motorboatsCode) { // constructor method
       byte numOfboats = Byte.parseByte(JOptionPane.showInputDialog(null, "Enter the number of motor boats you purchased last year"));
       BoatsDisplay.totalBoats("motor boats", numOfboats); //Calls the method in Class 3, passed the boat style (“motor boats”) and the value returned 
       runningTotal += numOfboats; // is used to increase the value in the attribute.
    }
    public Boats(double sailboatsCode) { // constructor method
       byte numOfboats = Byte.parseByte(JOptionPane.showInputDialog(null, "Enter the number of sail boats you purchased last year"));
       BoatsDisplay.totalBoats("sail boats", numOfboats); //that concatenates the information 
       runningTotal += numOfboats; // is used to increase the value in the attribute.
    }

    public byte returnTotalBoats() { // method to return the total number of boats
        return runningTotal;
    }
}

class BoatsMain {
    public static void main(String[] args){ // main method
        Boats motor= new Boats((byte) 1); //object of class 1, passing the integer 1
        Boats sail = new Boats((double) 1.0); //object of Class 1 passing 1.0

        JOptionPane.showMessageDialog(null, BoatsDisplay.returnBoatsInfo()); 
        
        System.out.println("You purchased a total of " + motor.returnTotalBoats() + " boats last year.");
        
       
    }
}


class BoatsDisplay {
    private static String boatsInfo = "THE BOATS YOUR PURCHASED LAST YEAR"; //attribute, display information

    public static void totalBoats(String boatType, byte numOfBoats){ // method to concatenate the information
        boatsInfo = boatsInfo +  "\nYou purchased " + numOfBoats + " " + boatType; //then concatenates the information passed along with appropriate String literal constants 

    }

    public static String returnBoatsInfo() { //second method returns the attribute’s value.
        return boatsInfo;
    }
}
