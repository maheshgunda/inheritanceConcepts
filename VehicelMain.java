package InheritanceConcepts;

public class VehicelMain  {
	
	public static void add() {
		int a=10;
		int b=20;
		
		System.out.println(a+b);
		
	}

	public static void main(String[] args) {
		
		add();
		
		// To call non static methods
		VehicleSubclass1 s1= new VehicleSubclass1();
		s1.engine();
		s1.price();
		s1.model();
		s1.color();
		s1.vehicleCompany();
		s1.vehicleModelBrand();
		s1.vehicleModelCompany();
		
		// To call static methods
		// trye method will override from subclass1 as it as same method name
		s1.tyre();
		s1.milage();
	}

}
