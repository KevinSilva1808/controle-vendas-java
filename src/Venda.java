import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Venda {

    private double valor;
    private FormaPagamento formaPagamento;
    private LocalDate data;

    // Construtor
    public Venda(double valor, FormaPagamento formaPagamento, LocalDate data) {
        this.valor = valor;
        this.formaPagamento = formaPagamento;
        this.data = data;
    }
    // Método para retornar o valor (necessário para calcular total)
    public double getValor() {
        return valor;
    }

    public FormaPagamento getFormaPagamento(){
        return formaPagamento;
    }

    public LocalDate getData() {
    return data;
    }

    // Método para exibir a venda
    public void exibirVenda() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Valor: R$ " + valor);
        System.out.println("Forma de pagamento: " + formaPagamento);
        System.out.println("Data: " + data.format(formatter));
    }
}