//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Exercicio exercicio = new Exercicio();
        exercicio.nomeExer = "Levantamento de peso";
        exercicio.carga = 20;
        exercicio.qtdSerie = 10;
        exercicio.repeticao = 3;

        Treino treino = new Treino();
        treino.nomeTreino = "Treino de superior";
        treino.codigoId = 001;
        treino.exercicios.add(exercicio);
        treino.objetivo ="hipertrofia";

        Aluno aluno = new Aluno();
        aluno.nome = "Kenny";
        aluno.cpf = "491.023.188-90";
        aluno.matricula = 123456;
        aluno.treino = treino;

        Plano plano = new Plano();
        plano.nome_plano = "Básico";
        plano.aluno.add(aluno);
        plano.duracao = 12;
        plano.mensalidade = 130.00;

        System.out.println(aluno.treino.exercicios.get(0).nomeExer);
        System.out.println(plano.aluno.get(0).nome);
        System.out.println(treino.objetivo);
        System.out.println(exercicio.nomeExer);
    }
}