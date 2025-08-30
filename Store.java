public class Store {
    
        public String productType;
        public int inventoryCount;
        public double inventoryPrice;
        //instance field. defineing attributes 

        public Store(String product, int count, double price){ //constructor method
            this.productType = product; //assignment of values to instance fields
            this.inventoryCount = count;
            this.inventoryPrice = price;
        }
}
    
class Main {
    public static void main(String[] args) { //main method 
        Store cookieShop = new Store("Cookies", 12, 3.75); //instance created 
        System.out.println(cookieShop.productType); // Print productType
    }
}
