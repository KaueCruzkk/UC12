package UC12.Exercicios;

public class Exercicio3Aula09 {
    public static void main(String[] args) {
        int compra1 = 100;

        if (compra1 <= 100) {
            System.out.println("Cliente Bronze");
        }else if (compra1 >100 && compra1 <= 500) {
            System.out.println("Cliente Prata");
        }else if (compra1 > 500 && compra1 <= 1000) {
            System.out.println("Cliente Ouro");
        }
    }
}
