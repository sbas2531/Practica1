package Arreglos;
	import java.util.Scanner;

	public class Codigo {
		public static void main (String[] args) {
			Scanner captura = new Scanner (System.in);
			int[] numeros=new int[15];
			
			System.out.println("Ingrese 15 numeros enteros: ");
			for(int i = 0; i < numeros.length; i++) {
				System.out.print("Numero " + (i+1)+ ": ");
				numeros[i] = captura.nextInt ();
			}
			int negativos = 0;
			int sumaImpares= 0;
			int contImpares = 0;
			System.out.println("\nResultado: ");
			for(int n : numeros) {
				if (n>0 && n % 2==0) {
					double raiz =Math.sqrt(n);
					System.out.printf("Raiz cuadrada de %d es %.1f%n", n, raiz);
					}
				if(n< 0 ) negativos++;
				if(n% 2 !=0) { sumaImpares +=n; contImpares++; }
			}
			System.out.println();
			System.out.println("Total de numeros  negativos: "+ negativos);
			if(contImpares>0) {
				double promedioImpares= (double) sumaImpares / contImpares ;
				System.out.printf("Promedio de numeros impares: %.2f%n", promedioImpares);
			}else {
				System.out.println("Promedio de numeros impares : No hay numeros impares");
			}
			captura.close();
		}
	}


