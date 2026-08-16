import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class InstanciadorDinamico {

    public static Object instanciar(String nomeClasse, Object... args) {
        try {
            Class<?> clazz = Class.forName(nomeClasse);

            Class<?>[] tiposArgs = new Class<?>[args.length];
            for (int i = 0; i < args.length; i++) {
                tiposArgs[i] = args[i].getClass();
            }

            Constructor<?> construtor = buscarConstrutorCompativel(clazz, tiposArgs);
            if (construtor == null) {
                throw new NoSuchMethodException("Nenhum construtor compatível foi encontrado.");
            }

            construtor.setAccessible(true);
            return construtor.newInstance(args);

        } catch (ClassNotFoundException e) {
            System.err.println("Erro: Classe não encontrada -> " + e.getMessage());
        } catch (NoSuchMethodException e) {
            System.err.println("Erro: Construtor incompatível -> " + e.getMessage());
        } catch (InstantiationException e) {
            System.err.println("Erro: A classe é abstrata ou uma interface -> " + e.getMessage());
        } catch (IllegalAccessException e) {
            System.err.println("Erro de permissão de acesso ao construtor -> " + e.getMessage());
        } catch (InvocationTargetException e) {
            System.err.println("Erro: Exceção lançada pelo construtor interno -> " + e.getCause());
        }
        return null;
    }

    private static Constructor<?> buscarConstrutorCompativel(Class<?> clazz, Class<?>[] tiposArgs) {
        for (Constructor<?> c : clazz.getDeclaredConstructors()) {
            Class<?>[] params = c.getParameterTypes();
            if (params.length == tiposArgs.length) {
                boolean compativel = true;
                for (int i = 0; i < params.length; i++) {
                    if (!ehCompativel(params[i], tiposArgs[i])) {
                        compativel = false;
                        break;
                    }
                }
                if (compativel) return c;
            }
        }
        return null;
    }

    private static boolean ehCompativel(Class<?> alvo, Class<?> origem) {
        if (alvo.isAssignableFrom(origem)) return true;
        if (alvo.isPrimitive()) {
            if (alvo == int.class && origem == Integer.class) return true;
            if (alvo == double.class && origem == Double.class) return true;
            if (alvo == boolean.class && origem == Boolean.class) return true;
            if (alvo == long.class && origem == Long.class) return true;
            if (alvo == float.class && origem == Float.class) return true;
        }
        return false;
    }
}