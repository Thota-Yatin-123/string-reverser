import java.util.Scanner;

public class StringReverser {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the string:");
		String str = scan.nextLine();
		System.out.println("The string before reverse is: " + str);
		
		int index = 0;
		String reverse = "";
		
		while (index < str.length()) {
			char ch = str.charAt(index);
			reverse = ch + reverse;
			++ index;
		}
		
		System.out.println("The string after reverse is: " + reverse);
		scan.close();

	}

}
