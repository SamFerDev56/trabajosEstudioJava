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
		Datos.setMesas(Input.NEntero());
		int difMesas=Datos.getMesas()- mesasActuales;
		
		System.out.print("Conteo sillas: ");
		Datos.setSillas(Input.NEntero());
		int difSillas= Datos.getSillas()-sillasActuales;
		
		System.out.print("Conteo manteles: ");
		Datos.setManteles(Input.NEntero());
		int difManteles=  Datos.getManteles()- mantelesActuales;
		
		System.out.println("Diferencia respecto a almacenasdo: ");
		System.out.println("Mesas: "+difMesas+" Sillas: "+difSillas+" Manteles: "+difManteles+".");
		System.out.println("¿Aplicar estos cambios? (S/N): ");
	}
	
	

}
