package Exerc1;

import java.util.Scanner;
import java.util.ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Exerc1ControleGeral {
    private ArrayList<Exerc1Aluno> listaAlunos;
    private ArrayList<Exerc1Curso> listaCursos;
    private ArrayList<Exerc1CursoEspecializacao> listaCursosEspecializacao;
    private ArrayList<Exerc1CursoMestrado> listaCursosMestrado;

    public Exerc1ControleGeral() {
        this.listaAlunos = new ArrayList<>();
        this.listaCursos = new ArrayList<>();
        this.listaCursosEspecializacao = new ArrayList<>();
        this.listaCursosMestrado = new ArrayList<>();
    }

    public void lerAlunos() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quantos alunos deseja cadastrar? (mínimo 2)");
        int qtd = scanner.nextInt();
        scanner.nextLine(); 

        for (int i = 0; i < qtd; i++) {
            System.out.println("Cadastro do aluno " + (i + 1));

            System.out.print("Código: ");
            int cod = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Idade: ");
            int idade = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("CPF (11 dígitos): ");
            String cpf = scanner.nextLine();
            while (cpf.length() != 11 || !cpf.matches("\\d+")) {
                System.out.print("CPF inválido. Digite novamente (11 dígitos): ");
                cpf = scanner.nextLine();
            }

            System.out.print("Endereço: ");
            String endereco = scanner.nextLine();

            System.out.print("Sexo (true=Masculino, false=Feminino): ");
            boolean sexo = scanner.nextBoolean();
            scanner.nextLine();

            System.out.print("Nota 1: ");
            double n1 = scanner.nextDouble();
            while (n1 < 0 || n1 > 10) {
                System.out.print("Nota inválida. Digite entre 0 e 10: ");
                n1 = scanner.nextDouble();
            }

            System.out.print("Nota 2: ");
            double n2 = scanner.nextDouble();
            while (n2 < 0 || n2 > 10) {
                System.out.print("Nota inválida. Digite entre 0 e 10: ");
                n2 = scanner.nextDouble();
            }

            System.out.print("Nota 3: ");
            double n3 = scanner.nextDouble();
            while (n3 < 0 || n3 > 10) {
                System.out.print("Nota inválida. Digite entre 0 e 10: ");
                n3 = scanner.nextDouble();
            }
            scanner.nextLine();

            Exerc1Notas notas = new Exerc1Notas(n1, n2, n3);
            Exerc1Aluno aluno = new Exerc1Aluno(cod, idade, nome, cpf, endereco, sexo, notas);
            listaAlunos.add(aluno);
        }
    }

    public void lerCursos() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quantos cursos gerais deseja cadastrar? (mínimo 2)");
        int qtd = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < qtd; i++) {
            System.out.println("Cadastro do curso geral " + (i + 1));

            System.out.print("Código: ");
            int cod = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Carga Horária (maior que zero): ");
            int ch = scanner.nextInt();
            while (ch <= 0) {
                System.out.print("Carga horária deve ser maior que zero. Digite novamente: ");
                ch = scanner.nextInt();
            }
            scanner.nextLine();

            System.out.print("Sala: ");
            int sala = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Nome do curso: ");
            String nome = scanner.nextLine();

            System.out.print("Nome do professor: ");
            String nomeProfessor = scanner.nextLine();

            System.out.print("Valor do curso (maior que zero): ");
            double valor = scanner.nextDouble();
            while (valor <= 0) {
                System.out.print("Valor deve ser maior que zero. Digite novamente: ");
                valor = scanner.nextDouble();
            }
            scanner.nextLine();

            ArrayList<Exerc1Aluno> alunos = new ArrayList<>();
            
            Exerc1Curso curso = new Exerc1Curso(cod, ch, sala, nome, nomeProfessor, valor, alunos);
            listaCursos.add(curso);
        }
    }

    public void lerCursosEspecializacao() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quantos cursos de especialização deseja cadastrar? (mínimo 2)");
        int qtd = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < qtd; i++) {
            System.out.println("Cadastro do curso de especialização " + (i + 1));

            System.out.print("Código: ");
            int cod = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Carga Horária (maior que zero): ");
            int ch = scanner.nextInt();
            while (ch <= 0) {
                System.out.print("Carga horária deve ser maior que zero. Digite novamente: ");
                ch = scanner.nextInt();
            }
            scanner.nextLine();

            System.out.print("Sala: ");
            int sala = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Nome do curso: ");
            String nome = scanner.nextLine();

            System.out.print("Nome do professor: ");
            String nomeProfessor = scanner.nextLine();

            System.out.print("Valor do curso (maior que zero): ");
            double valor = scanner.nextDouble();
            while (valor <= 0) {
                System.out.print("Valor deve ser maior que zero. Digite novamente: ");
                valor = scanner.nextDouble();
            }
            scanner.nextLine();

            System.out.print("É Lato Sensu? (true/false): ");
            boolean latoSensu = scanner.nextBoolean();
            scanner.nextLine();

            ArrayList<Exerc1Aluno> alunos = new ArrayList<>();

            Exerc1CursoEspecializacao curso = new Exerc1CursoEspecializacao(cod, ch, sala, nome, nomeProfessor, valor, alunos, latoSensu);
            listaCursosEspecializacao.add(curso);
        }
    }

    public void lerCursosMestrado() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Quantos cursos de mestrado deseja cadastrar? (mínimo 2)");
        int qtd = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < qtd; i++) {
            System.out.println("Cadastro do curso de mestrado " + (i + 1));

            System.out.print("Código: ");
            int cod = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Carga Horária (maior que zero): ");
            int ch = scanner.nextInt();
            while (ch <= 0) {
                System.out.print("Carga horária deve ser maior que zero. Digite novamente: ");
                ch = scanner.nextInt();
            }
            scanner.nextLine();

            System.out.print("Sala: ");
            int sala = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Nome do curso: ");
            String nome = scanner.nextLine();

            System.out.print("Nome do professor: ");
            String nomeProfessor = scanner.nextLine();

            System.out.print("Valor do curso (maior que zero): ");
            double valor = scanner.nextDouble();
            while (valor <= 0) {
                System.out.print("Valor deve ser maior que zero. Digite novamente: ");
                valor = scanner.nextDouble();
            }
            scanner.nextLine();

            System.out.print("É Stricto Sensu? (true/false): ");
            boolean strictoSensu = scanner.nextBoolean();
            scanner.nextLine();

            ArrayList<Exerc1Aluno> alunos = new ArrayList<>();

            Exerc1CursoMestrado curso = new Exerc1CursoMestrado(cod, ch, sala, nome, nomeProfessor, valor, alunos, strictoSensu);
            listaCursosMestrado.add(curso);
        }
    }

    public void mostrarDados() {
        System.out.println("\n=== DADOS CADASTRADOS ===\n");

        System.out.println("ALUNOS:");
        for (Exerc1Aluno aluno : listaAlunos) {
            System.out.println(aluno);
        }

        System.out.println("\nCURSOS GERAIS:");
        for (Exerc1Curso curso : listaCursos) {
            System.out.println(curso);
        }

        System.out.println("\nCURSOS DE ESPECIALIZAÇÃO:");
        for (Exerc1CursoEspecializacao curso : listaCursosEspecializacao) {
            System.out.println(curso);
        }

        System.out.println("\nCURSOS DE MESTRADO:");
        for (Exerc1CursoMestrado curso : listaCursosMestrado) {
            System.out.println(curso);
        }
    }

    public void verificarNomeCurso(String nomeBuscado) {
        boolean encontrado = false;

        for (Exerc1Curso curso : listaCursos) {
            if (curso.getNome().equalsIgnoreCase(nomeBuscado)) {
                System.out.println("O nome '" + nomeBuscado + "' pertence a um Curso Geral.");
                System.out.println(curso);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            for (Exerc1CursoEspecializacao curso : listaCursosEspecializacao) {
                if (curso.getNome().equalsIgnoreCase(nomeBuscado)) {
                    System.out.println("O nome '" + nomeBuscado + "' pertence a um Curso de Especialização.");
                    System.out.println(curso);
                    encontrado = true;
                    break;
                }
            }
        }

        if (!encontrado) {
            for (Exerc1CursoMestrado curso : listaCursosMestrado) {
                if (curso.getNome().equalsIgnoreCase(nomeBuscado)) {
                    System.out.println("O nome '" + nomeBuscado + "' pertence a um Curso de Mestrado.");
                    System.out.println(curso);
                    encontrado = true;
                    break;
                }
            }
        }

        if (!encontrado) {
            System.out.println("Nenhum curso encontrado com o nome '" + nomeBuscado + "'.");
        }
    }

    public static void main(String[] args) {
    	Exerc1ControleGeral controle = new Exerc1ControleGeral();

        controle.lerAlunos();
        controle.lerCursos();
        controle.lerCursosEspecializacao();
        controle.lerCursosMestrado();

        controle.mostrarDados();

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nDigite o nome de um curso para verificar: ");
        String nomeBuscado = scanner.nextLine();
        controle.verificarNomeCurso(nomeBuscado);

        scanner.close();
    }
}
