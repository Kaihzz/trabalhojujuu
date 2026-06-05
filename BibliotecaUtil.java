package jujutrabalhosjava2anoatividade002;

import java.util.Scanner;

public class BibliotecaUtil {

    private static Scanner sc = new Scanner(System.in);

    public int leInteiro() {
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }

    public double leReal() {
        double valor = sc.nextDouble();
        sc.nextLine();
        return valor;
    }

    public String leString() {
        return sc.nextLine();
    }
}