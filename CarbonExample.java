import javax.swing.*;
public class CarbonExample {
    public static void main(String[] args){
        String dealership, vehicleName, vehicleID;
        Truck truck;
        Car car;
        String[] vehicles = {
            "CarsRUs,Chrysler Pacifica,C1234567",
            "Timmy's Autos,Dodge RAM,T9876543",
            "Randy's Autos,Dodge RAM,S9876543",
            "Jane's Luxury Vehicles,Chrysler Concord,C1357913"

        };
    System.out.println(" CARBON FOOTPRINTS ");

    for (int vehicleCount = 0; vehicleCount < vehicles.length;++vehicleCount)
        {
            String arrayElement = vehicles[vehicleCount];
            int index = arrayElement.indexOf(",");
            dealership = arrayElement.substring(0, index);
            
            arrayElement = arrayElement.substring(index + 1);
            index = arrayElement.indexOf(",");
            vehicleName = arrayElement.substring(0, index);
            
            arrayElement = arrayElement.substring(index + 1);
            vehicleID = arrayElement.substring(0);
           
            if(vehicleID.charAt(0)== 'T')
                truck = new Truck(dealership, vehicleName, vehicleID.substring(1));
            else if(vehicleID.charAt(0)== 'C')
                    car = new Car(dealership, vehicleName, vehicleID.substring(1));
                 else 
                    	System.out.println("Vehicle type error for " + vehicleName + " at " + dealership);
        }
        System.out.println("\tTotal Carbon For " + (Car.returnNumberOfCars()+ Truck.returnNumberOfTrucks())
                	+ " Vehicles Is "+ (Car.returnTotalCarbonAmount()+Truck.returnTotalCarbonAmount()));


    }
}

class Car {
    private String dealerName;
    private String carName;
    private String carID;
    private float carbonAmount;
    private static short numberOfCars = 0;
    private static float totalCarbonAmount = 0;

    Car(String dealerName, String carName, String carID){
        this.dealerName = dealerName;
        ++numberOfCars;
        this.carName = carName;
        this.carID = carID;
        carbonAmount = Float.parseFloat(JOptionPane.showInputDialog("Enter the predicted carbon impact for this car:" + carName ));
        System.out.println(returnCarInformation());
        totalCarbonAmount += carbonAmount;
    }
    public static short returnNumberOfCars(){
        return numberOfCars;
    }
    public static float returnTotalCarbonAmount(){
        return totalCarbonAmount;
    }
    public String returnCarInformation(){
        return dealerName + " has a " + carName + " car with an ID of " + carID +
                    " that has a predicted annual carbon impact of " + carbonAmount;        
    }
}

class Truck{
    private String dealerName;
    private static short numberOfTrucks = 0;
	private String truckName;
	private String identificationNumber;
    private float carbonImpact;
    private static float totalCarbon = 0;

    Truck(String dealerName, String truckName, String identificationNumber){
        this.dealerName = dealerName;
        ++numberOfTrucks;
        this.truckName = truckName;
        this.identificationNumber = identificationNumber;
        carbonImpact = Float.parseFloat(JOptionPane.showInputDialog
            (null,"Enter the predicted carbon impact for this truck: " + truckName));

        System.out.println(returnCarbonImpactDescription());
        totalCarbon += carbonImpact;          

    }
    public static short returnNumberOfTrucks()
    {
        return numberOfTrucks;
    }
	 public static float returnTotalCarbonAmount()
    {
        return totalCarbon;
    }
    public String returnCarbonImpactDescription()
    {
        return dealerName + " has a " + truckName + " truck with an ID of " + identificationNumber +
                " that has a predicted annual carbon impact of " + carbonImpact;
    }

}