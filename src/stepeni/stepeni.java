package stepeni;
import java.util.Scanner;
public class stepeni {

	public static void main(String[] args) {
		int f;
		int c;
		Scanner tastatura = new Scanner(System.in);
		System.out.println("Vnesi C");
		c = tastatura.nextInt();
		f=9*c/5+32;
		System.out.println("c se:" + c + "f se" + f);

	}

}
