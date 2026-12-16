package gui;

import javax.swing.*;
import java.awt.*;

public class OptionDialog extends JDialog {
    private JPanel panel1;
    private JTextField txtIP;
    private JTextField txtUsuario;
    private JPasswordField pfPass;
    private JPasswordField pfAdmin;
    private JButton btnOpcionesGuardar;
    private Frame owner;

    public OptionDialog(Frame owner) {
        super(owner, "opciones", true);
        this.owner = owner;
        initDialog();
    }

    private void initDialog() {
        this.setContentPane(panel1);
        this.panel1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        //puedo cerrar con la cruz pero no se borran los datos
        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        this.pack();
        this.setSize(this.getWidth() + 200, this.getHeight());
        //queremos ponerlo encima en el frame, dentro del panel1 y dentro del frame
        this.setLocationRelativeTo(owner);
    }
}
