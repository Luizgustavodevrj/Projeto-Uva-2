public class Aplicacao {
    public static void main(String[] args) {
        Aviao[] avioes = new Aviao[10];
        Navio[] navios = new Navio[10];

        for (int i = 0; i < 10; i++) {
            avioes[i] = new Aviao();
            navios[i] = new Navio();
        }

        System.out.println("\n--- Entrada de dados do avião 1 ---");
        avioes[0].entrada();

        System.out.println("\n--- Entrada de dados do navio 1 ---");
        navios[0].entrada();

        System.out.println("\n--- Resultados ---");
        avioes[0].imprimir();
        navios[0].imprimir();

        avioes[0].reajustarPreco(10);
        System.out.println("Preço do avião reajustado: " + avioes[0].getPreco());
        System.out.println("Relação passageiros/tripulantes do navio: " + navios[0].passageirosPorTripulantes());
    }


}
