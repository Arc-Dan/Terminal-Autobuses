/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package mx.itson.terminalautobuses.vistas;

import javax.swing.DefaultComboBoxModel;
import mx.itson.terminalautobuses.entidades.Pasajero;
import mx.itson.terminalautobuses.enums.Ciudad;
import java.util.*; //Para utilizar Arrays.stream()
import java.util.Map;
import java.util.HashMap;
import javax.swing.DefaultListModel;


/**
 *
 * @author dag13
 */
public class AsientosView extends javax.swing.JDialog {
    private String asiento;
    private MainView mainView;
    private Ciudad terminalActual;
    private final double costoViajes = 30;

    public AsientosView(java.awt.Frame parent, boolean modal) {
        //super(parent, modal);
        //initComponents();
    }
    
    public AsientosView(java.awt.Frame parent, boolean modal, String asiento, Ciudad terminalActual) {
        super(parent, modal);
        this.mainView = (MainView) parent;
        this.asiento = asiento;
        this.terminalActual = terminalActual;
        initComponents();
        
        llenarComboBox();
        llenarListaPrecios();
        this.setTitle("Asiento: " + asiento);
        lblAsiento.setText(asiento);
    }
    
    public void llenarComboBox(){
        //Se declara modelo de tipo String (CONVERTIR NUEVAMENTE A TIPO CIUDAD!)
        DefaultComboBoxModel<String> datosComboBox = new DefaultComboBoxModel<>();
        Map<Integer, Ciudad> mapaCiudadesCB = new HashMap<>();

        //Se limpia el combobox:
        cbDestino.removeAllItems();
        
        //Se declara variable para las llaves del diccionario
        Integer llave = 1;

        //Se declara variable: "llaveTerminalActual", cuyo valor es mayor al tamaño de ellementos en Ciudad
        Integer llaveTerminalActual = Ciudad.values().length + 1;
        
        //Se iteran los elementos del enumerador Ciudad
        for(Ciudad c : Ciudad.values()){
            
            //Se ingresan las llaves y las ciudades al diccionario
            mapaCiudadesCB.put(llave, c);
            llave ++;
            
            //Condicional para saber si el valor de iteración actual es la terminal actual
            if(mapaCiudadesCB.getOrDefault(llave, c) == mapaCiudadesCB.getOrDefault(llave, terminalActual)){
                //Se guarda la llave de la ciudad de la terminal actual
                llaveTerminalActual = llave;
            }
            //Se ingresan las siguientes terminales al modelo
            else if(llave > llaveTerminalActual){
                datosComboBox.addElement(c.toString());
            }
        }
        
        //Se agrega el modelo al combobox:
        cbDestino.setModel(datosComboBox);
    }
    
    private void llenarListaPrecios(){
        //Se declara modelo de lista de tipo String
        DefaultListModel<String> datosLista = new DefaultListModel<>();
        Map<Integer, Ciudad> mapaCiudadesLst = new HashMap<>();
        
        //Se declara variable double para los precios a mostrar
        double precio = 0;

        //Se limpia la lista:
        lstPrecios.removeAll();
        
        //Se declara variable para las llaves del diccionario
        Integer llave = 1;

        //Se declara variable: "llaveTerminalActual", cuyo valor es mayor al tamaño de ellementos en Ciudad
        Integer llaveTerminalActual = Ciudad.values().length + 1;
        
        //Se iteran los elementos del enumerador Ciudad
        for(Ciudad c : Ciudad.values()){
            
            //Se ingresan las llaves y las ciudades al diccionario
            mapaCiudadesLst.put(llave, c);
            llave ++;
            
            //Condicional para saber si el valor de iteración actual es la terminal actual
            if(mapaCiudadesLst.getOrDefault(llave, c) == mapaCiudadesLst.getOrDefault(llave, terminalActual)){
                //Se guarda la llave de la ciudad de la terminal actual
                llaveTerminalActual = llave;
            }
            //Se ingresan las siguientes terminales al modelo
            else if(llave > llaveTerminalActual){
                precio += costoViajes;
                datosLista.addElement(c + " - $" + precio);
            }
        }
        
        //Se agrega el modelo a la lista:
        lstPrecios.setModel(datosLista);
    }
    
