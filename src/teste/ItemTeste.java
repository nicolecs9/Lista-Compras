package teste;

import compras.Item;

public class ItemTeste {
	public static void main(String[] args) {
		Item feijao = new Item ("Feijao", 1);
		System.out.println("Inicial" + feijao);
		
		feijao.marcarConcluido();
		System.out.println("Após marcar concluído: " + feijao);

		feijao.desmarcar();
		feijao.atualizarQuantidade(3);
		System.out.println("Após desmarcar e mudar qtd: " + feijao);

		        // Teste de validações (descomente para ver a exceção)
		        // new Item("", 1);         // nome vazio -> IllegalArgumentException
		        // feijao.atualizarQuantidade(0); // qtd inválida -> IllegalArgumentException
		    }
		

	}


