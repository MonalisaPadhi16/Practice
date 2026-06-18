package practicejava;
//Non-static method
public class NonstaticPractice {
	
	public void bookTicket(int price) {
		System.out.println("The Flight ticket is booked");
	}
	
	public void gotItenary(int TotalCost) {
		System.out.println("The itenary for the Booking");
	}
	public void bookCab(String car ) {
		System.out.println("Booked the Cab Hatchpack");
	}
	
	public void reachedAirport(String BengaluruAirport) {
		System.out.println("Reached at BengaluruAirport");
	}

	public static void main(String[] args) {
		
           NonstaticPractice Ab = new NonstaticPractice();
        		   
        		 Ab.bookTicket(7000);
        		 Ab.gotItenary(8500);
        		 Ab.bookCab("Hyundai");
        		 Ab.reachedAirport("Reached BengaluruAirport");

}
}