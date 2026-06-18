package br.edu.ifto.pweb_jpa.model.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Carrinho  implements Serializable {

    private List<Item> itens = new ArrayList<>();

    public void adicionarItem(Item item){
        //verifica se o produto já está no carrinho
        for (Item i : itens){
            if (i.getProduto().getId().equals(item.getProduto().getId())){
                i.setQuantidade(i.getQuantidade().add(item.getQuantidade()));
                return;
            }
        }
        itens.add(item);
    }

    public void removerItem(Long produtoId){
        itens.removeIf(i -> i.getProduto().getId().equals(produtoId));
    }

    public void incrementar(Long produtoId){
        for (Item i : itens){
            if (i.getProduto().getId().equals(produtoId)){
                i.setQuantidade(i.getQuantidade().add(BigDecimal.ONE));            }
        }
    }

    public void decrementar(Long produtoId){
        for (Item i : itens){
            if (i.getProduto().getId().equals(produtoId)){
                if (i.getQuantidade().compareTo(BigDecimal.ONE) > 0){
                    i.setQuantidade(i.getQuantidade().subtract(BigDecimal.ONE));
                }
            }
        }
    }

    public int qtdItens(){
        return itens.stream()
                .map(Item::getQuantidade)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .intValue();
    }

    public BigDecimal total(){
        return itens.stream()
                .map(Item::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<Item> getItens() {
        return itens;
    }
}
