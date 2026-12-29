package paquete;
import java.util.Scanner;
public class Input {
	static Scanner teclado = new Scanner(System.in);
	
	public static int leerEnteroEnRango(String msg, int min, int max ) {
		int x = 0;
		int num = teclado.nextInt();
		teclado.nextLine();
		while (x==0) {
			if (num>=min && num <= max) {
				x=1;
				return num;
			}
			else {
				System.out.println(msg);
			}
		}
		
	}
	}

	


