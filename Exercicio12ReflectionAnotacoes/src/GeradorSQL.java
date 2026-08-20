import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Lê @Tabela na classe e @Coluna nos campos via Reflection. Campos sem @Coluna
 * são ignorados, e os demais formam dinamicamente o comando INSERT.
 */
public class GeradorSQL {
    public static String gerarInsert(Object objeto) throws IllegalAccessException {
        Class<?> classe = objeto.getClass();

        if (!classe.isAnnotationPresent(Tabela.class)) {
            throw new IllegalArgumentException("A classe deve possuir a anotacao @Tabela.");
        }

        Tabela tabela = classe.getAnnotation(Tabela.class);
        String nomeTabela = tabela.nome();
        List<String> colunas = new ArrayList<>();
        List<String> valores = new ArrayList<>();

        for (Field campo : classe.getDeclaredFields()) {
            if (!campo.isAnnotationPresent(Coluna.class)) {
                continue;
            }

            Coluna coluna = campo.getAnnotation(Coluna.class);
            campo.setAccessible(true);

            colunas.add(coluna.nome());
            valores.add(formatarValor(campo.get(objeto)));
        }

        if (colunas.isEmpty()) {
            throw new IllegalArgumentException("Nao existe nenhum campo com @Coluna.");
        }

        return "INSERT INTO " + nomeTabela
                + " (" + String.join(", ", colunas) + ")"
                + " VALUES (" + String.join(", ", valores) + ");";
    }

    private static String formatarValor(Object valor) {
        if (valor == null) {
            return "NULL";
        }

        if (valor instanceof String) {
            return "'" + valor.toString().replace("'", "''") + "'";
        }

        if (valor instanceof Integer || valor instanceof Double
                || valor instanceof Long || valor instanceof Float
                || valor instanceof Boolean) {
            return valor.toString();
        }

        throw new IllegalArgumentException("Tipo nao suportado: " + valor.getClass());
    }

    /* Segurança: a String gerada serve somente à demonstração. Em um sistema
       real, não se deve executar SQL concatenado, pois dados maliciosos podem
       provocar SQL Injection. A evolução é gerar placeholders (?, ?, ...) e
       passar os valores com PreparedStatement (setString, setInt etc.). */
}
