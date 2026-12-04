package org.example.api_stockmanager.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "produtos")
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    private String nome;

    private String descricao;

    @Column(name = "preco_compra")
    private BigDecimal precoCompra;
    @Column(name = "preco_venda")
    private BigDecimal precoVenda;

    private Integer quantidade;

    @Column(name = "estoque_minimo")
    private Integer estoqueMinimo;

    private Boolean ativo = true;


    public Produto() {
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do produto não pode ser vazio ou conter apenas espaços.");
        }
        nome = nome.trim();
        int tamanho = nome.length();

        if (tamanho > 120){
            throw new IllegalArgumentException("o nome só suporta até 120 caracteres.");
        }
        this.nome = nome;
    }

    public String getDescricao() {


        return descricao;

    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()){
            throw new IllegalArgumentException("A descriçao nao pode ser vazio ou conter apenas espaços");
        }
        descricao = descricao.trim();
        int tamanho = descricao.length();
        if (tamanho > 255){
            throw new IllegalArgumentException("A descricao só suporta até 255 caracteres");
        }
        this.descricao = descricao;
    }

    public BigDecimal getPrecoCompra() {
        return precoCompra;
    }

    public void setPrecoCompra(BigDecimal precoCompra) {
        if (precoCompra == null || precoCompra.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preço de compra deve ser maior que zero.");
        }
        this.precoCompra = precoCompra;
    }

    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(BigDecimal precoVenda) {
        if (precoVenda == null || precoVenda.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preço de venda deve ser maior que zero.");
        }this.precoVenda = precoVenda;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        if (quantidade <= 0){
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        this.quantidade = quantidade;
    }

    public Integer getEstoqueMinimo() {

        return estoqueMinimo;
    }

    public void setEstoqueMinimo(Integer estoqueMinimo) {
        if (estoqueMinimo <= 0){
            throw new IllegalArgumentException("A quantidade do estoque deve ser maior que zero.");
        }this.estoqueMinimo = estoqueMinimo;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

}
