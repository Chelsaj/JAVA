import javax.swing.*;

public class Fema {
    public static void main(String[] args){
       String address = JOptionPane.showInputDialog(null,"Enter address of first property");
       Home one = new Home (address); //It creates an object of the Home class, passing the address to it.
       address = JOptionPane.showInputDialog(null, "Enter address of second property");
       Home two = new Home(address); //It creates a second object of the Home class, passing the second address to it.

       JOptionPane.showMessageDialog(null, "The average damage to homes is: \n$ " + Home.returnAverageDamages());

 
    


    }
}

class Home{ 
    private static int totalDamage = 0; //These variables are static, meaning they belong to the class itself
    private static short numberOfHomes =(short) 0; //Starting at 0 ensures correct calculations when adding new damages.

    Home(String currentAddress){ //It receives the current address passed to it.
        int currentDamages = Integer.parseInt(JOptionPane.showInputDialog(null,"Enter the estimated damages for " + currentAddress + " as a whole number (just dollars, no cents)"));
        
        displayDamageInfo(currentAddress, currentDamages); //It calls the method that displays the current address and the damages.
        totalDamage = totalDamage + currentDamages; //It adds the damage to that address to the total estimated damages attribute
        numberOfHomes = (short)(numberOfHomes + 1); //It adds one to the number of homes.
        
    }

    public void displayDamageInfo(String currentAddress, int currentDamages) { //method,
        System.out.println("Estimated damages to " + currentAddress + " is $" + currentDamages); 
    }
    
    public static int returnAverageDamages(){ // method to return the average damages
        return totalDamage/numberOfHomes; //determines the average damage per address, based on the attribute values. (2) It returns that average.
    }
}