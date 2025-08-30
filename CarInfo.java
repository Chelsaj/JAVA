import javax.swing.*;
public class CarInfo { 
    public static void main(String[] args)
    {
        byte numberOfReports = Byte.parseByte(JOptionPane.showInputDialog(null,
                "How many car reports would you like?"));
        DisplayCarInformationUG2c[] carInformation = new DisplayCarInformationUG2c
                [numberOfReports];
        switch(numberOfReports)
        {
            case 3:
                carInformation[2]= new Toyota();
            case 2:
                carInformation[1]= new Ford();
            case 1:
                carInformation[0]= new Chevrolet();
        }
        for(int loopCount = 0; loopCount<carInformation.length;++loopCount)
            carInformation[loopCount].displayReport();
      }
 }
class DisplayCarInformationUG2c
{
    private String carType;
    DisplayCarInformationUG2c (String carType)
    {
         this.carType = carType;
     }   
    public void createReport(String[] nameArray, byte[] mpgArray)
    {
        short totalMPG = (short)0;
        int loopCount;
        String report = "\n" + carType + " Miles Per Gallon Report";
        for(loopCount = 0; loopCount<nameArray.length;++loopCount)
        { 
            report += "\n" + nameArray[loopCount]+ " is available and has an MPG of " 
                    +mpgArray[loopCount];
            totalMPG += mpgArray[loopCount];
        }
        report += "\nThe average MPG for a " + carType + " is " +((float)totalMPG/(loopCount));
        System.out.println(report);
    }
    public void displayReport()
    {
        ;
    }
}

class Chevrolet extends DisplayCarInformationUG2c
{
    private String[] nameArray = {"Malibu","Silverado 1500","Trax","Equinox"};
    private byte[] mpgArray = {(byte)29,(byte)19,(byte)32,(byte)31};
    
    Chevrolet()
    {
        super("Chevrolet");
    }
    public void displayReport()
    {
        createReport(nameArray, mpgArray);
    }
}
class Ford extends DisplayCarInformationUG2c
{
    private String[] nameArray = {"Expedition","Ranger","Ranger Ext","F-150"};
    private byte[] mpgArray = {(byte)17,(byte)30,(byte)20,(byte)18};
 
    Ford()
    {
        super("Ford");
    }
    public void displayReport()
    {
        createReport(nameArray, mpgArray);
    }
}
class Toyota extends DisplayCarInformationUG2c
{
    private String[] nameArray = {"Corolla","Camry","Tacoma","Avalon"};
    private byte[] mpgArray = {(byte)31,(byte)28,(byte)21,(byte)22};
 
    Toyota()
    {
        super("Toyota");
    }
    public void displayReport()
    {
        createReport(nameArray, mpgArray);
    }
}

