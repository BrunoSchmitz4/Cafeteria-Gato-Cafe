public class ItemMenu {

    // Aqui acontece o encapsulamento, onde os atributos nome e precoBase são privados e só podem ser acessados através dos métodos públicos getNome() e getPrecoBase()
    private String nome;
    private double precoBase;

    public ItemMenu(String nome, double precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public double calcularPrecoFinal() {
        return precoBase;
    }
}
