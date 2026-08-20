import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class Container {

    public static <T> T resolver(Class<T> tipo) {
        if (tipo.isInterface() || Modifier.isAbstract(tipo.getModifiers())) {
            throw new RuntimeException("Dependencia nao encontrada: " + tipo.getName()
                    + " e uma interface/classe abstrata sem implementacao.");
        }

        T instancia = instanciar(tipo);

        for (Field campo : tipo.getDeclaredFields()) {
            if (campo.isAnnotationPresent(Inject.class)) {
                campo.setAccessible(true);
                try {
                    campo.set(instancia, resolver(campo.getType()));
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Falha ao injetar o campo " + campo.getName(), e);
                }
            }
        }
        return instancia;
    }

    private static <T> T instanciar(Class<T> tipo) {
        Constructor<?> construtor = tipo.getDeclaredConstructors()[0];
        for (Constructor<?> candidato : tipo.getDeclaredConstructors()) {
            if (candidato.getParameterCount() > construtor.getParameterCount()) {
                construtor = candidato;
            }
        }

        Class<?>[] tiposParametros = construtor.getParameterTypes();
        Object[] argumentos = new Object[tiposParametros.length];
        for (int i = 0; i < argumentos.length; i++) {
            argumentos[i] = resolver(tiposParametros[i]);
        }

        try {
            construtor.setAccessible(true);
            return tipo.cast(construtor.newInstance(argumentos));
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Nao foi possivel instanciar " + tipo.getName(), e);
        }
    }
}
