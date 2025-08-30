import javax.swing.*;

public class HotelGuestMakeUp {
    public static void main(String[] args) 
    {
        GuestInfo amyLane = new GuestInfo("Amy Lane");  // Create a new GuestInfo object for Amy Lane 
        amyLane.returnTotalCost(); // Call the method to return total cost without discount
        GuestInfo snowKent = new GuestInfo("Snow Kent"); // Create a new GuestInfo object for Snow Kent
        snowKent.returnTotalCost("VIP");// Call the method to return total cost with discount
    }
}

class GuestInfo 
{
    private String guestName = ""; // This variable holds the name of the guest 
    private final float ROOM_COST = 150.00f; // This variable holds the cost of the room per night
    private byte lengthOfStay = (byte) 0; // This variable holds the number of nights the guest is staying
    private float discountRate = 0.0F; // This variable holds the discount rate for the guest

    public GuestInfo (String guestName) // Constructor that initializes the guest's name and length of stay
    {
        this.guestName = guestName; // Set the guest's name to the provided name
        this.lengthOfStay = Byte.parseByte(JOptionPane.showInputDialog
                                (null, "Welcome to Big Bend Hotel. \nRoom price is" + ROOM_COST + " per night.\nHow many nights is " + guestName + " staying?"));
        HotelGuestSummary.storeAllGuestInfo(guestName);
        System.out.println("List of guests: " + HotelGuestSummary.returnAllGuestInfo());
    }
    public float calculateTotalCost() 
    {
        return lengthOfStay*ROOM_COST*(1-discountRate);
    }
    
    public void returnTotalCost ()// Method to return the total cost without any discount
    {
        JOptionPane.showMessageDialog(null,"Hi " + this.guestName + "\nYour total is: $" + calculateTotalCost());
    }

    public void returnTotalCost (String disountCode) 
    {
        this.discountRate = 0.15F;
        JOptionPane.showMessageDialog(null, "Hi " + this.guestName + "\nYou're a VIP. Your discount is: " + this.discountRate + "\nYour total is: $" + calculateTotalCost());
    }  
}

class HotelGuestSummary 
{
    private static String allGuestInfo = "";
    public static void storeAllGuestInfo (String guestName)
    {
        allGuestInfo += guestName + ", ";
    }
    public static String returnAllGuestInfo ()
    {
        return allGuestInfo;
    }
}
