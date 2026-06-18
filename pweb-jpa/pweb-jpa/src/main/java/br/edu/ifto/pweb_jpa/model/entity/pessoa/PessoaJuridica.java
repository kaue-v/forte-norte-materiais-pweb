package br.edu.ifto.pweb_jpa.model.entity.pessoa;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class PessoaJuridica extends Pessoa{

    @NotBlank
    private String razaoSocial;

    @NotBlank
    @Size(min = 14, max = 18)
    private String cnpj;

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getTipo(){return "Pessoa Jurídica";}
}
