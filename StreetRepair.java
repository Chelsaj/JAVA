import javax.swing.*;;

public class StreetRepair {
    private final String StreetRepair;//symbolic constant
    private byte insideCity; 

    StreetRepair(){
        StreetRepair = JOptionPane.showInputDialog("Enter Type of Street Repair");
        insideCity = Byte.parseByte(JOptionPane.showInputDialog(null, "Enter 1 for inside the city, otherwise enter 0"));
    }
    public byte returnInsideCity() { //Include any other required method(s).
        return insideCity;
    }
    public String returnStreetRepair() {
        return StreetRepair;
    }
}

class Address{
    private String streetAddress;

    public void StreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }
    public void displayAddress(){
        System.out.println(streetAddress);
    }
}


class StreetRepairMain {
    public static void main(String[] args){
        StreetRepair StreetRepair = new StreetRepair();

        System.out.println(StreetRepair.returnStreetRepair() + " needs to be repaired \n");

        System.out.println("Addresses where repairs are required");
        Address one = new Address();
        System.out.println("987 Bleaker Blvd");

        Address two = new Address();
        System.out.println("12189 Shasta Drive");

        System.out.println("Repairs are inside the city: " + (1 == StreetRepair.returnInsideCity()));
    }

}
