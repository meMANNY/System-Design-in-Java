public class lab01 {
	public static void main(String[] args) {
		System.out.println("Java installation check");
		System.out.println("------------------------");
		System.out.println("Java version: " + System.getProperty("java.version"));
		System.out.println("Java vendor: " + System.getProperty("java.vendor"));
		System.out.println("Java home: " + System.getProperty( "java.home"));
		System.out.println("Operating system: " + System.getProperty("os.name"));
		System.out.println("Architecture: " + System.getProperty("os.arch"));
		System.out.println();

		int firstNumber = 12;
		int secondNumber = 8;
		System.out.println("Runtime test: " + firstNumber + " + " + secondNumber
				+ " = " + (firstNumber + secondNumber));
		System.out.println("Result: Java is installed and the program ran successfully.");
	}
}
