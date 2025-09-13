package sistema.presentation;

import javax.swing.*;
import java.awt.*;

public class View extends JFrame {
    private JTextField ID;
    private JPasswordField password;
    private JButton Ingresar;
    private JLabel label;

    public View() {
        super("Login MVC");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());



        ID = new JTextField(10);
        password = new JPasswordField(10);
        Ingresar = new JButton("Ingresar");
        label = new JLabel("Mensaje: ");


        add(new JLabel("Usuario:"));
        add(ID);

        add(new JLabel("Clave:"));
        add(password);

        add(Ingresar);
        add(label);




    }


    public JTextField getIdField() { return ID; }
    public JPasswordField getPasswordField() { return password; }
    public JButton getIngresarButton() { return Ingresar; }
    public JLabel getLabel() { return label; }
}