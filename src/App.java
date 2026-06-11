public class App {
    public static void main(String[] args) throws Exception {
        // Criando o pedido da mesa 1
        Pedido pedido1 = new Pedido(101);

        // Criando cafés temáticos (Herança de ItemMenu)
        ItemMenu cafe1 = new Cafe("Expresso Ronrom (Pequeno)", 6.00, 'P');
        ItemMenu cafe2 = new Cafe("Cappuccino Bigodes (Grande)", 10.00, 'G');
        
        // Criando um item regular do menu (sem tamanho específico)
        ItemMenu muffin = new ItemMenu("Muffin de Atum (Brincadeira, é de Chocolate)", 8.50);

        // Adicionando os itens ao pedido
        pedido1.adicionarItem(cafe1);
        pedido1.adicionarItem(cafe2);
        pedido1.adicionarItem(muffin);

        // Exibindo a conta do cliente
        pedido1.exibirResumo();
    }
}
