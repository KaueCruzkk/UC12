package UC12.Exercicios;

public class ExercicioDesafioAula08 {
    public static void main(String[] args) {
        boolean clienteAtivo = true;
int valorCompra = 1001;
 
boolean desconto = clienteAtivo && valorCompra > 1000;
System.out.println("tem desconto?:" + desconto);
    }
}
