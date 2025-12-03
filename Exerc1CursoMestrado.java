package Exerc1;

import java.util.ArrayList;

public class Exerc1CursoMestrado extends Exerc1Curso {
	
	private boolean strictoSensu;
	private double adicionalDiploma;

	public Exerc1CursoMestrado(int codigo, int cargaHoraria, int sala, String nome, String nomeProfessor,double valorCurso, ArrayList<Exerc1Aluno> alunos, boolean strictoSensu) {
		super(codigo, cargaHoraria, sala, nome, nomeProfessor, valorCurso, alunos);
		this.strictoSensu = strictoSensu;
	}
	
	public boolean getLatoSensu() {
        return strictoSensu;
    }

    public void setLatoSensu(boolean latoSensu) {
        this.strictoSensu = latoSensu;
    }
    
    public double getAdicionalDiploma() {
    	return this.adicionalDiploma;
    }
	
	public void setAdicionalDiploma() {
		int totalAlunos = getAlunos().size();
		
		if (totalAlunos <= 5) {
			this.adicionalDiploma = totalAlunos * 45;
		}
		else if(totalAlunos <= 15) {
			this.adicionalDiploma = totalAlunos * 43;
		}
		else if(totalAlunos <= 30) {
			this.adicionalDiploma = totalAlunos * 40;
		}
		else {
			this.adicionalDiploma = totalAlunos * 36;
		}
	}
	
	 @Override
	    public String toString() {
	        return "CursoMestrado{" +
	                "strictoSensu=" + strictoSensu +
	                ", adicionalDiploma=" + adicionalDiploma +
	                "} " + super.toString();
	    }
}
