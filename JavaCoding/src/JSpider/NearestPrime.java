package JSpider;

public class NearestPrime {
	public static boolean isPrime(int n) {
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
	public static void nearestPrime(int n) {
		int lower=n-1;
		int upper=n+1;
		while(true) {
			if(isPrime(n)) {
				System.out.println(n);
				break;
			}
			if(isPrime(lower)) {
				System.out.println(lower);
				break;
			}
			if(isPrime(upper)) {
				System.out.println(upper);
				break;
			}
			lower--;
			upper++;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=8;
		nearestPrime(n);

	}

}
