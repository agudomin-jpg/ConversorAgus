package Principal;

import Calculos.Conversor;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Conversor conversor = new Conversor();

        while (true) {

            System.out.println("Moneda origen (ej: ARS):");
            String origen = entrada.nextLine().toUpperCase();
            if (origen.isEmpty())
                continue;

            System.out.println("Moneda destino (ej: USD):");
            String destino = entrada.nextLine().toUpperCase();
            if (destino.isEmpty())
                continue;

            System.out.println("Monto a convertir:");
            double monto = 0;
            try {
                monto = Double.parseDouble(entrada.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Monto inválido.");
                continue;
            }

            double tasa = conversor.obtenerTasa(origen, destino);
            if (tasa == 0) {
                System.out.println("Moneda inválida o no encontrada.\n");
                continue;
            }

            double resultado = monto * tasa;
            System.out.println(monto + " " + origen + " = " + resultado + " " + destino);

            System.out.println("¿Deseas convertir otra moneda? (s/n)");
            String seguir = entrada.nextLine().toLowerCase();

            if (!seguir.equals("s")) {
                System.out.println("¡¡Gracias por usar el conversor de Agustín Domínguez!!");
                break;
            }
        }
        entrada.close();
    }
}
