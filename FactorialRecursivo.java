
	/**
	 * Clase que demuestra el cálculo del factorial de un número
	 * utilizando un enfoque recursivo.
	 */
	public class FactorialRecursivo {

	    /**
	     * Método recursivo para calcular el factorial de un número entero no negativo.
	     * * @param n El número entero del cual se calculará el factorial.
	     * @return El factorial del número n (n!).
	     * @throws IllegalArgumentException Si el número es negativo.
	     */
	    public static long calcularFactorial(int n) {
	        // 1. Caso Base (Condición de Parada)
	        if (n < 0) {
	            // Manejo de error: el factorial solo está definido para números no negativos.
	            throw new IllegalArgumentException("El número debe ser no negativo.");
	        }
	        if (n == 0 || n == 1) {
	            // El factorial de 0 y 1 es 1. Esta es la condición que detiene la recursión.
	            return 1;
	        }

	        // 2. Paso Recursivo
	        // n! = n * (n-1)!
	        // El método se llama a sí mismo con un argumento más pequeño (n-1).
	        return n * calcularFactorial(n - 1);
	    }

	    /**
	     * Método principal para probar la función factorial.
	     */
	    public static void main(String[] args) {
	        int numero = 5;
	        
	        try {
	            long resultado = calcularFactorial(numero);
	            System.out.println("El factorial de " + numero + " es: " + resultado); // Salida: 120

	            int otroNumero = 10;
	            long otroResultado = calcularFactorial(otroNumero);
	            System.out.println("El factorial de " + otroNumero + " es: " + otroResultado); // Salida: 3628800
	            
	            // Ejemplo con número grande (cuidado con el desbordamiento de 'long')
	            int numeroGrande = 20;
	            long resultadoGrande = calcularFactorial(numeroGrande);
	            System.out.println("El factorial de " + numeroGrande + " es: " + resultadoGrande); // Salida: 2432902008176640000
	            
	        } catch (IllegalArgumentException e) {
	            System.err.println("Error: " + e.getMessage());
	        }
	    }
	}

