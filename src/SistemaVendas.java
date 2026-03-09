import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class SistemaVendas {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Venda> vendas = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n===== CONTROLE DE VENDAS =====");
            System.out.println("1 - Nova venda");
            System.out.println("2 - Listar vendas");
            System.out.println("3 - Total vendido por data");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    System.out.print("Digite o valor da venda: ");
                    double valor = scanner.nextDouble();

                    System.out.println("Forma de pagamento:");
                    System.out.println("1 - DINHEIRO");
                    System.out.println("2 - PIX");
                    System.out.println("3 - CREDITO");
                    System.out.println("4 - DEBITO");
                    System.out.print("Escolha: ");

                    int forma = scanner.nextInt();
                    FormaPagamento formaPagamento = null;

                    switch (forma) {
                        case 1:
                            formaPagamento = FormaPagamento.DINHEIRO;
                            break;
                        case 2:
                            formaPagamento = FormaPagamento.PIX;
                            break;
                        case 3:
                            formaPagamento = FormaPagamento.CREDITO;
                            break;
                        case 4:
                            formaPagamento = FormaPagamento.DEBITO;
                            break;
                        default:
                            System.out.println("Opção inválida!");
                            continue;
                    }

                    System.out.print("Digite a data da venda (dd/MM/yyyy): ");
                    String dataTexto = scanner.next();

                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    LocalDate data = LocalDate.parse(dataTexto, formatter);

                    Venda novaVenda = new Venda(valor, formaPagamento, data);
                    vendas.add(novaVenda);

                    System.out.println("Venda registrada com sucesso!");
                    break;

                case 2:
                    if (vendas.isEmpty()) {
                        System.out.println("Nenhuma venda registrada.");
                    } else {
                        for (Venda v : vendas) {
                            v.exibirVenda();
                            System.out.println("-------------------");
                        }
                    }
                    break;

                case 3:

                    System.out.print("Digite a data para calcular o total (dd/MM/yyyy): ");
                    String dataBuscaTexto = scanner.next();

                    DateTimeFormatter formatterBusca = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    LocalDate dataBusca = LocalDate.parse(dataBuscaTexto, formatterBusca);

                    double total = 0;

                    for (Venda v : vendas) {
                        if (v.getData().equals(dataBusca)) {
                            total += v.getValor();
                        }
                    }

                    System.out.println("Total vendido em " + dataBuscaTexto + ": R$ " + total);
                    break;

                case 4:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 4);

        scanner.close();
    }
}