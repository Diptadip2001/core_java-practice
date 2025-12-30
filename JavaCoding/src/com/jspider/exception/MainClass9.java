package com.jspider.exception;


class Sample{
	void help() {
		System.out.println("Executing help()...");
	}
}
public class MainClass9 {
	static void createInstance() throws ClassNotFoundException,IllegalAccessException,InstantiationException{
		Sample s=(Sample)Class.forName("com.jspider.exception.Sample").newInstance();
		s.help();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
			try {
				createInstance();
			} catch (IllegalAccessException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (InstantiationException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		catch(ClassNotFoundException e) {
			System.err.println("No such class exists");
		}
		
	}

}
