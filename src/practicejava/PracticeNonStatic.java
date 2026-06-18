package practicejava;
//Non-static method
public class PracticeNonStatic {

	
	public void buyClothes(String clothes) {
		System.out.println("From Myntra");
	}
	
	public void rangeBetween(int amount) {
		System.out.println("Between 1500 to 2500");
	}
	
	public void searchDress(String Gown) {
		System.out.println("Purple gown");
	}
	
	public void boughtTheProduct(int price) {
		System.out.println(2500);
	}
	
	public void makePayment(int price) {
		System.out.println("Payment Successfull");
	}
	
	public void orderedSuccessfully(String invoice) {
		System.out.println("Your Order is confirmed successfully");
	}
	
	public static void main(String[] args) {
		
		PracticeNonStatic p1 = new PracticeNonStatic();
		 p1.buyClothes("From Myntra");
		 p1.rangeBetween(2500);
		 p1.boughtTheProduct(2500);
		 p1.makePayment(2500);
		 p1.orderedSuccessfully("Ordered Confirmed");
				
		
	}

}