    private void guardarPasajero(){
        //Se obtienen los datos del pasajero para pasarlos al constructor
        String nombre = ffNombre.getText();
        
        String destinoString = (String) cbDestino.getSelectedItem();
        //Se vuelve a convertir a tipo Ciudad
        Ciudad destino = Arrays.stream(Ciudad.values()).filter(c -> c.toString().equals(destinoString)).findFirst().orElse(null);
        if(destino == null){
            return;
        }
        //Se crea instancia de Pasajero y se pasan valores correspondientes al constructor
        Pasajero p = new Pasajero(nombre, asiento, terminalActual, destino, calcularMonto(destino));
        mainView.agregarPasajero(p);
    }
    
    private double calcularMonto(Ciudad terminalSeleccionada){
        Map<Integer, Ciudad> mapaCiudadesCB = new HashMap<>();
        double monto = 0;
        //Se declara variable para las llaves del diccionario
        Integer llave = 1;
        
        //Se declara variable: "llaveTerminalActual", cuyo valor es mayor al tamaño de ellementos en Ciudad
        Integer llaveTerminalActual = Ciudad.values().length + 1;
        
        //Se iteran los elementos del enumerador Ciudad
        for(Ciudad c : Ciudad.values()){
            
            //Se ingresan las llaves y las ciudades al diccionario
            mapaCiudadesCB.put(llave, c);
            llave ++;
            
            //Condicional para saber si el valor de iteración actual es la terminal seleccionada
            if(mapaCiudadesCB.getOrDefault(llave, c) == mapaCiudadesCB.getOrDefault(llave, terminalActual)){
                //Se guarda la llave de la ciudad de la terminal actual
                llaveTerminalActual = llave;
            }
            //Se suma el precio para las siguientes terminales
            else if(llave > llaveTerminalActual){
                monto += costoViajes;
                System.out.println(monto + "");
            }
            
            if(c == terminalSeleccionada){ break;}
        }
        
        return monto;
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        ffNombre = new javax.swing.JFormattedTextField();
        jLabel2 = new javax.swing.JLabel();
        cbDestino = new javax.swing.JComboBox<>();
        btnAceptar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        lblAsiento = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        lstPrecios = new javax.swing.JList<>();
        lblAsiento1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setForeground(new java.awt.Color(0, 0, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Nombre:");

        ffNombre.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Destino:");

        cbDestino.setBackground(new java.awt.Color(255, 255, 255));
        cbDestino.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnAceptar.setBackground(new java.awt.Color(204, 255, 255));
        btnAceptar.setForeground(new java.awt.Color(0, 0, 0));
        btnAceptar.setText("Aceptar");
        btnAceptar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAceptarActionPerformed(evt);
            }
        });

        btnCancelar.setBackground(new java.awt.Color(204, 255, 255));
        btnCancelar.setForeground(new java.awt.Color(0, 0, 0));
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        lblAsiento.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lblAsiento.setForeground(new java.awt.Color(0, 0, 0));
        lblAsiento.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        lstPrecios.setBackground(new java.awt.Color(204, 204, 204));
        lstPrecios.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Precios de Viaje", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 1, 10), new java.awt.Color(0, 0, 0))); // NOI18N
        lstPrecios.setForeground(new java.awt.Color(0, 0, 0));
        lstPrecios.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(lstPrecios);

        lblAsiento1.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lblAsiento1.setForeground(new java.awt.Color(0, 0, 0));
        lblAsiento1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblAsiento1.setText("Asiento:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(88, 88, 88)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ffNombre)
                            .addComponent(cbDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 87, Short.MAX_VALUE)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addComponent(btnAceptar, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(61, 61, 61)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblAsiento1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAsiento, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(136, 136, 136))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAsiento, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAsiento1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(ffNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAceptar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAceptarActionPerformed
        guardarPasajero();
        this.setVisible(false);
    }//GEN-LAST:event_btnAceptarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        this.setVisible(false);
    }//GEN-LAST:event_btnCancelarActionPerformed
        //Asiento a.
        /*if(lblAsiento.equals("Asiento: 01")){
            //Cambiar color y nombre a botón
            //lblAsiento.setForeground(Color.red);
        }*/
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AsientosView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AsientosView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AsientosView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AsientosView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                AsientosView dialog = new AsientosView(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAceptar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JComboBox<String> cbDestino;
    private javax.swing.JFormattedTextField ffNombre;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblAsiento;
    private javax.swing.JLabel lblAsiento1;
    private javax.swing.JList<String> lstPrecios;
    // End of variables declaration//GEN-END:variables

}