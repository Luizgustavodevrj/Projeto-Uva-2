import java.util.Scanner;

public class Navio extends Veiculo{
    private String nome;
    private int numeroTripulantes;
    private String dataLancamento;

    public Navio() {
        super();
        this.nome = "";
        this.numeroTripulantes = 0;
        this.dataLancamento = "";
    }

    public Navio(String nome) {
        this(); this.nome = nome;
    }

    public Navio(String nome, int numeroTripulantes) {
        this();
        this.nome = nome;
        this.numeroTripulantes = numeroTripulantes;
    }
    public Navio(String nome, int numeroTripulantes, String dataLancamento) {
        this(); this.nome = nome;
        this.numeroTripulantes = numeroTripulantes;
        this.dataLancamento = dataLancamento;
    }
    public Navio(String nome, int capacidadeTanque, int numeroPassageiros, float preco, int numeroTripulantes, String dataLancamento) {
        super();
        this.nome = nome;
        this.numeroTripulantes = numeroTripulantes;
        this.dataLancamento = dataLancamento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNumeroTripulantes() {
        return numeroTripulantes;
    }

    public void setNumeroTripulantes(int numeroTripulantes) {
        this.numeroTripulantes = numeroTripulantes;
    }

    public String getDataLancamento() {
        return dataLancamento;
    }

    public void setDataLancamento(String dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    @Override
    public void imprimir() {
        System.out.println("============= Navio ===============");
        System.out.println("Nome: " + nome);
        System.out.println("Numero de tripulantes: " + numeroTripulantes);
        System.out.println("Data de lancamento: " + dataLancamento);
    }

    @Override
    public void entrada() {
        super.entrada();
        Scanner input = new Scanner(System.in);
        System.out.print("Nome: ");
        nome = input.nextLine();
        System.out.print("Número de tripulantes: ");
        numeroTripulantes = input.nextInt();
        input.nextLine();
        System.out.print("Data de lançamento: ");
        dataLancamento = input.nextLine();
    }

    public double passageirosPorTripulantes() {
        if (numeroTripulantes == 0) {
            return 0;
        } else{
            return (double) getNumeroPassageiros() / numeroTripulantes;
        }
    }

}
