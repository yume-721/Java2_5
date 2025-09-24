import java.util.Random;
import java.util.Scanner;

public class Exp5_3 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();
		
		System.out.print("サイコロを振りますか？");
		System.out.println("振る（Y）/　降らない（N）");
		String input = scanner.nextLine();
		
		if(input.equals("Y")) {
			int randomValue = random.nextInt(6) + 1;
			System.out.println("出た目は" + randomValue);
		}else if(input.equals("N")) {
			System.out.println("サイコロを振らずに終了します。");
			
		}else {
			System.out.println("YかNを入力してください。");
		}
		scanner.close();
	}

}
