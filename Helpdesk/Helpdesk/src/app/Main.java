package app;
import model.*;
import service.Helpdesk;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static PrioridadeChamado escolherPrioridade(Scanner entrada){
        System.out.println("1 - Baixa | 2 - Média | 3 - Alta");
        int opcao = entrada.nextInt();
        if (opcao == 1) return PrioridadeChamado.BAIXA;
        if (opcao == 2) return PrioridadeChamado.MEDIA;
        if (opcao == 3) return PrioridadeChamado.ALTA;
        return null;
    }

    public static StatusChamado escolherStatus(Scanner entrada){
        System.out.println("1 - Aberto, 2 - Em andamento, 3 - Resolvido, 4 - Cancelado");
        int opcaos = entrada.nextInt();
        if (opcaos == 1) return StatusChamado.ABERTO;
        if (opcaos == 2) return StatusChamado.EM_ANDAMENTO;
        if (opcaos == 3) return StatusChamado.RESOLVIDO;
        if (opcaos == 4) return StatusChamado.CANCELADO;
        return null;
    }

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        Helpdesk hd = new Helpdesk();

        int opcao;
        do{
            System.out.println("---Sistema HelpDesk---");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Abrir Chamado");
            System.out.println("3 - Alterar Status de Chamado");
            System.out.println("4 - Listar Chamados por Status");
            System.out.println("0 - Sair");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao){
                case 1: {
                    System.out.println("Nome: ");
                    String nome = entrada.nextLine();
                    System.out.println("Email: ");
                    String email = entrada.nextLine();
                    hd.cadastrarCliente(nome, email);
                    System.out.println("Cliente cadastrado!");
                    break;
                }
                case 2: {
                    System.out.println("Número do chamado: ");
                    Integer numero = entrada.nextInt();
                    entrada.nextLine();

                    System.out.println("Título: ");
                    String titulo = entrada.nextLine();
                    System.out.println("Descrição: ");
                    String descricao = entrada.nextLine();

                    System.out.println("Email do cliente: ");
                    String email = entrada.nextLine();

                    Cliente cli = hd.buscarCliente(email);
                    if (cli == null){
                        System.out.println("Cliente não foi encontrado");
                        break;
                    }

                    PrioridadeChamado prio = escolherPrioridade(entrada);

                    hd.abrirChamado(numero, titulo, descricao, prio, cli);
                    System.out.println("Chamado foi aberto!");
                    break;
                }
                case 3: {
                    hd.mostrarChamados();
                    System.out.println("Digite o número do chamado que deseja alterar: ");
                    int numero = entrada.nextInt();

                    Chamado ch = hd.buscarChamado(numero);
                    if(ch == null){
                        System.out.println("Chamado não encontrado");
                        break;
                    }

                    StatusChamado status = escolherStatus(entrada);
                    ch.setStatus(status);

                    System.out.println("Status alterado com sucesso!");
                    break;
                }
                case 4:{
                    System.out.println("Digite o status que deseja buscar: ");
                    StatusChamado s = escolherStatus(entrada);
                    hd.filtrarChamados(s);
                }

            }

        } while(opcao != 0);

    }
}
