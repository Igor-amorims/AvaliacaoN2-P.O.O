package Exerc1;

import java.util.ArrayList;

public class Exerc1CursoEspecializacao extends Exerc1Curso {
	
	private boolean latoSensu;
	private double adicionalDiploma;
	
	public Exerc1CursoEspecializacao(int codigo, int cargaHoraria, int sala, String nome, String nomeProfessor,double valorCurso, ArrayList<Exerc1Aluno> alunos, boolean latoSensu) {
		super(codigo, cargaHoraria, sala, nome, nomeProfessor, valorCurso, alunos);
		this.latoSensu = latoSensu;
	}
	
	public boolean getLatoSensu() {
        return latoSensu;
    }

    public void setLatoSensu(boolean latoSensu) {
        this.latoSensu = latoSensu;
    }
    
    public double getAdicionalDiploma() {
        return adicionalDiploma;
    }
	
	public void setAdicionalDiploma() {
		this.adicionalDiploma = adicionalDiploma;
		int totalAlunos = getAlunos().size();
		
		if (totalAlunos <= 10) {
            this.adicionalDiploma = totalAlunos * 25.0;
        } else if (totalAlunos <= 30) {
            this.adicionalDiploma = totalAlunos * 20.0;
        } else {
            this.adicionalDiploma = totalAlunos * 18.0;
        }
	
	}
	
	@Override
    public String toString() {
        return "CursoEspecializacao{" +
                "latoSensu=" + latoSensu +
                ", adicionalDiploma=" + adicionalDiploma +
                "} " + super.toString();
    }

}
