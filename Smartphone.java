import java.time.LocalDate;

import javax.swing.JOptionPane;

public class Smartphone 
{
    private static final int BASICPHONE = 500;
    private static final int PREMIUMPHONE = 800;

    public static void main(String[] args) 
    {
        String model = phoneModel();
        String storage = storageCap();
        String accessory = userAccessory();

        LocalDate today = LocalDate.now();
        System.out.println("As of  " + today);

        PhoneInfo one = new PhoneInfo(model, storage);
        one.displayInfo();
        System.out.println("Your basic phone would cost " + BASICPHONE);

        PhoneInfo two = new PhoneInfo(model, storage, accessory );
        two.displayInfo();
        System.out.println("Your premium phone would cost " + PREMIUMPHONE); 

        PhoneInfo three = new PhoneInfo(model);
        three.displayInfo();
        
        System.out.println("There were " + two.returnNumberOfPhoneInfo() + " packages displayed"); 
        

    }

    private static String phoneModel()
    {
        return JOptionPane.showInputDialog(null, "What phone model would you like?");
    }
     private static String storageCap()
    {
        return JOptionPane.showInputDialog(null, "How much storage would you prefer?");
    }private static String userAccessory ()
    {
        return JOptionPane.showInputDialog(null, "What accessory would you like included?");
    }
}

class PhoneInfo
{
    private static byte numberOfPackages = 0;
    private static String fullPackage = "";

    PhoneInfo(String model, String storage)
    {
        fullPackage = "Your Basic phone is a " + model + " with " + storage + " storage";
        numberOfPackages += 1;
    }

    PhoneInfo(String model, String storage, String accessory)
    {
       fullPackage = "Your Premium phone is a " + model + " with " + storage + " storage and includes a " + accessory;
       numberOfPackages += 1;
    }
    
    PhoneInfo(String model)
    {
        fullPackage = "The flagship " + model + " comes with maximum storage and all accessories for $1,200";
        numberOfPackages += 1;
    }
    public void displayInfo(){
        System.out.println(fullPackage);

    }
    public byte returnNumberOfPhoneInfo(){
        return numberOfPackages;
    }
}