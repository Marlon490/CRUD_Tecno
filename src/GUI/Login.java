package GUI;

import Controllers.DB_Peticiones;
import javax.swing.*;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends javax.swing.JFrame {

    DB_Peticiones peticiones = new DB_Peticiones();

    
    private void button1ActionPerformed(ActionEvent evt) {

        String usuario = textField1.getText();
        String contrasena = new String(textField2.getPassword());

        Integer rol = peticiones.LoginUsuario(usuario, contrasena);

        if (rol != null) {

            if (rol == 1) {

                new Inicio_GUI().setVisible(true);

            } else if (rol == 2) {

            // Espacio reservado para futuras vistas de usuario
            }

        this.dispose();

    } else {

        JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");

    }
}

public static void main(String args[]) {

    java.awt.EventQueue.invokeLater(new Runnable() {

        public void run() {

            new Login().setVisible(true);

        }
    });
}
    private JLabel label1, label2, label3;
    private JTextField textField1;
    private JPasswordField textField2;
    private JButton button1;

    public Login() {
        initComponents();
    }

    private void initComponents() {

        label1 = new JLabel();
        textField1 = new JTextField();
        label2 = new JLabel();
        label3 = new JLabel();
        textField2 = new JPasswordField();
        button1 = new JButton();

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        label1.setHorizontalAlignment(SwingConstants.CENTER);
        label1.setFont(new Font("Bradley Hand ITC", Font.PLAIN, 48));
        label1.setText("Login");

        label2.setFont(new Font("Bradley Hand ITC", Font.PLAIN, 18));
        label2.setText("Usuario:");

        label3.setFont(new Font("Bradley Hand ITC", Font.PLAIN, 18));
        label3.setText("Contraseña:");

        button1.setFont(new Font("Bradley Hand ITC", Font.PLAIN, 14));
        button1.setText("Ingresar");

        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                button1ActionPerformed(evt);
            }
        });

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(label1, GroupLayout.DEFAULT_SIZE, 780, Short.MAX_VALUE))

                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)

                                .addGroup(layout.createSequentialGroup()
                                    .addGap(46, 46, 46)

                                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(label3, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(textField2, GroupLayout.PREFERRED_SIZE, 705, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(label2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(textField1, GroupLayout.PREFERRED_SIZE, 705, GroupLayout.PREFERRED_SIZE)
                                    )
                                )

                                .addGroup(layout.createSequentialGroup()
                                    .addGap(289, 289, 289)
                                    .addComponent(button1, GroupLayout.PREFERRED_SIZE, 196, GroupLayout.PREFERRED_SIZE)
                                )
                            )
                            .addGap(0, 0, Short.MAX_VALUE)
                        )
                    )
                    .addContainerGap()
                )
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(40, 40, 40)
                    .addComponent(label1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addGap(27, 27, 27)
                    .addComponent(label2, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(textField1, GroupLayout.PREFERRED_SIZE, 38, GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(label3, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                    .addComponent(textField2, GroupLayout.PREFERRED_SIZE, 38, GroupLayout.PREFERRED_SIZE)
                    .addGap(22, 22, 22)
                    .addComponent(button1, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(39, Short.MAX_VALUE)
                )
        );
        pack();
    }
        private void button1ActionPerformed(ActionEvent evt) {
    }
}