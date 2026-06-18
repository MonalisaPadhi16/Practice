package practicejava;
//methodOverloading
public class Travel {
	
	
	public static void bookTicket(int price) {
		System.out.println("The Flight ticket is booked");
	}
	
	public static void gotItenary(int TotalCost) {
		System.out.println("The itenary for the Booking");
	}
	public static void bookCab(String car ) {
		System.out.println("Booked the Cab Hatchpack");
	}
	
	public static void reachedAirport(String BengaluruAirport) {
		System.out.println("Reached at BengaluruAirport");
	}
	
	public static void main(String[] args) {
		
		bookTicket(7000);
		gotItenary(8500);
		bookCab("MarutiSuziki");
		reachedAirport("ReachedAirport");
		
	}

}
