interface Delta{
	default void play() {
		System.out.println("Executing play()");
	}
}
class Sample2 implements Delta{
	
}
public class MarkerInterface2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Delta ref=new Sample2();
		ref.play();

	}

}
