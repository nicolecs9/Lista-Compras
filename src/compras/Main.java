package compras;

import java.util.Scanner;
import java.util.UUID;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in); // para ler entrada do usuário
	    ListasCompras lista = new ListasCompras();  // cria a lista de compras
	    boolean rodando = true;                   // controla o loop do menu

	    while (rodando) {
	    	System.out.println("\n=== LISTA DE COMPRAS ===");
	        System.out.println("1 - Adicionar item");
	        System.out.println("2 - Listar itens");
	        System.out.println("3 - Remover");
	        System.out.println("4 - Marcar Concluido");
	        System.out.println("0 - Sair");
	        System.out.print("Escolha uma opção: ");

	        int opcao = scanner.nextInt(); // lê a opção
	        scanner.nextLine(); // consome o ENTER que sobra

	        switch (opcao) {
	            case 1 -> {
	                 System.out.print("Nome do item: ");
	                 String nome = scanner.nextLine();

	                 System.out.print("Quantidade: ");
	                 int qtd = scanner.nextInt();

	                 lista.adicionarItem(nome, qtd); // chama método da lista
	                }
	            
	            case 2 -> {
	               	System.out.println("\n--- ITENS NA LISTA ---");
	                for (Item i : lista.listarTodos()){
	                   System.out.println(i.getID()+"-"+ i.getNome() + "(Qtd: " + i.getQuantidade() +")"
	                    				  + (i.isConcluido() ? "X" : "[ ]"));
	                }
	                break;
	                    
	                }
	            
	            case 3 -> {
	                System.out.println("\n--- REMOVER ITEM ---");
	                System.out.print("Digite o ID do item: ");
	                String idStr = scanner.nextLine();
	                try {
	                    UUID id = UUID.fromString(idStr);
	                    if (lista.removerItem(id)) {
	                        System.out.println("Item removido com sucesso!");
	                    } else {
	                        System.out.println("Item não encontrado.");
	                    }
	                } catch (IllegalArgumentException e) {
	                    System.out.println("ID inválido!");
	                }
	                
	                
	                break;
	   
	            }
	            
	            case 4 ->{
	            	System.out.println("Digite o ID do item para marcar como concluido: ");
	            	String idStr = scanner.nextLine();
	            	UUID id = UUID.fromString(idStr);
	            	if (lista.marcarConcluido(id)) {
	            		System.out.println("Item Marcado como concluido!");
	            	} else {
	            		System.out.println("Item nao encontrado!");	      
	            	}
	            	break;
	            }
	            	
	            	            
	            case 0 -> {
	                 System.out.println("Saindo...");
	                 rodando = false;
	                }

	                default -> System.out.println("Opção inválida!");
	            }
	        }

	        scanner.close();
	    }
}


	