package JSpider;

public class DecimalToOctal {
	public static String D2O(int num) {
		String s=" ";
		
		while(num!=0) {
			s=num%8+s;
			num/=8;
		}
		return s;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=85;
		System.out.println(D2O(n));
				

	}

}
