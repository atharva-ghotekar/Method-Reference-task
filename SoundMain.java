package shri.com.java_1_9;

public class SoundMain {
	public static void main(String[] args) {
		
		Birds b= new Sparrow("Chirpp..");
		
		 b.mySound1("Static Chirpp..");
		 b.mySound2("Chirip");
	        
		Birds p= new  Parrot();
		p.mySound1("Static chatter...");
		p.mySound2("chatter");
		
		Parrot p1= new Parrot("Chatter..");
		
	}
	

}
