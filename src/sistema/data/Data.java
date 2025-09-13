package sistema.data;

import sistema.logic.entities.Usuario;
import java.util.ArrayList;
import java.util.List;

public class Data {
    private List<Usuario> usuarios = new ArrayList<>();

    public Data() {
        // Datos iniciales de prueba
        usuarios.add(new Usuario("1", "Alice", "123"));
        usuarios.add(new Usuario("2", "Bob", "456"));
    }

    public Usuario findUsuario(String id) {
        return usuarios.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void addUsuario(Usuario u) {
        usuarios.add(u);
    }
}