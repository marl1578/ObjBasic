package practice;

public class Main {

	public static void main(String[] args) {
		HandsOn animal1 = new HandsOn("ぽち");
		HandsOn animal2 = new HandsOn("タマ");
		HandsOn animal3 = new HandsOn("シロ");
		System.out.println();
		animal1.greet();
		animal2.greet();
		animal3.greet();
		System.out.println("合計: " + HandsOn.cnt);
		
	}

}
