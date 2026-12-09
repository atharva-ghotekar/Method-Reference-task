package shri.com.java_1_9;

public class Voice {
	
	public Voice() {

	}
	public Voice(String sound) {
		System.out.println("Voice: "+sound);	

	}
	
	public static void myVoice1(String myVoice) {
		System.out.println("Static: "+myVoice);	
	}
	
	
	public void myVoice2(String myVoice) {
		System.out.println("Instance: "+myVoice);
	}
	
	

	
	

}
