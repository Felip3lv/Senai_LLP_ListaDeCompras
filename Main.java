import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static List<ListaCompra> listas = new ArrayList<>();

    public static void main(String[] args) {

        int opcao;

        do {

            System.out.println(".-------------------.");
            System.out.println("| Gestão de compras |");
            System.out.println("'-------------------'");
            System.out.println("1. Nova lista");
            System.out.println("2. Fazer compras");
            System.out.println("3. Relatório");
            System.out.println("0. Sair");

            System.out.print("\n>> Opção: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    novaLista();
                    break;

                case 2:
                    fazerCompras();
                    break;

                case 3:
                    relatorio();
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private static void novaLista() {

        String dataAtual =
                LocalDate.now().format(
                        DateTimeFormatter.ofPattern("yyyyMMdd"));

        String nomePadrao = "lista_" + dataAtual;

        System.out.print(
                "\n>> Nova lista, informe o nome [" +
                nomePadrao + "]: ");

        String nome = scanner.nextLine();

        if (nome.isBlank()) {
            nome = nomePadrao;
        }

        ListaCompra lista = new ListaCompra(nome);

        while (true) {

            System.out.println("\n>> ---Informe o item---------");

            System.out.print("Descrição: ");
            String descricao = scanner.nextLine();

            if (descricao.isBlank()) {
                break;
            }

            System.out.print("Unidade (UN, CX, KG, LT): ");
            String unidade = scanner.nextLine().toUpperCase();

            System.out.print("Quantidade: ");
            double quantidade =
                    Double.parseDouble(scanner.nextLine());

            Item item = new Item(
                    descricao,
                    unidade,
                    quantidade
            );

            lista.adicionarItem(item);
        }

        listas.add(lista);

        System.out.println(">> ---Lista salva!---------");
    }

    private static void fazerCompras() {

        ListaCompra lista = selecionarLista();

        if (lista == null) {
            return;
        }

        System.out.println(
                "\n>> ---Fazer compras [" +
                lista.getNome() + "]---");

        int totalItens = lista.getItens().size();

        for (int i = 0; i < totalItens; i++) {

            CompraItem compraItem =
                    lista.getItens().get(i);

            Item item = compraItem.getItem();

            System.out.println(
                    "\n(" + (i + 1) + "/" + totalItens + ") Produto "
                    + item.getDescricao()
                    + " "
                    + item.getQuantidade()
                    + " "
                    + item.getUnidade());

            System.out.print(
                    "Quantidade ["
                    + item.getQuantidade()
                    + " "
                    + item.getUnidade()
                    + "]: ");

            String qtdStr = scanner.nextLine();

            double quantidade;

            if (qtdStr.isBlank()) {
                quantidade = item.getQuantidade();
            } else {
                quantidade = Double.parseDouble(qtdStr);
            }

            System.out.print("Preço: ");
            double preco =
                    Double.parseDouble(scanner.nextLine());

            if (preco == 0) {
                continue;
            }

            compraItem.setPreco(preco);
            compraItem.setQuantidadeComprada(quantidade);

            System.out.printf(
                    "Total Item: R$ %.2f%n",
                    compraItem.getTotal()
            );
        }

        System.out.printf(
                "\n>> ---Total------------------%nR$: %.2f%n",
                lista.getTotalCompra()
        );
    }

    private static void relatorio() {

        ListaCompra lista = selecionarLista();

        if (lista == null) {
            return;
        }

        System.out.println(
                "\n>> ---Relatório [" +
                lista.getNome() +
                "]---");

        System.out.println(
                "Item, Descrição, Qtd, UN, Preço");

        int contador = 1;
        double qtdTotal = 0;

        for (CompraItem compraItem : lista.getItens()) {

            qtdTotal += compraItem.getQuantidadeComprada();

            System.out.printf(
                    "%d, %s, %.2f, %s, %.2f%n",
                    contador++,
                    compraItem.getItem().getDescricao(),
                    compraItem.getQuantidadeComprada(),
                    compraItem.getItem().getUnidade(),
                    compraItem.getPreco()
            );
        }

        System.out.printf(
                "0, TOTAL, %.2f, UN, %.2f%n",
                qtdTotal,
                lista.getTotalCompra()
        );
    }

    private static ListaCompra selecionarLista() {

        if (listas.isEmpty()) {
            System.out.println("Nenhuma lista cadastrada!");
            return null;
        }

        System.out.println("\nListas disponíveis:");

        for (int i = 0; i < listas.size(); i++) {
            System.out.println(
                    (i + 1) + " - " +
                    listas.get(i).getNome()
            );
        }

        System.out.print("Escolha: ");

        int opcao =
                Integer.parseInt(scanner.nextLine());

        return listas.get(opcao - 1);
    }
}