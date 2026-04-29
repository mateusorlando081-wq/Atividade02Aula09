// Nome: Mateus Augusto de Mello Orlandi
// RA: 1252211623445

public class App {

    public static int somarArray(int[] numeros) {
        int soma = 0;

        for (int i = 0; i < numeros.length; i++) {
            soma = soma + numeros[i];
        }

        return soma;
    }

    public static void main(String[] args) {

        int[] valores = {1, 2, 3, 4, 5};

        int resultado = somarArray(valores);

        System.out.println("Soma: " + resultado);
    }
}