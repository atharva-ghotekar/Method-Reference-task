package shri.com.java_1_9;

public class SoundMain {
	public static void main(String[] args) {
		
		Birds b= new Sparrow("Chirpp..");
		
		b.mySound1("Chirpp..");
		b.mySound2("Chirpp..");
		
		Birds p= new  Parrot();
		p.mySound1("chatter...");
		p.mySound2("chatter");
		
		Parrot p1= new Parrot("Chatter..");
		
	}
	

}
