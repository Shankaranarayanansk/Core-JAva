package OOPS;
abstract class Come {
	Come() {
		System.out.print("COntructor");
	}
	int a = 10;
	void bemo() {
		System.out.print("I'm bemo method");
	}
}

class Memo {
	Come ob;
	Memo() { 
		this.ob = new Constructor3();
	}
	void method() {
		ob.bemo();
	}
}

public class Constructor3 extends Come {
	final int a;
	Constructor3() {
		a = 011;
		System.out.println("I'm from Class Come");
	}
	Constructor3(int b) {
		a = b;
	}
	public static void main(String[] args) {
		Memo obj = new Memo();
		obj.method();
		Constructor3 sb = new Constructor3();
		Constructor3 sb2 = new Constructor3(90);
	}
}
