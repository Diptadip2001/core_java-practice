package JSpider;

public class Sumolast4 {
	public static boolean  isPrime(int n) {
		if(n<=1) {
			return false;
			
		}
		for(int i=2;i<=Math.sqrt(n);i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}
	public static void isSumPrime(int n) {
		String s=Integer.toString(n);
		int sum=0;
		if(s.length()<6) {
			System.out.println("The minimum length should be 6");
		}
		else {
		for(int i=s.length()-1;i>=s.length()-3;i--) {
			sum += Character.getNumericValue(s.charAt(i));
		}
		if(isPrime(sum)) {
			System.out.println("The sum of last 4 digit is prime");
		}
		
	}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5124562;
		isSumPrime(n);

	}

}
