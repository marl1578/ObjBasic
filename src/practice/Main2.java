package practice;

public class Main2 {

	public static void main(String[] args) {
		HandsOn2 selfIntroduction = new HandsOn2("たろう", 20, "ゲーム");
		selfIntroduction.showProfile("たろう");
		selfIntroduction.showProfile("たろう", 20);
		selfIntroduction.showProfile("たろう", 20, "ゲーム");
	}

}
