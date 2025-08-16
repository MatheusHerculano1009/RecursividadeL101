//1. Criar uma aplicação em Java que tenha uma função recursiva que calcule o somatório do N primeiros
//número NATURAIS (a função deve retornar zero para números nega�vos)
//O Código deve apresentar, em formato de comentário, como foi definida a condição de parada;
//O Código deve apresentar, em formato de comentário, como foi definida a relação de chamada dos passos;

package view;

import javax.swing.JOptionPane;
import controller.RecursividadeL101Controller;	

public class RecursividadeL101View {

	public static void main(String[] args) {
		
		RecursividadeL101Controller m = new RecursividadeL101Controller();
		int n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
		JOptionPane.showMessageDialog(null, "O somatório dos " +n+" primeiros números naturais resulta em " +m.Somatorio(n));
		
		

	}

}
