package restaurante;
import java.util.Scanner;
public class Input {
	private static Scanner teclado = new Scanner (System.in);
	
	public static int NEntero() {
	    while (true) {
	        String linea = teclado.nextLine().trim();
	        try {
	            return Integer.parseInt(linea);
	        } catch (NumberFormatException e) {
	            System.out.print("Error (código -1): introduce un número entero válido: ");
	        }
	    }
	}
		
	
	public static String Palabra() {
		return teclado.nextLine();
		
	}
	public static boolean Bool() {
		return teclado.nextBoolean();
	}
}
