package ListaDuplamenteEncadeada;

public class Lista {
	    private Celula cabeca;
	    private Celula cauda;
	    private int totalElementos = 0;

	    public void adicionarNoComeco(Object elemento) {
	        Celula g = new Celula(null, this.cabeca, elemento);

	        if (this.totalElementos == 0) {
	            this.cauda = g;
	        } else {
	            this.cabeca.setAnterior(g);
	        }

	        this.cabeca = g;
	        this.totalElementos++;
	    }

	    public void adicionarNoFinal(Object elemento) {
	        if (this.totalElementos == 0) {
	            adicionarNoComeco(elemento);
	        } else {
	            Celula g = new Celula(this.cauda, null, elemento);
	            this.cauda.setProximo(g);
	            this.cauda = g;
	            this.totalElementos++;
	        }
	    }

	    public void adicionarPorPosicao(int posicao, Object elemento) {
	        if (posicao < 0 || posicao > totalElementos) {
	            throw new IllegalArgumentException("Posição inválida.");
	        }

	        if (posicao == 0) {
	            adicionarNoComeco(elemento);
	        } else if (posicao == totalElementos) {
	            adicionarNoFinal(elemento);
	        } else {
	            Celula atual = this.cabeca;
	            for (int i = 0; i < posicao; i++) {
	                atual = atual.getProximo();
	            }

	            Celula anterior = atual.getAnterior();
	            Celula g = new Celula(anterior, atual, elemento);
	            anterior.setProximo(g);
	            atual.setAnterior(g);

	            this.totalElementos++;
	        }
	    }

	    public void listarElementos() {
	        Celula atual = this.cabeca;
	        while (atual != null) {
	            System.out.print(atual.getElemento() + " >> ");
	            atual = atual.getProximo();
	        }
	        System.out.println("null");
	    }

	    public int getTotalElementos() {
	        return this.totalElementos;
	    }
}