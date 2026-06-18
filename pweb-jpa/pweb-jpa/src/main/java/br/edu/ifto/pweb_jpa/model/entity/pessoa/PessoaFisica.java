package br.edu.ifto.pweb_jpa.model.entity.pessoa;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class PessoaFisica extends Pessoa{
    @NotBlank
    @Size(min = 11, max = 14)
    private String cpf;

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTipo(){return "Pessoa Fisica";}
}
