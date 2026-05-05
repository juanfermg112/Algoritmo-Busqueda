import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel panel;
    private JTabbedPane tabbedPane1;
    private JSpinner spiTrack;
    private JTextField txtPeso;
    private JComboBox cboOrigen;
    private JComboBox cboDestino;
    private JTextField txtDestinatario;
    private JButton btnRegistrar;
    private JTextField txtTrack;
    private JButton btnBuscar;
    private JButton btnMotrar;
    private JTextArea txtListar;
    private Agencia agenciaNorte = new Agencia();


    public Ventana() {
        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int num = Integer.parseInt(spiTrack.getValue().toString());
                float peso = Float.parseFloat(txtPeso.getText());
                String origen = cboOrigen.getSelectedItem().toString();
                String destino = cboDestino.getSelectedItem().toString();
                String destinatario = txtDestinatario.getText();
                Paquete p = new Paquete(num,peso,origen,destino, destinatario);
                if (agenciaNorte.agregar(p)==true)
                    JOptionPane.showMessageDialog(null,"Paquete registrado correctamente");
                else
                    JOptionPane.showMessageDialog(null,"Revise el numero de track");
            }
        });
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int numero = Integer.parseInt(txtTrack.getText());
                int index = agenciaNorte.buscarBinario(numero);
                if (index!= -1){
                    try {
                        txtListar.setText(agenciaNorte.getValor(index).toString());
                    } catch (Exception ex){
                        JOptionPane.showMessageDialog(null, ex.getMessage());
                    }
                } else{
                    txtListar.setText("");
                    JOptionPane.showMessageDialog(null, "No existe el numero de track");
                }
            }
        });
        btnMotrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtListar.setText(agenciaNorte.listar());
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
