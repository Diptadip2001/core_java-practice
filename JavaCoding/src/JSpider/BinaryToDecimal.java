package JSpider;

public class BinaryToDecimal {
	public static String b2d(int n) {
//		int bin[]=new int[32];
		String result=" ";
//		StringBuilder result1=new StringBuilder();
		int index=0;
		while(n!=0) {
//			result1.append(n%2);
			result=n%2+result;
			n/=2;
		}
//		for(int i=index-1;i>=0;i--) {
////			System.out.print(bin[i]+" ");
////		}
		return result;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int decimal=10;
//		int result=b2d(decimal);
		String result=b2d(decimal);
		System.out.println(result);

	}

}
