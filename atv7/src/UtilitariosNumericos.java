import java.util.Collection;
import java.util.Iterator;

public class UtilitariosNumericos {

    public static <T extends Number> double soma(Collection<T> numeros) {
        double total = 0;

        for (T numero : numeros) {
            total += numero.doubleValue();
        }

        return total;
    }

    public static <T extends Number> double media(Collection<T> numeros) {
        if (numeros.isEmpty()) {
            throw new IllegalArgumentException("A colecao nao pode estar vazia.");
        }

        return soma(numeros) / numeros.size();
    }

    public static <T extends Number & Comparable<T>> T maior(Collection<T> numeros) {
        if (numeros.isEmpty()) {
            throw new IllegalArgumentException("A colecao nao pode estar vazia.");
        }

        Iterator<T> iterator = numeros.iterator();
        T maior = iterator.next();

        while (iterator.hasNext()) {
            T atual = iterator.next();

            if (atual.compareTo(maior) > 0) {
                maior = atual;
            }
        }

        return maior;
    }

    public static double somaProdutor(Collection<? extends Number> numeros) {
        double total = 0;

        for (Number numero : numeros) {
            total += numero.doubleValue();
        }

        return total;
    }

    public static void adicionarInteiros(Collection<? super Integer> destino) {
        destino.add(100);
        destino.add(200);
        destino.add(300);
    }
}
