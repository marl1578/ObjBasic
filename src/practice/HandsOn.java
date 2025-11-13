package practice;

public class HandsOn {
	String name;
	static int cnt = 0;
	
	HandsOn(String name){
		this.name = name;
		cnt++;
	}
	public void greet() {
		System.out.println(name + "です");
	}

}
