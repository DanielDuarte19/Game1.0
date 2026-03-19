import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Random aleatorio = new Random();
        Scanner teclado = new Scanner(System.in);

        int num;
        int opcion;

        do {
            System.out.println("__________________________");
            System.out.println("  Vienvenido jugador     |");
            System.out.println(" Oprime (1) para iniciar |");

            opcion = teclado.nextInt();


            if () {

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
            }
            num = aleatorio.nextInt((6 - 1) + 1) + 1;

            System.out.println("Caso | " + num);

            switch () {
            }

        }
    }
}