package JavaProgramming2;
import java.util.Scanner;

public class NumberSystemConverter {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		int num = scn.nextInt();
		String bi, oct, hex;
		bi = Integer.toBinaryString(num);
		oct = Integer.toOctalString(num);
		hex = Integer.toHexString(num);
		
		System.out.println("b "+bi);
		System.out.println("o "+oct);
		System.out.println("h "+hex);
	}
}
