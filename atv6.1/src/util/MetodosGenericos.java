package util;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public class MetodosGenericos {
    private MetodosGenericos() {
    }

    public static <T> void imprimirColecao(Collection<T> elementos) {
        for (T elemento : elementos) {
            System.out.println(elemento);
        }
    }

    public static <T> Optional<T> obterPrimeiro(List<T> elementos) {
        if (elementos.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(elementos.get(0));
    }

    public static <T> int contarElementos(Collection<T> elementos) {
        return elementos.size();
    }
}
