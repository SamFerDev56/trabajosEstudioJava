package restaurante;

public class Config {
	private static int minMesas = 0;
	private static int minManteles=0;
	private static int minSillas=0;
	public static int getMinMesas() {
		return minMesas;
	}
	public static void setMinMesas(int minMesas) {
		Config.minMesas = minMesas;
	}
	public static int getMinManteles() {
		return minManteles;
	}
	public static void setMinManteles(int minManteles) {
		Config.minManteles = minManteles;
	}
	public static int getMinSillas() {
		return minSillas;
	}
	public static void setMinSillas(int minSillas) {
		Config.minSillas = minSillas;
	}
	
	

}
