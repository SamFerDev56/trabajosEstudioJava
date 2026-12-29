package restaurante;

public class App {

	public static void main(String[] args) {
		int x = 69;
		while (x != 0){
			System.out.println("Pulsa enter para continuar.");
			Input.Palabra();
			System.out.println("===INVENTARIO SALA - Sala Principal ===");
			System.out.println("1. Ver el estado general.");
			System.out.println("2. Realizar inventario. (Comparar y aplicar)");
			System.out.println("3. Actualizar TODO de una vez.");
			System.out.println("4. Actualizar de forma individual.");
			System.out.println("5. Configurar mínimos de seguridad.");
			System.out.println("6. Registrar incidencias.");
			System.out.println("7. Restablecer datos.");
			System.out.println("0. Salir.");
			System.out.print("Opción: ");
			int option = Input.NEntero();
		
			switch (option) {
			case 0:
				x=0;
				System.out.println("Programa cerrado.");
				break;
			case 1:
				operaciones.verEstado();
				break;
			case 2:
				operaciones.realizarInventario();
				break;
			case 3:
				operaciones.actualizarTodo();
				break;
			case 4:
				operaciones.actualizarIndividual();
				break;
			case 5:
				operaciones.configMin();
				break;
			case 6:
				operaciones.regIncidencias();
				break;
			case 7:
				operaciones.reestablecer();
				break;
			}
		
		

	}
	}
}
