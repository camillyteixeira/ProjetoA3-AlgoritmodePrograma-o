public class ColaboradorComissionado extends Colaborador {

    private double valorVendas;
    private double percentualComissao;

    public ColaboradorComissionado(int matricula, String nome, double salarioBase, double valorVendas, double percentualComissao) {

        super(matricula, nome, salarioBase);

        this.valorVendas = valorVendas;
        this.percentualComissao = percentualComissao;
    }

    public double calcularComissao() {

        return valorVendas * percentualComissao / 100;
    }

    @Override
    public double calcularBeneficio() {

        return calcularComissao();
    }

    @Override
    public double calcularSalarioFinal() {

        return getSalarioBase() + calcularComissao();
    }

    @Override
    public String getTipo() {

        return "Comissionado";
    }
}