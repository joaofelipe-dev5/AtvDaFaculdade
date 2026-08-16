package repository;

import model.Identificavel;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Repositorio<T extends Identificavel> {
    private final List<T> itens = new ArrayList<>();

    public boolean adicionar(T item) {
        if (existe(item.getId())) {
            return false;
        }

        return itens.add(item);
    }

    public Optional<T> buscarPorId(int id) {
        for (T item : itens) {
            if (item.getId() == id) {
                return Optional.of(item);
            }
        }

        return Optional.empty();
    }

    public boolean removerPorId(int id) {
        Optional<T> itemEncontrado = buscarPorId(id);

        if (itemEncontrado.isPresent()) {
            return itens.remove(itemEncontrado.get());
        }

        return false;
    }

    public List<T> listar() {
        return new ArrayList<>(itens);
    }

    public boolean existe(int id) {
        return buscarPorId(id).isPresent();
    }
}
