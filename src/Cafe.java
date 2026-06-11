public class Cafe extends ItemMenu { 
    private char tamanho; 
    // Os tamanhos são 'P' pra pequeno
    // 'M' pra médio e 'G' pra grande


    // Esse é o construtor
    public Cafe(String nome, double precoBase, char tamanho) {
        // O super chama o construtor da classe pai, que é a ItemMenu
        super(nome, precoBase);
        this.tamanho = Character.toUpperCase(tamanho);
    }

    // Aqui acontece o polimorfismo, onde a classe filha (Cafe) tem uma implementação diferente do método calcularPrecoFinal() da classe pai (ItemMenu)
    @Override
    public double calcularPrecoFinal() {
        switch (tamanho) {
            case 'M':
                return getPrecoBase() * 1.20; // 20% mais caro
            case 'G':
                return getPrecoBase() * 1.40; // 40% mais caro
            case 'P':
            default:
                return getPrecoBase(); // Preço normal
        }
    }

    public char getTamanho() {
        return tamanho;
    }

}
