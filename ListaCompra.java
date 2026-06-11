import java.util.ArrayList;
import java.util.List;

public class ListaCompra {
    private String nome;
    private List<CompraItem> itens = new ArrayList<>();

    public ListaCompra(String nome) { this.nome = nome; }
    public String getNome() { return nome; }
    public List<CompraItem> getItens() { return itens; }

    public void adicionarItem(Item item) {
        itens.add(new CompraItem(item));
    }

    public double getTotalCompra() {
        double total = 0;
        for (CompraItem item : itens) total += item.getTotal();
        return total;
    }
}
