package examen;
import java.util.Scanner;
public class ej2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		        Scanner sc = new Scanner(System.in);
		        int opcion;
		        double base, altura, radio, area, generatriz;

		        do {
		            System.out.println("===== MENU DE OPCIONES =====");
		            System.out.println("1. Área del triángulo");
		            System.out.println("2. Área del círculo");
		            System.out.println("3. Área del cono");
		            System.out.println("4. Área del cilindro");
		            System.out.println("5. Volumen esfera");
		            System.out.println("6. Salir");
		            System.out.print("Seleccione una opción: ");
		            opcion = sc.nextInt();

		            switch (opcion) {
		                case 1:
		                    // Área del triángulo
		                    System.out.print("Ingrese la base: ");
		                    base = sc.nextDouble();
		                    System.out.print("Ingrese la altura: ");
		                    altura = sc.nextDouble();
		                    area = (base * altura) / 2;
		                    System.out.println("Área del triángulo = " + area);
		                    break;

		                case 2:
		                    // Área del círculo
		                    System.out.print("Ingrese el radio: ");
		                    radio = sc.nextDouble();
		                    area = Math.PI * Math.pow(radio, 2);
		                    System.out.println("Área del círculo = " + area);
		                    break;
		                    
		                case 3:
		                    // Área del cono: π r (r + generatriz)
		                    System.out.print("Ingrese el radio: ");
		                    radio = sc.nextDouble();
		                    System.out.print("Ingrese la generatriz: ");
		                    generatriz = sc.nextDouble();
		                    area = Math.PI * radio * (radio + generatriz);
		                    System.out.println("Área del cono = " + area);
		                    break;
		                    
		                case 4:
		                    // Área del cilindro: 2πr (r + h)
		                    System.out.print("Ingrese el radio: ");
		                    radio = sc.nextDouble();
		                    System.out.print("Ingrese la altura: ");
		                    altura = sc.nextDouble();
		                    area = 2 * Math.PI * radio * (radio + altura);
		                    System.out.println("Área del cilindro = " + area);
		                    break;
		                    
		                case 5:
		                    System.out.print("Ingrese el radio de la esfera: ");
		                    radio = sc.nextDouble();
		                    double volumen = (4.0 / 3.0) * Math.PI * Math.pow(radio, 3);
		                    System.out.println("Volumen de la esfera = " + volumen);
		                    break;

		                 
		                case 6:
		                    System.out.println("Saliendo del programa...");
		                    break;

		                default:
		            }

		            System.out.println();

		        } while (opcion != 5);

		        sc.close();
		    }
		}

