
interface Demo{
	void test(int a);
}
class Sample implements Demo{
	public void test(int a) {
		System.out.println("Traditional way");
	}
}

public class FunctionalInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method 
		Demo ref=new Sample();
		ref.test(10);
		Demo obj=(a)->{
			System.out.println("Lambda way: "+a);
		};
		obj.test(25);

	}

}
