public class ColaboradorProducao extends Colaborador {

    private int quantidadePecas;
    private double valorPorPeca;

    public ColaboradorProducao(int matricula, String nome, double salarioBase, int quantidadePecas, double valorPorPeca) {

        super(matricula, nome, salarioBase);

        this.quantidadePecas = quantidadePecas;
        this.valorPorPeca = valorPorPeca;
    }

    public double calcularProdutividade() {

        return quantidadePecas * valorPorPeca;
    }

    @Override
    public double calcularBeneficio() {

        return calcularProdutividade();
    }

    @Override
    public double calcularSalarioFinal() {

        return getSalarioBase() + calcularProdutividade();
    }

    @Override
    public String getTipo() {

        return "Produção";
    }
}