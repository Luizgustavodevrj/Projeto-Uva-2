import java.util.InputMismatchException;
import java.util.Scanner;

public class Veiculo {
    private int capacidadeTanque;
    private int numeroPassageiros;
    private float preco;

    public Veiculo(){
        this.capacidadeTanque = 0;
        this.numeroPassageiros = 0;
        this.preco = 0f;
    }

    public Veiculo(int capacidadeTanque, int numeroPassageiros, float preco) {
        this.capacidadeTanque = capacidadeTanque;
        this.numeroPassageiros = numeroPassageiros;
        this.preco = preco;
    }

    public int getCapacidadeTanque() {
        return capacidadeTanque;
    }

    public void setCapacidadeTanque(int capacidadeTanque) {
        this.capacidadeTanque = capacidadeTanque;
    }

    public int getNumeroPassageiros() {
        return numeroPassageiros;
    }

    public void setNumeroPassageiros(int numeroPassageiros) {
        this.numeroPassageiros = numeroPassageiros;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float v) {
        this.preco = preco;
    }

    public void imprimir(){
        System.out.println(toString());
    }

    public void entrada(){
        Scanner input = new Scanner(System.in);
        try {
            System.out.print("Capacidade do tanque: ");
            capacidadeTanque = input.nextInt();

            System.out.print("Número de passageiros: ");
            numeroPassageiros = input.nextInt();

            System.out.print("Preço: ");
            preco = input.nextFloat();

        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida!use nUmeros corretos...");
            input.nextLine(); //
        }
    }

}
