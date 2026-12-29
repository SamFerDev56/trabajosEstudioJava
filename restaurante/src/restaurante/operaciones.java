package restaurante;

public class operaciones {
	public static void verEstado() {
		System.out.println("Hay: "+Datos.getMesas()+" mesas, "+ Datos.getSillas()+" sillas y "+ Datos.getManteles()+" manteles.");
		System.out.println("Fecha: "+Datos.getFecha());
		System.out.println("Nota: "+Datos.getNota());
	}
	public static void realizarInventario(){
		int mesasActuales = Datos.getMesas();
		int sillasActuales= Datos.getSillas();
		int mantelesActuales=Datos.getManteles();
		
		System.out.print("Conteo mesas: ");
		int nMesas=(Input.NEntero());
		int difMesas=nMesas- mesasActuales;
		
		System.out.print("Conteo sillas: ");
		int nSillas=(Input.NEntero());
		int difSillas= nSillas-sillasActuales;
		
		System.out.print("Conteo manteles: ");
		int nManteles = (Input.NEntero());
		int difManteles=  nManteles- mantelesActuales;
		
		System.out.println("Diferencia respecto a almacenasdo: ");
		System.out.println("Mesas: "+difMesas+" Sillas: "+difSillas+" Manteles: "+difManteles+".");
		System.out.println("¿Aplicar estos cambios? (S/N): ");
		
		String respuesta = Input.Palabra();
		if (respuesta!= null && respuesta.equalsIgnoreCase("s")) {
			Datos.setMesas(nMesas);
			Datos.setSillas(nSillas);
			Datos.setManteles(nManteles);
			System.out.println("Introduce fecha/hora: (YYYY-MM-DD  HH:MM ");
			Datos.setFecha(Input.Palabra());
			System.out.println("Actualizado correctamente.");
		}
		else {
			System.out.println("Campo vacío, incorrecto u operación cancelada.");
		}
	}
	public static void actualizarTodo() {
		System.out.println("NUEVOS VALORES (enteros>=0");
		System.out.print("Mesas: ");
		Datos.setMesas(Input.NEntero());
		
		System.out.print("Sillas: ");
		Datos.setSillas(Input.NEntero());
		
		System.out.print("Manteles: ");
		Datos.setManteles(Input.NEntero());
		
		System.out.println("Datos actualizados.");
		
	}
	public static void actualizarIndividual() {
		System.out.println("¿Qué desea cambiar?: 1)Mesas 2)Sillas 3)Manteles");
		System.out.print("Opción: ");
		int op = Input.NEntero();
		switch (op) {
		case 3:
			System.out.print("Nuevo valor para MANTELES:");
			Datos.setManteles(Input.NEntero());
			break;
		case 1:
			System.out.print("Nuevo valor para MESAS:");
			Datos.setMesas(Input.NEntero());
			break;
		case 2:
			System.out.print("Nuevo valor para SILLAS:");
			Datos.setSillas(Input.NEntero());
			break;
		}
	}
	public static void configMin() {
		System.out.print("Mínimo Mesas: ");
		Config.setMinMesas(Input.NEntero());
		
		
		System.out.print("Mínimo Mesas: ");
		Config.setMinSillas(Input.NEntero());
		
		System.out.print("Mínimo Mesas: ");
		Config.setMinManteles(Input.NEntero());
		
		System.out.println("Mínimos actualizados.");
	}
	public static void regIncidencias () {
		System.out.println("Escriba una nota (vacío para borrar): ");
		Datos.setNota(Input.Palabra());
		System.out.println("Incidencia registrada.");
		
	}
	public static void reestablecer () {
		System.out.print("¿Seguro que desea reestablecer? (S/N):");
		String fent = Input.Palabra();
		if (fent.equalsIgnoreCase("s")&& fent != null) {
			System.out.println("Inventario reestablecido a valores por defecto.");
			Datos.setFecha("No hay fecha.");
			Datos.setNota("No hay nota.");
			Datos.setMesas(0);
			Datos.setSillas(0);
			Datos.setManteles(0);
		}
		else {
			System.out.println("Campo mal relleno o operacion cancelada.");
		}
	

}
}
