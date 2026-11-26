public class Colaborador {

    private int matricula;
    private String nome;
    private double salarioBase;

    public Colaborador(int matricula, String nome, double salarioBase) {
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public double calcularSalarioFinal() {
        return salarioBase;
    }

    public String getTipo() {
        return "Padrão";
    }

    public double calcularBeneficio() {
        return 0;
    }
}