package view;
import controller.metodos;
public class principal {

	public static void main(String[] args) {
	
		metodos m = new metodos();
		
		int[] alocado = {3,3,2};
		int[] necessario = {5,9,8};
		int disponivel =2;

		


		
		
		m.processo(alocado, necessario, disponivel);
		
		}

}

