package InheritanceConcepts;

public class VehicleSubclass1 extends Vehicle {
	
	public void vehicleCompany() {
		System.out.println("VehicleSubclass1- Maruthi");
	}
	
	public void vehicleModelCompany() {
		System.out.println("VehicleSubclass1- Suzuki");
	}
	
	public void vehicleModelBrand() {
		System.out.println("VehicleSubclass1- Tata");
	}
	
	// Overide from parent class
	public static void tyre() {
		System.out.println("Vehicle trye VehicleSubclass1static method");
	}
	
	public static void milage() {
		System.out.println("Vehicle milage static method");
	}
}
