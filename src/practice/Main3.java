package practice;

public class Main3 {

	public static void main(String[] args) {
		/*		HandsOn2[] members = new HandsOn2[3];
				members[0] = new HandsOn2("たろう", 20, "ゲーム");
				members[1] = new HandsOn2("はなこ", 25, "読書");
				members[2] = new HandsOn2("じろう", 30, "サッカー");
		*/
		HandsOn2[] members = { new HandsOn2("たろう", 20, "ゲーム"), new HandsOn2("はなこ", 25, "読書"),
				new HandsOn2("じろう", 30, "サッカー")
		};
		int totalAge = 0;
		for (int i = 0; i < members.length; i++) {
			members[i].showProfile(members[i].name, members[i].age, members[i].hobby);
			totalAge += members[i].age;
		}
		System.out.println("合計年齢: " + totalAge);
		System.out.println("平均年齢: " + (double) totalAge / members.length);
	}
}
