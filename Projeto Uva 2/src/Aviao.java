import java.util.Scanner;

public class Aviao extends Veiculo {
    private String prefixo;
    private String dataRevisao;

    public Aviao() {
        super();
        this.prefixo = "";
        this.dataRevisao = "";
    }

    public Aviao(String prefixo, int capacidadeTanque, int numeroPassageiros, float preco, String dataRevisao) {
        super(capacidadeTanque, numeroPassageiros, preco);
        this.prefixo = prefixo;
        this.dataRevisao = dataRevisao;
    }

    public String getPrefixo() {
        return prefixo;
    }

    public void setPrefixo(String prefixo) {
        this.prefixo = prefixo;
    }

    public String getDataRevisao() {
        return dataRevisao;
    }

    public void setDataRevisao(String dataRevisao) {
        this.dataRevisao = dataRevisao;
    }



    @Override
    public void imprimir() {
        System.out.println("======== Avião ===========");
        System.out.println("Prefixo: " + prefixo);
        System.out.println("Data de revisão: " + dataRevisao);
    }

    @Override
    public void entrada() {
        super.entrada();
        Scanner input = new Scanner(System.in);
        System.out.print("Prefixo: ");
        prefixo = input.nextLine();
        System.out.print("Data de revisão: ");
        dataRevisao = input.nextLine();
    }

    public void reajustarPreco(float percentual) {
        setPreco(getPreco() * percentual / 100f);
    }
}
