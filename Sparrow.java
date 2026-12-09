package shri.com.java_1_9;

public class Sparrow extends Birds{
	
	public Sparrow() {
		
	}
	
public Sparrow(String sound) {
	System.out.println("parametrized Constructor: "+sound);
		
	}
	
	@Override
public void mySound1(String sound) {
		sound1.printSound(sound);
	}
	@Override
public void mySound2(String sound) {
	sound2.printSound(sound);
}

}
