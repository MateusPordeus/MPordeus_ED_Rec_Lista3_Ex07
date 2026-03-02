package view;
import controller.ClasseControllerEx7;
import java.util.Scanner;
public class MainEx7 {

	public static void main(String[] args) {
		ClasseControllerEx7 cc7 = new ClasseControllerEx7();
		Scanner ler = new Scanner(System.in);
		
		System.out.print("Digite o valor: ");
		int val = ler.nextInt();
		
		int resto = 0;
		int soma = 0;
		System.out.println("Soma dos dígitos: "+cc7.FSomaDig(val, resto, soma));
		
		ler.close();
	}

}
