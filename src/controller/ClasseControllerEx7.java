package controller;

public class ClasseControllerEx7 {

	public ClasseControllerEx7() {
		super();
	}

	public int FSomaDig(int v, int r, int soma) {
		if(v < 1){
			return soma;
			//A chamada da função encerra quando valor em "v" for menor que 1 (não há 
			//mais dígitos para verificar);
		}
		
		else {
			r = (v%10);
			soma = (soma + r);
			v = ((v/10) - (r/10));
			return FSomaDig(v , r, soma);
			//A cada chamada da função é somado e armazenado o resto da divisão, e o novo valor de "v" é definido
			//até atingir a condição de parada.
		}
		
	}
}
