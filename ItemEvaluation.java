import javax.swing.*;
public class ItemEvaluation 
{
    public static void main(String[] args)
    {
        String itemCode;
        int numberOfItems = 0;
        Item [] itemArray = new Item [100];

        do
        {
            itemCode = JOptionPane.showInputDialog(null,
                    "Enter an item code \nor \nJust hit the enter key to end.");
            boolean isInteger = true;
            if(itemCode.length()>0)
            {
                for(int loopCount = 0; loopCount < itemCode.length(); ++ loopCount)
                   if(!(Character.isDigit(itemCode.charAt(loopCount))))
                        isInteger = false;
                if(isInteger)
                    itemArray [numberOfItems] = new Item(Integer.parseInt(itemCode));
                 else  
                    itemArray [numberOfItems] = new Item(itemCode);
              }
              numberOfItems++;
        }while(itemCode.length()>0);
        
        System.out.println("ITEM CODES ENTERED");
        for(int loopCount = 0; loopCount < numberOfItems-1; ++loopCount)
            System.out.println(itemArray[loopCount].returnItemCode());
    }
}

class Item 
 {
     private String[] badItemCodes = {"ABCDE", "A2XDA", "AE2GE", "WABC2E"};
     private int[] integerItemCodes = {0, 100, 500, 2000, 5000};
     private char [] departmentCodes = {'D', 'Z', 'A', '4', '1'};
     private String itemCode;
     Item(String itemCode)
     {
         boolean isGoodCode = true;
        for(int loopCount = 0; loopCount < badItemCodes.length; ++loopCount)
            if(badItemCodes[loopCount].indexOf(itemCode.toUpperCase())>-1)
                isGoodCode = false;
         if(isGoodCode)
             System.out.println(itemCode + " is a good code.");
         else
             System.out.println(itemCode + " is not an appropriate code.");
         this.itemCode = itemCode;
    }
    Item(int itemCode)
    {
        for(int loopCount = integerItemCodes.length-1; loopCount>-1; loopCount--) 
        {
            if(itemCode > integerItemCodes[loopCount])
            {
                System.out.println( itemCode + " is appropriate for department " +
                        departmentCodes[loopCount]);
                loopCount = 0;
            }
        }  
         this.itemCode = itemCode +"";
    }
    public String returnItemCode()
    {
        return itemCode;
    }
}
