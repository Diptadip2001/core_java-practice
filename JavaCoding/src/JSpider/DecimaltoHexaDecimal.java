package JSpider;

public class DecimaltoHexaDecimal {
	public static String D2H(int n) {
		String s=" ";
		while(n!=0) {
			int rem=n%16;
			if(rem>9&&rem<16) {
			s=(char)(rem+55)+s;
			}
			else {
				s=rem+s;
			}
			n/=16;
		}
		return s;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=31;
		System.out.println(D2H(n));

	}

}
