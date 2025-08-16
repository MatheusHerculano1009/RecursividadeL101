package controller;

public class RecursividadeL101Controller {
	
	public int Somatorio(int n) {
		if (n < 0) { // Foi definida assim porque valores inteiros, sendo subtraídos, sempre iriam 
					 // ficar abaixo de 0 em algum momento e valores negativos já retornariam 0 
			         // imediatamente após terem sido enviados como parâmetro.
			return 0;
		}
		else {
			return n + Somatorio(n-1); //Foi definida assim para que n sempre fosse somado
			                           // com a unidade anterior, invertendo a ordem com que nós 
			                           // naturalmente somariamos sem alterar o resultado. EX:
			                           // 0 + 1 + 2 + 3 + 4 + 5 = 5 + 4 + 3 + 2 + 1 + 0
		}
    }
}
