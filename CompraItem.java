public class CompraItem {

    private Item item;
    private double preco;
    private double quantidadeComprada;

    public CompraItem(Item item) {
        this.item = item;
    }

    public Item getItem() { return item; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }
    public double getQuantidadeComprada() { return quantidadeComprada; }
    public void setQuantidadeComprada(double quantidadeComprada) { this.quantidadeComprada = quantidadeComprada; }
    public double getTotal() { return preco * quantidadeComprada; }
}
