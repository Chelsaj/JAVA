import javax.swing.JOptionPane;

public class GreasyEats{
    public static void main(String[] args){ //method 1
        String foodName = JOptionPane.showInputDialog("What fast food do you like to eat?"); //It asks the user for the fast food name. 
        String resturantName = JOptionPane.showInputDialog("Where do you typically purchase your " + foodName + "?"); //It asks the user for the restaurant name
        short numOfFood = Short.parseShort(JOptionPane.showInputDialog("How may times have your purchased " + foodName + " at "+ resturantName + "?")); //It asks the user how many times he or she has purchased the food at that restaurant (this amount will never be more than 1234)

        displayInfo( foodName,  numOfFood,  resturantName); //It calls the second method, passing it the food name, number of times (as a number), and restaurant name
    }

    public static void displayInfo(String foodName, short numOfFood, String resturantName){ //method 2,receives the food name, number of times, and restaurant name
        Food food1 = new Food(foodName); //an instance of Class 3,fast food name
        Food food2 = new Food(numOfFood); //instance of Class 3
        ResturantNameDisplay resturant = new ResturantNameDisplay(resturantName); //instance of Class 2
    } 
}



class ResturantNameDisplay{ 
    ResturantNameDisplay(String resturantName){ //constructor, recvies resturantName
         
        System.out.println(" at a resturant called " + resturantName + " ."); //displays string literal constants 
    }
   
}

class Food{
    Food(String foodName){ //constructor 1, recives 
        System.out.println("I have eaten " + foodName); //displayes string literal constants 
    }
    Food(short numOfFood){ //constructor 2, recvies 
        System.out.println(numOfFood + " times"); //displayes string literal constants 
    }
}