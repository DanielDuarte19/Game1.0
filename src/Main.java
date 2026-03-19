import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Random aleatorio = new Random();
        Scanner teclado = new Scanner(System.in);

        int num;
        int opcion;

        int vidas = 10;
        int puntos= 0;




        do {
            System.out.println("__________________________");
            System.out.println("  Bienvenido jugador     |");
            System.out.println("1. Jugar");
            System.out.println("2. Estado del jugador");
            System.out.println("3. Salir");

            opcion = teclado.nextInt();

            if (opcion == 1) {

                System.out.println("________________________________________");
                System.out.println("           Tabla de eventos            |");
                System.out.println("________________________________________");
                System.out.println("1 | El jugador pierde 3 vidas");
                System.out.println("2 | El jugador pierde 2 vidas");
                System.out.println("3 | El jugador pierde 1 vida");
                System.out.println("4 | No ocurre ningun cambio");
                System.out.println("5 | El jugador gana 2 vidas");
                System.out.println("6 | El jugador gana 3 vidas y 2 puntos");
                System.out.println("________________________________________");

                num = aleatorio.nextInt((6 - 1) + 1) + 1;

                System.out.println("Caso | " + num);

                switch (num) {
                    case 1:
                        vidas -= 3;
                        System.out.println("Perdiste 3 vidas |" + vidas);
                        break;
                    case 2:
                        vidas -= 2;
                        System.out.println("Perdiste 2 vidas |" + vidas);
                        break;
                    case 3:
                        vidas -= 1;
                        System.out.println("Perdiste 1 vidas |" + vidas);
                        break;
                    case 4:
                        System.out.println("No pasa nada |" + vidas);
                        break;
                    case 5:
                        vidas += 2;
                        System.out.println("Ganas 2 vidas |" + vidas);
                        break;

                    case 6:
                        vidas += 3;
                        puntos += 2;
                        System.out.println("Ganas 3 vidas |" + vidas);
                        System.out.println("Ganas 2 puntos |" + puntos);

                        break;


                }
                for (vidas = vidas; vidas < 0; vidas = vidas) {

                    System.out.println("Perdiste todas tus vidas");
                    System.out.println("Tu mueres");
                    break;
                }
                for (puntos = puntos; puntos >= 100; puntos = puntos) {

                    System.out.println("Completaste los 100 puntos");
                    System.out.println("Ganaste");
                    break;
                }

            } else if (opcion == 2) {
                System.out.println("Estado del jugador es:");
                System.out.println("Vidas :"+vidas);
                System.out.println("Puntos :"+puntos);
            }else if (opcion == 3){
                break;
            }else if (opcion >=4){
                System.out.println("Opcion invalida");
            }
        } while (true);
    }
}