package crudcontatos;

import java.util.*;

public class ContatosView {
    
    private ContatosController controller = new ContatosController();
    
    public ContatosView(){
        int opcao = 0;
        Scanner sc = new Scanner(System.in);


        while (opcao != 5){
        System.out.println("===== OPÇÕES =====");
        System.out.println(" 1 - ADICIONAR ");
        System.out.println(" 2 - ATUALIZAR ");
        System.out.println(" 3 -  REMOVER ");
        System.out.println(" 4 -  LISTAR  ");
        System.out.println(" 5 -   SAIR ");
        System.out.print("Escolha: ");
        opcao = sc.nextInt();
        sc.nextLine();

        switch (opcao) {
            case 1 :
                System.out.print("Nome: ");
                String nome = sc.nextLine();

                System.out.print("Número: ");
                String numero = sc.nextLine();

                controller.adicionar(new Contatos(opcao, nome, numero));
                System.out.println("Contato adicionado com sucesso! ");
                break;
            case 2 :
                System.out.print("ID do contato: ");
                int idatt = sc.nextInt();
                sc.nextLine();

                System.out.print("Novo nome: ");
                String novonome = sc.nextLine();

                System.out.print("Novo contato: ");
                String novonumero = sc.nextLine();

                boolean att = controller.atualizar(idatt, new Contatos(idatt, novonome, novonumero));
                System.out.println(att ? "Atualizado" : "ID nao encontrado");
                break;
            case 3 :
                System.out.println("ID do contato: ");
                int idrem = sc.nextInt();
                sc.nextLine();

                boolean rem = controller.remover(idrem);
                System.out.println(rem ? "removido com sucesso!!" : "ID não encontrada");
                break;
            case 4:
                System.out.println("-----Lista atual-----");
                for (Contatos c : controller.listar()){
                    System.out.println(c);
                } 
                break;
            case 5: 
                System.out.println("Saindo...");
                break;
            default:
                System.out.print("opção inválida! ");
                break;
        }

        
        }
        System.out.println("-----Lista de Contatos final-----");
        for (Contatos c : controller.listar()){
            System.out.println(c);
        }
        sc.close();
    }

    public static void main(String[] args) {
        new ContatosView();
    }
}
