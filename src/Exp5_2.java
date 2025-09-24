
public class Exp5_2 {
	public static void main(String[] args) {
		if(args.length < 3) {
			 System.out.println("整数を３つ指定してください");
			 System.out.println("プログラムを終了します");
			 return;
		}
		
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		int c = Integer.parseInt(args[2]);
		
		System.out.println("合計" +( a + b + c));
	}
}
