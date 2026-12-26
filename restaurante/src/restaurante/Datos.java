package restaurante;

public class Datos {
	private static int mesas = 0;
	private static int sillas= 0;
	private static int manteles= 0;
	private static String fecha = "No hay fecha.";
	private static String nota = "No hay nota.";
	
	public static String getFecha() {
		return fecha;
	}
	public static void setFecha(String fecha) {
		Datos.fecha = fecha;
	}
	public static String getNota() {
		return nota;
	}
	public static void setNota(String nota) {
		Datos.nota = nota;
	}
	public static int getMesas() {
		return mesas;
	}
	public static void setMesas(int mesas) {
		Datos.mesas = mesas;
	}
	public static int getSillas() {
		return sillas;
	}
	public static void setSillas(int sillas) {
		Datos.sillas = sillas;
	}
	public static int getManteles() {
		return manteles;
	}
	public static void setManteles(int manteles) {
		Datos.manteles = manteles;
	}
	
	
	
	

}
