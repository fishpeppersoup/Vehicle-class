

/**
 *  this is a class that creates vehicles objects, initializes the instance variables and performs related methods.
 * 
 */
public class Vehicle{
    private String make;
    private String model;
    private int mileage = 0;
	
/**
 * this is the main method that creates instances of the class Vehicle and runs its related methods
 * @param args Unused.
 */
	public static void main(String[] args){
		Vehicle v = new Vehicle("Fiat", "City", 0);
		v.setMileage(20);
		System.out.println("Efficiency for mileage 20 is " + v.getFuelEfficiencyCategory()); // best
		v.setMileage(7);
		System.out.println("Efficiency for mileage 7 is " +v.getFuelEfficiencyCategory());    // worst
		v.setMileage(13);
		System.out.println("Efficiency for mileage 13 is " +v.getFuelEfficiencyCategory());    // average
		Vehicle v2 = new Vehicle("Honda", "CR-V", 30);
		System.out.println("Maker is:  " +v2.getMake()); // Honda
		System.out.println("Model is:  " +v2.getModel()); // CR-V
		System.out.println("Mileage is:  " +v2.getMileage()); // 0
		
 
		Vehicle v1 = new Vehicle("Toyota", "Corolla", 10);
		Vehicle v3 = new Vehicle(v1);
		
		System.out.println("Testin copy constructor make " + v3.getMake()); // Toyota
		System.out.println("Testin copy constructor model " + v3.getModel()); // Corolla
		System.out.println("Testin copy constructor mileage " + v3.getMileage()); // 10

		v3.setModel("Camry");
		System.out.println("Testin copy constructor model " + v3.getModel()); // Camry
		System.out.println("Testin copy constructor model " + v1.getModel()); // Corolla
		
			
		
		
	}

    // this constructor initializes the instance variables at the time of creation
    public Vehicle(String make, String model, int mileage) {
        this.make = make;
        this.model = model;
        this.mileage = mileage;
          
    }


    // this is a copy constructor to make similar objects
    public Vehicle(Vehicle copyVehicle) {
        this(copyVehicle.make, copyVehicle.model, copyVehicle.mileage);

    }

    public void setMake(String make){
        this.make = make;
    }

    public void setModel(String model){
        this.model = model;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getMileage() {
        if (mileage >= 0 && mileage <= 25) {
            return mileage;
        }
        return this.mileage;
    }

    public String getFuelEfficiencyCategory() {
        String category = "Default";
        if (mileage >= 15) {
             category = "Best category";
        }
        else if (mileage >= 8 && mileage <= 15) {
             category = "Average category";
        }
        else {
             category = "Worst category";
        }
        return category;
    }
}