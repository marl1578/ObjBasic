package practice;

public class HandsOn3 {
	String name;
	int age;
	String hobby;

	public HandsOn3(String name, int age, String hobby) {
		this.name = name;
		this.hobby = hobby;
		this.age = age;
	}

	void showProfile(String name) {
		System.out.println("名前: " + name);
	}

	void showProfile(String name, int age) {
		System.out.println("名前: " + name + ", " + "年齢: " + age);
	}

	void showProfile(String name, int age, String hobby) {
		System.out.println("名前: " + name + ", " + "年齢: " + age + ", " + "趣味: " + hobby);
	}

}
