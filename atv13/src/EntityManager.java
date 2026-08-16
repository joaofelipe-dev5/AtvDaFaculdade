import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class EntityManager<T> {

    private static final Map<String, Map<Object, Object>> bancoEmMemoria = new HashMap<>();

    public void save(T entity) {
        try {
            Class<?> clazz = entity.getClass();
            validarEntidade(clazz);

            String tabela = getNomeTabela(clazz);
            Object idVal = getIdValue(entity);

            System.out.println("[SQL SIMULADO] INSERT/UPDATE INTO " + tabela + " " + MapearColunas(entity));

            bancoEmMemoria.putIfAbsent(tabela, new HashMap<>());
            bancoEmMemoria.get(tabela).put(idVal, entity);
            System.out.println("[ORM] Entidade salva com sucesso!");

        } catch (Exception e) {
            System.out.println("[ERRO ORM] Falha ao salvar: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public T findById(Class<T> clazz, Object id) {
        try {
            validarEntidade(clazz);
            String tabela = getNomeTabela(clazz);

            System.out.println("[SQL SIMULADO] SELECT * FROM " + tabela + " WHERE id = " + id);

            if (bancoEmMemoria.containsKey(tabela)) {
                return (T) bancoEmMemoria.get(tabela).get(id);
            }
        } catch (Exception e) {
            System.out.println("[ERRO ORM] Falha na busca: " + e.getMessage());
        }
        return null;
    }

    public void delete(T entity) {
        try {
            Class<?> clazz = entity.getClass();
            validarEntidade(clazz);

            String tabela = getNomeTabela(clazz);
            Object idVal = getIdValue(entity);

            System.out.println("[SQL SIMULADO] DELETE FROM " + tabela + " WHERE id = " + idVal);

            if (bancoEmMemoria.containsKey(tabela)) {
                bancoEmMemoria.get(tabela).remove(idVal);
                System.out.println("[ORM] Entidade removida!");
            }
        } catch (Exception e) {
            System.out.println("[ERRO ORM] Falha ao deletar: " + e.getMessage());
        }
    }

    private void validarEntidade(Class<?> clazz) {
        if (!clazz.isAnnotationPresent(Entidade.class)) {
            throw new IllegalArgumentException("A classe " + clazz.getSimpleName() + " não possui a anotação @Entidade!");
        }
    }

    private String getNomeTabela(Class<?> clazz) {
        Entidade entidade = clazz.getAnnotation(Entidade.class);
        return entidade.tabela().isEmpty() ? clazz.getSimpleName().toLowerCase() : entidade.tabela();
    }

    private Object getIdValue(Object entity) throws IllegalAccessException {
        for (Field field : entity.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(Id.class)) {
                field.setAccessible(true);
                return field.get(entity);
            }
        }
        throw new IllegalStateException("Nenhum campo com @Id foi encontrado na entidade.");
    }

    private Map<String, Object> MapearColunas(Object entity) throws IllegalAccessException {
        Map<String, Object> colunasValores = new HashMap<>();
        for (Field field : entity.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(Coluna.class)) {
                field.setAccessible(true);
                Coluna col = field.getAnnotation(Coluna.class);
                String nomeColuna = col.nome().isEmpty() ? field.getName() : col.nome();
                colunasValores.put(nomeColuna, field.get(entity));
            }
        }
        return colunasValores;
    }
}