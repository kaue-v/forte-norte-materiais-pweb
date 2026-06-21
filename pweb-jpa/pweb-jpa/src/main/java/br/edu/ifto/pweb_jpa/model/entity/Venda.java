    package br.edu.ifto.pweb_jpa.model.entity;

    import br.edu.ifto.pweb_jpa.model.entity.pessoa.Pessoa;
    import jakarta.persistence.*;

    import java.io.Serializable;
    import java.math.BigDecimal;
    import java.time.LocalDate;
    import java.time.LocalDateTime;
    import java.util.ArrayList;
    import java.util.List;

    @Entity
    public class Venda implements Serializable {

        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Id
        private Long id;

        private LocalDateTime data;

        //armazena o total da venda
        public BigDecimal total(){
            BigDecimal total =  BigDecimal.ZERO;
            for (Item i : itens){
                total = total.add(i.total());
            }
            return total;
        };

        @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL)
        private List<Item> itens = new ArrayList<>();

        @ManyToOne
        @JoinColumn(name = "id_pessoa")
        private Pessoa cliente;

        @Enumerated(EnumType.STRING)
        private FormaPagamento formaPagamento;

        @ManyToOne
        @JoinColumn(name = "id_endereco")
        private Endereco enderecoEntrega;

        public Pessoa getCliente() {
            return cliente;
        }

        public void setCliente(Pessoa cliente) {
            this.cliente = cliente;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public LocalDateTime getData() {
            return data;
        }

        public void setData(LocalDateTime data) {
            this.data = data;
        }

        public List<Item> getItens() {
            return itens;
        }

        public void setItens(List<Item> itens) {
            this.itens = itens;
        }

        public FormaPagamento getFormaPagamento() {
            return formaPagamento;
        }

        public void setFormaPagamento(FormaPagamento formaPagamento) {
            this.formaPagamento = formaPagamento;
        }

        public Endereco getEnderecoEntrega() {
            return enderecoEntrega;
        }

        public void setEnderecoEntrega(Endereco enderecoEntrega) {
            this.enderecoEntrega = enderecoEntrega;
        }
    }
