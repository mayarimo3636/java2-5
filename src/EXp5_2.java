
public class EXp5_2 {

	public static void main(String[] args) {

		int[] num = {8,10,24};
		
		if(3 > num.length) {
			System.out.println("整数を３つ指定してください");
			System.out.println("プログラムを終了します");
			return;
			
		}
		System.out.println(num[0] + num[1] + num[2]);
	}

}
