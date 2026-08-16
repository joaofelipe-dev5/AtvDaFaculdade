import model.Cliente;
import model.Pedido;
import model.Produto;
import repository.Repositorio;
import util.MetodosGenericos;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    private static final Repositorio<Cliente> repositorioClientes = new Repositorio<>();
    private static final Repositorio<Produto> repositorioProdutos = new Repositorio<>();
    private static final Repositorio<Pedido> repositorioPedidos = new Repositorio<>();

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenuPrincipal();
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    gerenciarClientes();
                    break;
                case 2:
                    gerenciarProdutos();
                    break;
                case 3:
                    gerenciarPedidos();
                    break;
                case 0:
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenuPrincipal() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("SISTEMA DE CADASTRO GENERICO");
        System.out.println("========================================");
        System.out.println("1 - Gerenciar Clientes");
        System.out.println("2 - Gerenciar Produtos");
        System.out.println("3 - Gerenciar Pedidos");
        System.out.println("0 - Sair");
    }

    private static void gerenciarClientes() {
        int opcao;

        do {
            exibirMenuEntidade("GERENCIAR CLIENTES", "cliente");
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    cadastrarCliente();
                    break;
                case 2:
                    consultarItem(repositorioClientes, "cliente");
                    break;
                case 3:
                    removerItem(repositorioClientes, "Cliente");
                    break;
                case 4:
                    listarItens(repositorioClientes, "clientes");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private static void gerenciarProdutos() {
        int opcao;

        do {
            exibirMenuEntidade("GERENCIAR PRODUTOS", "produto");
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    cadastrarProduto();
                    break;
                case 2:
                    consultarItem(repositorioProdutos, "produto");
                    break;
                case 3:
                    removerItem(repositorioProdutos, "Produto");
                    break;
                case 4:
                    listarItens(repositorioProdutos, "produtos");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private static void gerenciarPedidos() {
        int opcao;

        do {
            exibirMenuEntidade("GERENCIAR PEDIDOS", "pedido");
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    cadastrarPedido();
                    break;
                case 2:
                    consultarItem(repositorioPedidos, "pedido");
                    break;
                case 3:
                    removerItem(repositorioPedidos, "Pedido");
                    break;
                case 4:
                    listarItens(repositorioPedidos, "pedidos");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private static void exibirMenuEntidade(String titulo, String entidade) {
        System.out.println();
        System.out.println("========================================");
        System.out.println(titulo);
        System.out.println("========================================");
        System.out.println("1 - Cadastrar " + entidade);
        System.out.println("2 - Consultar " + entidade);
        System.out.println("3 - Remover " + entidade);
        System.out.println("4 - Listar " + entidade + "s");
        System.out.println("0 - Voltar");
    }

    private static void cadastrarCliente() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("CADASTRO DE CLIENTE");
        System.out.println("========================================");

        int id = lerIdValido();
        if (repositorioClientes.existe(id)) {
            System.out.println("Ja existe um cliente cadastrado com esse ID.");
            return;
        }

        String nome = lerTextoObrigatorio("Digite o nome: ");
        String email = lerTextoObrigatorio("Digite o email: ");

        repositorioClientes.adicionar(new Cliente(id, nome, email));
        System.out.println("Cliente cadastrado com sucesso!");
        demonstrarMetodosGenericos(repositorioClientes.listar());
    }

    private static void cadastrarProduto() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("CADASTRO DE PRODUTO");
        System.out.println("========================================");

        int id = lerIdValido();
        if (repositorioProdutos.existe(id)) {
            System.out.println("Ja existe um produto cadastrado com esse ID.");
            return;
        }

        String nome = lerTextoObrigatorio("Digite o nome: ");
        double preco = lerDoublePositivo("Digite o preco: ");

        repositorioProdutos.adicionar(new Produto(id, nome, preco));
        System.out.println("Produto cadastrado com sucesso!");
        demonstrarMetodosGenericos(repositorioProdutos.listar());
    }

    private static void cadastrarPedido() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("CADASTRO DE PEDIDO");
        System.out.println("========================================");

        int id = lerIdValido();
        if (repositorioPedidos.existe(id)) {
            System.out.println("Ja existe um pedido cadastrado com esse ID.");
            return;
        }

        String descricao = lerTextoObrigatorio("Digite a descricao: ");
        double valor = lerDoublePositivo("Digite o valor: ");

        repositorioPedidos.adicionar(new Pedido(id, descricao, valor));
        System.out.println("Pedido cadastrado com sucesso!");
        demonstrarMetodosGenericos(repositorioPedidos.listar());
    }

    private static <T extends model.Identificavel> void consultarItem(Repositorio<T> repositorio, String nomeEntidade) {
        int id = lerIdValido();
        Optional<T> item = repositorio.buscarPorId(id);

        if (item.isPresent()) {
            System.out.println("Dados encontrados:");
            System.out.println(item.get());
        } else {
            System.out.println("Nenhum " + nomeEntidade + " encontrado com esse ID.");
        }
    }

    private static <T extends model.Identificavel> void removerItem(Repositorio<T> repositorio, String nomeEntidade) {
        int id = lerIdValido();
        boolean removido = repositorio.removerPorId(id);

        if (removido) {
            System.out.println(nomeEntidade + " removido com sucesso!");
        } else {
            System.out.println("Nenhum registro encontrado com esse ID.");
        }
    }

    private static <T extends model.Identificavel> void listarItens(Repositorio<T> repositorio, String nomePlural) {
        List<T> itens = repositorio.listar();

        if (itens.isEmpty()) {
            System.out.println("Nao existem " + nomePlural + " cadastrados.");
            return;
        }

        System.out.println("Itens cadastrados:");
        MetodosGenericos.imprimirColecao(itens);
    }

    private static <T> void demonstrarMetodosGenericos(List<T> itens) {
        System.out.println("Total no repositorio: " + MetodosGenericos.contarElementos(itens));
        MetodosGenericos.obterPrimeiro(itens)
                .ifPresent(primeiro -> System.out.println("Primeiro item cadastrado: " + primeiro));
    }

    private static int lerIdValido() {
        int id;

        do {
            id = lerInteiro("Digite o ID: ");
            if (id <= 0) {
                System.out.println("O ID deve ser maior que zero.");
            }
        } while (id <= 0);

        return id;
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }

    private static double lerDoublePositivo(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim().replace(",", ".");

            try {
                double valor = Double.parseDouble(entrada);
                if (valor > 0) {
                    return valor;
                }
                System.out.println("O valor deve ser maior que zero.");
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero valido.");
            }
        }
    }

    private static String lerTextoObrigatorio(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();

            if (!texto.isEmpty()) {
                return texto;
            }

            System.out.println("Esse campo nao pode ficar vazio.");
        }
    }
}
