import java.util.Scanner;

public class Main {

    void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hello World! Olá mundo!");
        String msg = "Programando em...";
        System.out.print("Qual linguagem de programação você utiliza hoje? - ");
        String linguagem = scanner.nextLine();
        System.out.println(msg + " " + linguagem);
        /*
        System.out.println("Argumento 1: " + args[1]);
        System.out.println("Argumento 2: " + args[1]);
        */
    }

}
