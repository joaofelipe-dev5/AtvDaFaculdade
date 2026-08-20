import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;

public class InspetorDeClasses {

    public static void inspecionar(String nomeClasse) {
        try {
            Class<?> clazz = Class.forName(nomeClasse);

            System.out.println("Classe: " + clazz.getName());
            System.out.println("Modificadores: " + Modifier.toString(clazz.getModifiers()));

            System.out.println("\nAtributos:");
            for (Field campo : clazz.getDeclaredFields()) {
                String visibilidade = Modifier.isPrivate(campo.getModifiers()) ? "privado" : "nao-privado";
                System.out.println("  " + Modifier.toString(campo.getModifiers()) + " "
                        + campo.getType().getSimpleName() + " " + campo.getName()
                        + " (" + visibilidade + ")");
            }

            System.out.println("\nConstrutores:");
            for (Constructor<?> construtor : clazz.getDeclaredConstructors()) {
                System.out.println("  " + Modifier.toString(construtor.getModifiers()) + " "
                        + clazz.getSimpleName()
                        + "(" + tiposParametros(construtor.getParameters()) + ")");
            }

            System.out.println("\nMetodos declarados na propria classe:");
            for (Method metodo : clazz.getDeclaredMethods()) {
                imprimirMetodo(metodo);
            }

            System.out.println("\nMetodos publicos (incluindo herdados):");
            for (Method metodo : clazz.getMethods()) {
                imprimirMetodo(metodo);
            }

        } catch (ClassNotFoundException e) {
            System.err.println("Classe nao encontrada: " + e.getMessage());
        }
    }

    private static void imprimirMetodo(Method metodo) {
        System.out.println("  " + Modifier.toString(metodo.getModifiers()) + " "
                + metodo.getReturnType().getSimpleName() + " " + metodo.getName()
                + "(" + tiposParametros(metodo.getParameters()) + ")");
    }

    private static String tiposParametros(Parameter[] parametros) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parametros.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(parametros[i].getType().getSimpleName());
        }
        return sb.toString();
    }
}
