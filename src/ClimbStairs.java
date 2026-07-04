import com.thars.climbstairs.Passos;

import java.util.Scanner;

public class ClimbStairs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a quantidade de degraus de uma escada");
        int quantidadeDegraus = sc.nextInt();
        new Passos(quantidadeDegraus);
    }
}
