package Exerc1;

public class Exerc1Notas {
	
	private double n1, n2, n3;
	
	public Exerc1Notas(double n1, double n2, double n3) {
		this.n1 = n1;
		this.n2 = n2;
		this.n3 = n3;
	}
	
	public Exerc1Notas() {
		 this(0.0, 0.0, 0.0);
	}

	public double getN1() {
		return n1;
	}

	public void setN1(double n1) {
		this.n1 = n1;
	}

	public double getN2() {
		return n2;
	}

	public void setN3(double n2) {
		this.n2 = n2;
	}

	public double getN3() {
		return n3;
	}

	public void setN2(double n3) {
		this.n3 = n3;
	}
	
	 public double getMedia() {
	        return (n1 + n2 + n3) / 3;
	    }

}
