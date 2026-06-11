import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int numeroPedido;
    private List<ItemMenu> itens; // Agregação

    public Pedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemMenu item) {
        itens.add(item);
    }

    public double calcularTotalPedido() {
        double total = 0;
        for (ItemMenu item : itens) {
            // Aqui acontece a mágica do polimorfismo: o Java sabe se deve
            // chamar o calcularPrecoFinal de ItemMenu ou de Cafe automaticamente!
            total += item.calcularPrecoFinal();
        }
        return total;
    }

    public void exibirResumo() {
        System.out.println("\n--- 🐾 DETALHES DO PEDIDO #" + numeroPedido + " ---");
        for (ItemMenu item : itens) {
            System.out.printf("- %s: R$ %.2f\n", item.getNome(), item.calcularPrecoFinal());
        }
        System.out.printf("TOTAL: R$ %.2f\n", calcularTotalPedido());
        System.out.println("-----------------------------------");
    }
}