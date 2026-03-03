package com.projetoaprendendovalidation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "medicamento")
public class Medicamento {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @NotNull
	    @NotBlank
	    @Size(min = 2, max = 100)
	    private String nome;

	    @NotNull
	    @NotBlank
	    @Size(min = 5, max = 500, message= "Insira a bula corretamente")
	    private String bula;

	    @NotNull
	    @NotBlank
	    @Size(min = 8, max = 20, message= "Insira a validade corretamente")
	    private String dataValidade;

		public Medicamento() {
	
		}

		public Medicamento(Long id, @NotNull @NotBlank @Size(min = 2, max = 100) String nome,
				@NotNull @NotBlank @Size(min = 5, max = 500) String bula,
				@NotNull @NotBlank @Size(min = 8, max = 20) String dataValidade) {
			this.id = id;
			this.nome = nome;
			this.bula = bula;
			this.dataValidade = dataValidade;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getNome() {
			return nome;
		}

		public void setNome(String nome) {
			this.nome = nome;
		}

		public String getBula() {
			return bula;
		}

		public void setBula(String bula) {
			this.bula = bula;
		}

		public String getDataValidade() {
			return dataValidade;
		}

		public void setDataValidade(String dataValidade) {
			this.dataValidade = dataValidade;
		}

}
