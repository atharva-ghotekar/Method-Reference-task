package shri.com.java_1_9;

public class Birds {
	
	Sound sound3=Voice::myVoice1;
	
	Voice voice=new Voice();
	Sound sound1= voice::myVoice2;
	
	Sound sound2= Voice::new;
	
	public void mySound(String sound) {
		sound3.printSound(sound);
	}
	
public void mySound1(String sound) {
		sound1.printSound(sound);
	}
public void mySound2(String sound) {
	sound2.printSound(sound);
}

}
