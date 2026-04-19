package www.com.dsouza;

public class wrapper {
    public static void main(String[] args) {
        int numero = 10;

        // primitivo para wrapper
        Integer numeroWrapper = numero;
        System.out.println(numeroWrapper);

        // wrapper para primitivo
        int numeroPrimitivo = numeroWrapper;
        System.out.println(numeroPrimitivo);
    }
}
