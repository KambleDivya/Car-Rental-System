import java.util.ArrayList;
import java.util.Scanner;

//car class
class Car {

    private String carID;
    private String carModel;
    private double pricePerDay;
    private boolean isAvailable;

    public Car(String carID, String carModel, double pricePerDay){
        this.carID = carID;
        this.carModel = carModel;
        this.pricePerDay = pricePerDay;
        this.isAvailable = true;
    }
    public String getCarID(){
        return carID;
    }
    public String getCarModel(){
        return carModel;
    }
    public double getPricePerDay(){
        return pricePerDay;
    }
    public boolean IsAvailable(){
        return isAvailable;
    }
    public void rentCar(){
        isAvailable = false;
    }
    public void returnCar(){
        isAvailable = true;
    }
}

// customer class
class Customer {

private String customerName;
private String customerID;

public Customer(String customerName, String customerID ){
    this.customerName = customerName;
    this.customerID = customerID;
}
public String getCustomerName(){
    return customerName;
}
public String getCustomerID(){
    return customerID;
} 
    
}

// creating rental class

class Rentals {
    
    private ArrayList<Car> cars;

    public Rentals(){
        cars = new ArrayList<>();

    }
    public void addCar(Car car){
        cars.add(car);
          }
          
        public void displayCars(){

            for(Car car: cars){
                 
               if(car.IsAvailable()){

                System.out.println(car.getCarID()+ "--"+ car.getCarModel()+ "--"+ car.getPricePerDay());

                }
            }

        }
        

        public Car findCar(String carID){

            for(Car car : cars){
                if(car.getCarID().equals(carID)){
                    return car;
                }
            }
        return null;
    }   

    public void rentCar(String carID){
        Car car = findCar(carID);

        if(car != null && car.IsAvailable()){
            car.rentCar();
            System.out.println("Car Rented Succesfully");
            
        }
        else {
            System.out.println("Car Not Available");
        }
    }

    public void returnCar(String carID){
        Car car = findCar(carID);

        if(car != null){
            System.out.println("Car Returned Successfully");
        }
    }
}

// creating main rental system class

public class CarRentalSystem{
    public static void main(String[] args) {
        
        Rentals rentalSystem = new Rentals();
rentalSystem.addCar(
    new Car("001", "NISSAN GTR R35", 30000)
);

rentalSystem.addCar(
    new Car("002", "BMW Z4 COMPETITION EDITION", 35000)
);

rentalSystem.addCar(
    new Car("003", "AUDI R8", 40000)
);

rentalSystem.addCar(
    new Car("004", "SWIFT", 35000)
);

        Scanner sc = new Scanner(System.in);

        while (true) {
            
            System.out.println("\n======= CAR RENTAL SYSTEM=======");

            System.out.println("1. View Cars");
            System.out.println("2. Rent Cars");
            System.out.println("3. Return Car");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:

            rentalSystem.displayCars();      
                    break;

                case 2:
                    System.out.println("Enter Car ID: ");
                    String rentID = sc.next();
                    
                    rentalSystem.rentCar(rentID);
                        break;

                case 3:
                    System.out.println("Enter The Car ID You Rented");
                    String returnID = sc.next();
                    
                    rentalSystem.returnCar(returnID);
                    break;

                case 4:
                    System.out.println("Thankyou");
                    System.exit(0);    
                    
            
                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }
        
    
    }
     
}
