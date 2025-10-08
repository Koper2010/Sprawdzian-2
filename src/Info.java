import java.util.Scanner;

public class Info {
    public static void main(String[] args) {


        System.out.println("Info dla użytkownika");
//        na branchu o nazwie 'excercises' popraw następną linijkę dopisując nazwę miejscowości, w której mieszkasz
        System.out.println("Jestem uczniem Zespołu Szkół im. ks. Stanisława Staszica w Tarnobrzegu. Mieszkam w Baranowie Sandomierskim ");
//        na branchu o nazwie 'excercises' w następnej linii zapytaj użytkownika i dopisz, w jaki sposób dochodzisz/dojeżdżasz do szkoły
        System.out.println("Jak dojeżdżasz do szkoły?");
        Scanner scanner = new Scanner(System.in);
        String transport = scanner.nextLine();
        System.out.println("dojeżdzam za pomocą " + transport);

    }
}
