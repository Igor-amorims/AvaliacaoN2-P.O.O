package Exerc1;

public class Exerc1Aluno {
	
	private int codigo, idade;
	private String nome, cpf, endereco;
	private boolean sexo;
	private Exerc1Notas notas;
	
	public Exerc1Aluno(int codigo, int idade, String nome, String cpf, String endereco, boolean sexo, Exerc1Notas notas) {
		this.codigo = codigo;
		this.idade = idade;
		this.nome = nome;
		this.cpf = cpf;
		this.endereco = endereco;
		this.sexo = sexo;
		this.notas = notas;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public boolean isSexo() {
		return sexo;
	}

	public void setSexo(boolean sexo) {
		this.sexo = sexo;
	}

	public Exerc1Notas getNotas() {
		return notas;
	}

	public void setNotas(Exerc1Notas notas) {
		this.notas = notas;
	}
	
	public String getSituacao() {
        if (notas.getMedia() >= 6.0) {
            return "Aprovado";
        } else {
            return "Reprovado";
        }
    }
	
	 @Override
	    public String toString() {
	        return "Aluno{" +
	                "codigo=" + codigo +
	                ", nome='" + nome + '\'' +
	                ", cpf='" + cpf + '\'' +
	                ", endereco='" + endereco + '\'' +
	                ", sexo=" + (sexo ? "Masculino" : "Feminino") +
	                ", idade=" + idade +
	                ", notas=" + notas +
	                ", situacao='" + getSituacao() + '\'' +
	                '}';
	    }

}
