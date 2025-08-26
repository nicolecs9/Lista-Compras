package compras;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class ListasCompras {
	private final List<Item> itens = new ArrayList<>();
	
	public Item adicionarItem(String nome, int quantidade) {
		Item novo = new Item(nome, quantidade);
		itens.add(novo);
		return novo;
	}
	
	public boolean removerItem(UUID id) {
		return itens.removeIf(i -> i.getID().equals(id));
		
	}
	
	public boolean marcarConcluido(UUID id) {
		for (Item i : itens) {
			if(i.getID().equals(id)) {
				i.marcarConcluido();
				return true;
			}
		}
		return false;
	}
	
	public boolean desmarcar(UUID id) {
		for (Item i : itens) {
			if (i.getID().equals(id)) {
				i.desmarcar();
				return true;
			}
		}
		return false;
	}
	
	public boolean alterarQuantidade(UUID id, int novaQtd) {
		for (Item i : itens) {
			if(i.getID().equals(id)) {
				i.atualizarQuantidade(novaQtd);
				return true;
			}
		}
		return false;
	}
	
	public List<Item> listarTodos(){
		return Collections.unmodifiableList(itens);
		
	}
	
	public List<Item> listarPendentes(){
		List<Item> pendentes = new ArrayList<>();
		for (Item i : itens) {
			if(!i.isConcluido()) pendentes.add(i);
		}
		return Collections.unmodifiableList(pendentes);
	}
	
}