package sistema.presentation;

import sistema.logic.Service;
import sistema.logic.entities.Usuario;

public class Controller {
    private Model model;
    private View view;
    private Service service;

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;
        this.service = Service.instance();

        // Acción del botón ingresar
        this.view.getIngresarButton().addActionListener(e -> {
            String id = view.getIdField().getText();
            String clave = new String(view.getPasswordField().getPassword());
            try {
                login(id, clave);
            } catch (Exception ex) {
                model.setMensaje("Error: " + ex.getMessage());
            }
        });

        // Escuchar cambios en el modelo
        this.model.addPropertyChangeListener(evt -> {
            if ("mensaje".equals(evt.getPropertyName())) {
                String nuevo = (String) evt.getNewValue();
                view.getLabel().setText("Mensaje: " + nuevo);
            }
        });
    }

    // Método login en el Controller
    public Usuario login(String id, String clave) throws Exception {
        Usuario u = service.login(id, clave); // Llama al Service
        model.setMensaje("Bienvenido " + u.getNombre());
        return u;
    }
}