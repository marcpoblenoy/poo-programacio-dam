package P1PT8.EX2;

import java.util.Scanner;

//Crea una altra classe PermisTest amb un main on es creïn 2 objectes de tipus
//PermisConduir i es provin els seus mètodes set, imprimirPermis i restarPunts.
//Crea una classe CotxePermis amb un mètode main que fagi el
//següent:
//        - Crear un objecte de la classe Cotxe i un altre objecte de la classe PermisConduir.
//- Mostrar un menú per pantalla amb les següents opcions:
//a) Modificar info cotxe: aquesta opció modificarà l'objecte Cotxe amb les noves dades
//que demanarà a l'usuari (model i matrícula).
//b) Modificar info permis: aquesta opció modificarà l'objecte PermisConduir amb les
//noves dades que demanarà a l'usuari (nom, tipus permís i punts).
//c) Mostrar info: mostrar per pantalla tots els valors dels atributs dels objectes Cotxe i
//PermisConduir.````
public class PermisTest {
    public static void main(String[] args) {

        PermisConduir carnet1 = new PermisConduir("a", 15);
        Scanner scanner = new Scanner(System.in);
        char option = scanner.nextLine().charAt(0);

        boolean fin = false;
        while (option != 's'){


            option = scanner.nextLine().charAt(0);
        }
    }
}
