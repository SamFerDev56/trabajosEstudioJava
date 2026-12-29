package paquete;
import java.util.Scanner;
public class Input {
	static Scanner teclado = new Scanner(System.in);
	
	public static int leerEnteroEnRango(String msg, int min, int max ) {
		int x = 0;
		while (x==0) {
			int num = teclado.nextInt();
			teclado.nextLine();
			if (num>=min && num <= max) {
				x=1;
				return num;
			}
			else {
				System.out.println(msg);
			}
		}
		
	}
	public static double doubleMin (String msg, double min) {
		int z = 0;
		while (z==0) {
			double num = teclado.nextDouble();
			teclado.nextLine();
			if (num>=min) {
				z=1;
				return num;
			}
			else {
				System.out.println("msg");
				
			}
	}
	
	
}
}

	


