import javax.swing.*;
public class RodentInformation
{
    public static void main(String[] args)
    {
        String displayLine = "";
        Rodent[] rodentArray = new Rodent[5]; // Array to hold rodent objects
        rodentArray[0] = new Rodent("rats", (float) 745.21);
        rodentArray[1] = new Rodent("guineapigs", (float) 100);
        rodentArray[2] = new Rodent("pacas", (float) 200.35);
        rodentArray[3] = new Rodent("chinchillas", (float) 5200.00);
        rodentArray[4] = new Rodent("coopers", (float) 8200.00);
        for(int loopCount = 0;loopCount< rodentArray.length; ++ loopCount)
           		displayLine += rodentArray[loopCount].returnRodentInformation() + "\n";
displayLine +="\nTotal costs associated with rodents per year are $" + Rodent.returnTotalRodentDamageCost();
        
        JOptionPane.showMessageDialog(null, displayLine); 
    }
}

class RodentDescription
{
    private static String ratDescription = " are medium-sized, long-tailed rodents, that are typically found in the genus Rattus."; 
    private static String guineaPigDescription = " are a species of rodent belonging to the family Caviidae and the genus Cavia.";
    private static String pacaDescription = " are a large rodent found in tropical and sub-tropical America.";
   
public static String returnRodentDescription(byte descriptionCode)
    {
        String description;
        switch (descriptionCode)
        {
            case 23:
                 description = ratDescription;
                 break;
            case 16:
                description = guineaPigDescription;
                break;
            case 31:
                description =  pacaDescription;
                break;
            default:
                description =  " description will be entered soon.";
        }  
        return description;
        
    }
}
class Rodent extends RodentDescription
{
    private String rodentName;
    private String[] rodentNames = {"rats", "guineapigs", "pacas", "chinchillas" };
    private byte[] rodentCodes  = {23, 16, 31, 18};
    private String rodentDescription;
    private float rodentDamageCost;
    private static float totalRodentDamageCost = (float) 0;
    Rodent(String rodentName, float rodentDamageCost)
    {
        
        this.rodentDamageCost = rodentDamageCost;
        totalRodentDamageCost += rodentDamageCost;
        this.rodentName = rodentName.substring(0,1).toUpperCase() + rodentName.substring(1);

        int loopCount = 0;
        for(; loopCount < rodentNames.length && !rodentName.equals(rodentNames[loopCount]); ++ loopCount);

        if(loopCount==rodentNames.length)
           	 rodentDescription = " could not be found. Please call your program contractor.";
       else
            	rodentDescription = RodentDescription.returnRodentDescription(rodentCodes[loopCount]);
    }
    public static float returnTotalRodentDamageCost()
    {
        return totalRodentDamageCost;
    }
    public String returnRodentInformation()
    {
        return rodentName + rodentDescription + "\nDamage due to " + rodentName + " runs $" + rodentDamageCost + 
" annually.\n";
    }
}
