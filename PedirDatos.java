import java.util.Scanner;

public class PedirDatos {

    Scanner sc = new Scanner(System.in);

    public String pedirString(String mensaje) {
        System.out.print(mensaje + ": ");
        return sc.nextLine();
    }

    public int pedirInt(String mensaje) {
        System.out.print(mensaje + ": ");
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }
}
