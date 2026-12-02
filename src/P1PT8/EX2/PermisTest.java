package P1PT8.EX2;

import P1PT8.EX1.Cotxe;

import javax.smartcardio.CardNotPresentException;
import javax.swing.text.html.parser.Parser;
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
    static Scanner  scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Cotxe iaris = new Cotxe("toyota", "234MSG");
        PermisConduir carnet1 = new PermisConduir("permisABVC", "a", 15);
//        Scanner scanner = new Scanner(System.in);
        char option = getOption(scanner);

        boolean fin = false;
        while (option != 's') {
            switch (option) {
                case 'a' -> cambiarConduccio(iaris, scanner);
                case 'b' -> permisConduir(carnet1, scanner);
                case 'c' ->
            }
            System.out.println(carnet1.getPunts() + "|" + carnet1.getTipusPermis());
            option = getOption(scanner);
        }
    }

    private static char getOption(Scanner scanner) {
        return scanner.nextLine().charAt(0);
    }

    public static void cambiarConduccio(Cotxe cotxe, Scanner input) {
        System.out.println("modelo: ");
        cotxe.setModel(input.nextLine());
        System.out.println("matricula: ");
        cotxe.setMatricula(input.nextLine());
    }

    //b) Modificar info permis: aquesta opció modificarà l'objecte PermisConduir amb les
//noves dades que demanarà a l'usuari (nom, tipus permís i punts).

    public static void permisConduir(PermisConduir permis, Scanner input) {
        System.out.println("nom del permis: ");
        permis.setNom(input.nextLine());
        System.out.println("tipus de permis: ");
        permis.setTipusPermis(input.nextLine());
        System.out.println("punts: ");
        permis.setPunts(input.nextInt());
        input.nextLine();
    }

    /*
    //c) Mostrar info: mostrar per pantalla tots els valors dels atributs dels objectes Cotxe i
//PermisConduir
     */
    public static String info(Cotxe cotxe, PermisConduir carnet) {

    }

}
