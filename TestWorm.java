import javax.swing.JOptionPane;

public class TestWorm {
    public static void main(String[] args){ //method 1
        Worms one = new Worms(); //an instance of Class 2, passing no arguments
        Worms two = new Worms("no sauce..yuck!!!"); //instance of Class 2, passing “with no sauce...yuck!!”
        System.out.println("We should cook " + one.returnNumOfWorms() + " worms " + one.returnWormPrep()); //first Class 2 instance created, it displays the first line of information illustrated in the output window
        System.out.println("We should cook " + two.returnNumOfWorms() + " worms " + two.returnWormPrep()); //the second Class 2 instance created, it displays the second line of information illustrated in the output window 
    }
}


class Worms{
    private short numOfWorms; //attributes 1,never be more than one thousand worms
    private String wormPrep;//attributes 2

    Worms(){ //constructor method, no arguments accepted 
        numOfWorms= (short)(Short.parseShort(JOptionPane.showInputDialog("How many womrs wpould you like to eat?"))/2); //asks the user how many worms he or she wants. (3) It stores half of that number 
        DisplayWroms createWroms= new DisplayWroms(); //creates an object of Class 3
        wormPrep = createWroms.howWormPrep(); //calls a method 
    }
    Worms(String yuck){ //constructor method 
        wormPrep = yuck; //It accepts “with no sauce…yuck!!” as an argument
        numOfWorms = (short)10; //assigns 10 to the number of worms attribute
    }
    public short returnNumOfWorms(){ //since attributes are encapsulatedm you need to return to display
        return numOfWorms;
    }
    public String returnWormPrep(){ //since attributes are encapsulatedm you need to return to display
        return wormPrep;
    }
}


class DisplayWroms{ //class has a method that askes the user would like the worms prepared, and then returns that information
    public String howWormPrep(){ // method 
        return JOptionPane.showInputDialog(null, "How would you like your worms prepared?");      
    }
}