package ListaDuplamenteEncadeada;

public class Principal {
	public static void main(String[] args) {
	   	Lista lista = new Lista();

	   	lista.adicionarNoComeco("Samuel");
	   	lista.adicionarNoComeco("Gisele");
	   	lista.adicionarNoFinal("Ana");
	   	lista.adicionarPorPosicao(2, "Jayne");
	   	lista.adicionarPorPosicao(3, "Ednaldo");

	   	lista.listarElementos(); 
	   	System.out.println("Total= " + lista.getTotalElementos());
	}
}