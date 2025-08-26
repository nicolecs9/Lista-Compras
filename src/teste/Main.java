package teste;

import compras.Item;
import compras.ListasCompras;

public class Main {
	    public static void main(String[] args) {
	        // Criamos a lista de compras (nossa "caixa" que guarda os itens)
	        ListasCompras lista = new ListasCompras();

	        // 1️⃣ Adicionando itens
	        Item feijao = lista.adicionarItem("Feijão", 2);
	        Item arroz = lista.adicionarItem("Arroz", 1);
	        Item leite = lista.adicionarItem("Leite", 3);

	        System.out.println("---- Lista inicial ----");
	        for (Item i : lista.listarTodos()) {
	            System.out.println(i);
	        }

	        // 2️⃣ Marcar um item como concluído
	        lista.marcarConcluido(arroz.getID());

	        System.out.println("\n---- Após marcar ARROZ como concluído ----");
	        for (Item i : lista.listarTodos()) {
	            System.out.println(i);
	        }

	        // 3️⃣ Listar apenas os itens pendentes
	        System.out.println("\n---- Itens pendentes ----");
	        for (Item i : lista.listarPendentes()) {
	            System.out.println(i);
	        }

	        // 4️⃣ Remover um item da lista
	        lista.removerItem(leite.getID());

	        System.out.println("\n---- Após remover LEITE ----");
	        for (Item i : lista.listarTodos()) {
	            System.out.println(i);
	        }
	    }
	}



