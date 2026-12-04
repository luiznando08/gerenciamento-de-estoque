package org.example.api_stockmanager.model;


import jakarta.persistence.*;

@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id")
    private long id;
    @Column(name = "nome")
    private String nome_categoria;
    @Column(name = "descricao")
    private String descricao_categoria;
    @Column(name = "ativo")
    private Boolean ativo = true;





    public String getNome_categoria() {
        return nome_categoria;
    }

    public void setNome_categoria(String nome_categoria) {
        if (nome_categoria == null || nome_categoria.isBlank()) {
            throw new IllegalArgumentException("O nome da categoria não pode ser vazio ou conter apenas espaços.");
        }
        nome_categoria = nome_categoria.trim();
        int tamanho = nome_categoria.length();
        if (tamanho > 100){
            throw new IllegalArgumentException("O espaço nome permite até 100 caracteres");
        }
        this.nome_categoria = nome_categoria;

    }

    public String getDescricao_categoria() {
        return descricao_categoria;
    }

    public void setDescricao_categoria(String descricao_categoria) {
        if (descricao_categoria == null || descricao_categoria.isBlank()) {
            this.descricao_categoria = null;
            return;
        }
            descricao_categoria = descricao_categoria.trim();
        int tamanho = descricao_categoria.length();

        if (tamanho > 255){
            throw new IllegalArgumentException("O espaço categoria permite até 255 caracteres");
        }
        this.descricao_categoria = descricao_categoria;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
}
