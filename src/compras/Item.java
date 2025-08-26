package compras;

import java.util.Objects;
import java.util.UUID;

public class Item {
	private final UUID id;
	private String nome;
	private int quantidade;
	private boolean concluido;
	
	public Item(String nome, int quantidade) {
		if (nome == null || nome.trim().isEmpty())
			throw new IllegalArgumentException("nome nao pode ser vazio");
		if (quantidade <= 0)
			throw new  IllegalArgumentException("quantidade dever ser > 0");
			
		this.id = UUID.randomUUID();
		this.nome = nome.trim();
		this.quantidade = quantidade;
		this.concluido = false;
		
	}
	
	public UUID getID() {return id;}
	public String getNome() {return nome;}
	public int getQuantidade() {return quantidade;}
	public boolean isConcluido() {return concluido;}
	
	public void atualizarQuantidade(int novaQtd) {
		if(novaQtd <= 0)
			throw new IllegalArgumentException("quantidade deve ser > 0");
		this.quantidade = novaQtd;
	}
	
	public void marcarConcluido() {this.concluido = true;}
	public void desmarcar() {this.concluido = false;}
	
	@Override
	public boolean equals(Object o) {
		if (this == o)return true;
		if (!(o instanceof Item))return false;
		Item item = (Item) o;
		return id.equals(item.id);
	}
	
	@Override
	public int hashCode() {return Objects.hash(id);}
	
	@Override
	public String toString() {
		String base = String.format("%s (x%d)", nome, quantidade);
		String texto = concluido ? "~" + base + "~" : base;
		String status = concluido ? "[X]" : "[ ]";
		return String.format("%s %s - %s", status, texto, id.toString().substring(0,8));
	}
	
	
	
	

}
