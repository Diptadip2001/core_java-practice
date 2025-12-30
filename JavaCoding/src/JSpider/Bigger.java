package JSpider;

public class Bigger {

	public static void main(String[] args) {
		int d=Integer.MIN_VALUE;
		// TODO Auto-generated method stub
		int a=10;
		int b=20;
		int c=5;
		int big=a;
		if(b>big) {
			big=b;
			
		}
		if(c>big) {
		big=c;
		}
		System.out.println(big);
//		if((a>1) && (b>1) && (c>1)) {
//			System.out.println(Math.max(Math.max(a, b),c));
//			
//		}
	}

}
