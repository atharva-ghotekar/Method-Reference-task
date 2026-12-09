package shri.com.java_1_9;

public class Parrot extends Birds {

	public Parrot() {

	}

	public Parrot(String sound) {
		System.out.println("parametrized contuctor....: " + sound);

	}

	@Override
	public void mySound1(String sound) {
		sound1.printSound( sound);
	}

	@Override
	public void mySound2(String sound) {
		sound2.printSound( sound);
	}
}
