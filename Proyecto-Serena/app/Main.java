package app;
import consola.MenuConsola;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MenuConsola menu = new MenuConsola();
        menu.leerOpcion(scanner);
        menu.ejecutarOpcion(scanner.nextInt());
    }
}