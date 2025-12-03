package Exerc1;

import java.util.ArrayList;

public class Exerc1Curso {
	
	private int codigo, cargaHoraria, sala;
	private String nome, nomeProfessor;
	private double valorCurso;
	private ArrayList<Exerc1Aluno>alunos;
	
	public Exerc1Curso(int codigo, int cargaHoraria, int sala, String nome, String nomeProfessor,double valorCurso, ArrayList<Exerc1Aluno>alunos ) {
		this.setCodigo(codigo);
		this.setCargaHoraria(cargaHoraria);
		this.setSala(sala);
		this.setNome(nome);
		this.setNomeProfessor(nomeProfessor);
		this.setValorCurso(valorCurso);
		this.setAlunos(new ArrayList<>(alunos));	
		
		
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public int getCargaHoraria() {
		return cargaHoraria;
	}

	public void setCargaHoraria(int cargaHoraria) {
		this.cargaHoraria = cargaHoraria;
	}

	public int getSala() {
		return sala;
	}

	public void setSala(int sala) {
		this.sala = sala;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getNomeProfessor() {
		return nomeProfessor;
	}

	public void setNomeProfessor(String nomeProfessor) {
		this.nomeProfessor = nomeProfessor;
	}

	public double getValorCurso() {
		return valorCurso;
	}

	public void setValorCurso(double valorCurso) {
		this.valorCurso = valorCurso;
	}

	public ArrayList<Exerc1Aluno> getAlunos() {
		return alunos;
	}

	public void setAlunos(ArrayList<Exerc1Aluno> alunos) {
		this.alunos = alunos;
	}
	
	@Override
    public String toString() {
        return "Curso{" +
                "codigo=" + codigo +
                ", nome='" + nome + '\'' +
                ", professor='" + nomeProfessor + '\'' +
                ", sala=" + sala +
                ", cargaHoraria=" + cargaHoraria +
                ", valorCurso=" + valorCurso +
                ", alunos=" + alunos.size() +
                '}';
    }

}
