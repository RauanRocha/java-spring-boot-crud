
package com.example.exercicios.crud.models;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_fornecedor")
public class FornecedorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nomeFantasiaFornecedor")
    private String nomeFantasia;

    @Column(name = "cnpjFornecedor")
    private String cnpj;

    private String contato;

    public FornecedorModel() {}

    public Long getId() { return id; }
    public String getNomeFantasia() { return nomeFantasia; }
    public String getCnpj() { return cnpj; }
    public String getContato() { return contato; }

    public void setId(Long id) { this.id = id; }
    public void setNomeFantasia(String nomeFantasia) { this.nomeFantasia = nomeFantasia; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }
    public void setContato(String contato) { this.contato = contato; }
}