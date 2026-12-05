/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller_matrices;

  import java.util.Random;
public class Taller_matrices {

  



    static int[][] matriz = new int[5][5];

    public static void main(String[] args) {

        llenarMatriz();
        mostrarMatriz();

        promedio();
        numeroMayor();
        numerosPrimos();
        numerosPares();
        sumaDiagonales();
        sumaUltimaFila();
        cuadradoMagico();
    }

    // 1. Llenar la matriz con números aleatorios
    public static void llenarMatriz() {
        Random aleatorio = new Random();

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                matriz[i][j] = aleatorio.nextInt(100) + 1;
            }
        }
    }

    // 2. Mostrar la matriz
    public static void mostrarMatriz() {
        System.out.println("MATRIZ 5x5:");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // 3. Calcular el promedio
    public static void promedio() {
        int suma = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                suma += matriz[i][j];
            }
        }

        double promedio = suma / 25.0;
        System.out.println("Promedio: " + promedio);
    }

    // 4. Número mayor y cantidad de veces que se repite
    public static void numeroMayor() {
        int mayor = matriz[0][0];
        int contador = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (matriz[i][j] > mayor) {
                    mayor = matriz[i][j];
                }
            }
        }

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (matriz[i][j] == mayor) {
                    contador++;
                }
            }
        }

        System.out.println("Número mayor: " + mayor);
        System.out.println("Se repite: " + contador + " veces");
    }

    // 5. Mostrar números primos
    public static void numerosPrimos() {
        System.out.println("Números primos:");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                int numero = matriz[i][j];
                boolean primo = true;

                if (numero < 2) {
                    primo = false;
                }

                for (int k = 2; k < numero; k++) {
                    if (numero % k == 0) {
                        primo = false;
                        break;
                    }
                }

                if (primo) {
                    System.out.print(numero + " ");
                }
            }
        }

        System.out.println();
    }

    // 6. Mostrar números pares
    public static void numerosPares() {
        System.out.println("Números pares:");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (matriz[i][j] % 2 == 0) {
                    System.out.print(matriz[i][j] + " ");
                }
            }
        }

        System.out.println();
    }

    // 7. Sumar las diagonales
    public static void sumaDiagonales() {
        int diagonalPrincipal = 0;
        int diagonalSecundaria = 0;

        for (int i = 0; i < 5; i++) {
            diagonalPrincipal += matriz[i][i];
            diagonalSecundaria += matriz[i][4 - i];
        }

        System.out.println("Suma diagonal principal: " + diagonalPrincipal);
        System.out.println("Suma diagonal secundaria: " + diagonalSecundaria);
    }

    // 8. Sumar la última fila
    public static void sumaUltimaFila() {
        int suma = 0;

        for (int j = 0; j < 5; j++) {
            suma += matriz[4][j];
        }

        System.out.println("Suma de la última fila: " + suma);
    }

    // 9. Verificar si es un cuadrado mágico
    public static void cuadradoMagico() {
        int sumaReferencia = 0;

        for (int j = 0; j < 5; j++) {
            sumaReferencia += matriz[0][j];
        }

        boolean magico = true;

        // Verificar filas
        for (int i = 0; i < 5; i++) {
            int suma = 0;

            for (int j = 0; j < 5; j++) {
                suma += matriz[i][j];
            }

            if (suma != sumaReferencia) {
                magico = false;
            }
        }

        // Verificar columnas
        for (int j = 0; j < 5; j++) {
            int suma = 0;

            for (int i = 0; i < 5; i++) {
                suma += matriz[i][j];
            }

            if (suma != sumaReferencia) {
                magico = false;
            }
        }

        // Verificar diagonales
        int diagonal1 = 0;
        int diagonal2 = 0;

        for (int i = 0; i < 5; i++) {
            diagonal1 += matriz[i][i];
            diagonal2 += matriz[i][4 - i];
        }

        if (diagonal1 != sumaReferencia ||
            diagonal2 != sumaReferencia) {
            magico = false;
        }

        if (magico) {
            System.out.println("Cuadrado Mágico");
        } else {
            System.out.println("No es un Cuadrado Mágico");
        }
    }
}
