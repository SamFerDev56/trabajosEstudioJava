package restaurante;
import java.util.Scanner;
public class Input {
	private static Scanner teclado = new Scanner (System.in);
	
	public static int NEntero() {
		return teclado.nextInt();
	}
	public static String Palabra() {
		return teclado.nextLine();
		
	}
	public static boolean Bool() {
		return teclado.nextBoolean();
	}
}
