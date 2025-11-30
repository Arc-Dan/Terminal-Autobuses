/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package mx.itson.terminalautobuses.vistas;

//import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import mx.itson.terminalautobuses.entidades.Pasajero;
import mx.itson.terminalautobuses.enums.Ciudad;

/**
 *
 * @author dag13
 */
public class MainView extends javax.swing.JFrame {
    
    private Ciudad terminalActual = Ciudad.NAVOJOA;
    
    //Se declara la lista de pasajeros de tipo Pasajero
    private ArrayList<Pasajero> listaPasajeros = new ArrayList<>();
    
    //Se declara el historial de los pasajeros que han bajado
    private ArrayList<Pasajero> historialPasajeros = new ArrayList<>();
    
    //Se declara el diccionario de asientos
    private Map<String, JButton> mapaAsientos = new HashMap<>();
    
    //Se declara variable para el monto acumulado
    private double montoAcumulado = 0;
    
    /**
     * Creates new form MainView
     */
    public MainView() {
        this.setTitle("Autobús");
        initComponents();
        //Se esconde el botón de Precio total:
        btnPrecioTotal.setVisible(false);
        //Se actualiza la tabla
        llenarTabla();
        //Iniciar mapa de asientos:
        iniciarMapaAsientos();
        //Se actualizan los botones según su estado:
        actualizarAsientos();
        //Se coloca la ciudad actual en el label
        actualizarCiudadActual();
        
        jMenuBar1.setVisible(false);
    }
    
    private void actualizarCiudadActual(){
        lblCiudadActual.setText(terminalActual+"");
    }
    
    public void agregarPasajero(Pasajero p){
        listaPasajeros.add(p);
        llenarTabla();
        actualizarAsientos();
        //System.out.println(p);
    }
    
    private void llenarTabla(){        
        //Se crea el modelo de datos para la tabla:
        DefaultTableModel datosTabla = new DefaultTableModel();
        
        //Se limpian las columnas
        datosTabla.setColumnCount(0);
        
        //Se crean las columnas para la tabla:
        datosTabla.addColumn("Nombre");
        datosTabla.addColumn("Asiento");
        datosTabla.addColumn("Origen");
        datosTabla.addColumn("Destino");
        datosTabla.addColumn("Precio");
        
        //Iterar la lista de pasajeros
        for(Pasajero p : listaPasajeros){
            datosTabla.addRow(new Object[]{
                p.getNombre(),
                p.getAsiento(),
                p.getOrigen(),
                p.getTerminal(),
                p.getMonto()
            });
        }
        tblPasajeros.setModel(datosTabla);
    }
    
    private void iniciarMapaAsientos(){
        mapaAsientos.put("01", btnAsiento1);
        mapaAsientos.put("02", btnAsiento2);
        mapaAsientos.put("03", btnAsiento3);
        mapaAsientos.put("04", btnAsiento4);
        mapaAsientos.put("05", btnAsiento5);
        mapaAsientos.put("06", btnAsiento6);
        mapaAsientos.put("07", btnAsiento7);
        mapaAsientos.put("08", btnAsiento8);
        mapaAsientos.put("09", btnAsiento9);
        mapaAsientos.put("10", btnAsiento10);
        mapaAsientos.put("11", btnAsiento11);
        mapaAsientos.put("12", btnAsiento12);
        mapaAsientos.put("13", btnAsiento13);
        mapaAsientos.put("14", btnAsiento14);
        mapaAsientos.put("15", btnAsiento15);
        mapaAsientos.put("16", btnAsiento16);
        mapaAsientos.put("17", btnAsiento17);
        mapaAsientos.put("18", btnAsiento18);
        mapaAsientos.put("19", btnAsiento19);
        mapaAsientos.put("20", btnAsiento20);
    }
    
    private void actualizarAsientos(){
        //Se itera el mapa de asientos y se habilitan todos los botones de asientos
        for(JButton a : mapaAsientos.values()){
            a.setEnabled(true);
        }
        
        //Se deshabilitan los asientos con pasajeros:
        for(Pasajero p : listaPasajeros){
            JButton a = mapaAsientos.get(p.getAsiento());
            if(a != null){
                a.setEnabled(false);
                //a.setBackground(Color.red);
            }
        }
    }
    
    private void abrirVentanaAsiento(String num){
        AsientosView av = new AsientosView(this, true, num, terminalActual);
        
        //Para ajustar la ventana cerca del botón seleccionado:
        av.setLocationRelativeTo(this);
        
        av.setVisible(true);
    }
    
    private void avanzarAutobus(){
        switch(terminalActual){
            case(Ciudad.NAVOJOA):
                terminalActual = Ciudad.OBREGON;
                actualizarCiudadActual();
                bajarPasajeros(terminalActual); break;
            case(Ciudad.OBREGON):
                terminalActual = Ciudad.EMPALME;
                actualizarCiudadActual();
                bajarPasajeros(terminalActual); break;
            case(Ciudad.EMPALME):
                terminalActual = Ciudad.GUAYMAS;
                actualizarCiudadActual();
                bajarPasajeros(terminalActual); break;
            case(Ciudad.GUAYMAS):
                terminalActual = Ciudad.HERMOSILLO;
                actualizarCiudadActual();
                bajarPasajeros(terminalActual); break;
            case(Ciudad.HERMOSILLO):
                terminalActual = Ciudad.SANTA_ANA;
                actualizarCiudadActual();
                bajarPasajeros(terminalActual); break;
            case(Ciudad.SANTA_ANA):
                terminalActual = Ciudad.MAGDALENA;
                actualizarCiudadActual();
                bajarPasajeros(terminalActual); break;
            case(Ciudad.MAGDALENA):
                terminalActual = Ciudad.IMURIS;
                actualizarCiudadActual();
                bajarPasajeros(terminalActual); break;
            case(Ciudad.IMURIS):
                terminalActual = Ciudad.NOGALES;
                actualizarCiudadActual();
                bajarPasajeros(terminalActual);
                deshabilitarBotones(); break;
        }
    }
    
    private void deshabilitarBotones(){
        btnSiguienteEstacion.setVisible(false);
        btnPrecioTotal.setVisible(true);
        for(JButton a : mapaAsientos.values()){
            a.setEnabled(false);
        }
    }
    
    private void bajarPasajeros(Ciudad destino) {
        /*
        for(Pasajero p : listaPasajeros){
            if(p.getTerminal() == destino){
                desocuparAsiento(p.getAsiento());
                listaPasajeros.remove(p);   //Genera error: ConcurrentModificationException
                System.out.println("Pasajero: " + p.getNombre() + " se bajó en " + destino);
            }
        }
        */
        //Se utiliza: "Iterator" para evitar ConcurrentModificationException
        Iterator<Pasajero> it = listaPasajeros.iterator();
        //Contador para el número de pasajeros que se bajarán
        int n = 0;
        while (it.hasNext()) {
            Pasajero p = it.next();
            if (p.getTerminal() == destino) {
                
                //Se añade el pasajero que bajará a la lista del historial
                historialPasajeros.add(p);
                
                //Sumar al monto acumulado:
                this.montoAcumulado += p.getMonto();
                
                //Se desocupa el asiento asiento
                desocuparAsiento(p.getAsiento());
                it.remove();
                n++;
            }
            llenarTabla();
        }
        //Mensajes de cantidad de pasajeros que se bajaron:
        if(n == 1) JOptionPane.showMessageDialog(this,"Un pasajero se ha bajado en " + destino);
        else if(n > 1) JOptionPane.showMessageDialog(this,"Se han bajado " + n + " pasajeros en " + destino);
    }
    
    private void desocuparAsiento(String numAsiento){
        JButton a = mapaAsientos.get(numAsiento);
        if(a != null){
            a.setEnabled(true);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPasajeros = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        btnSiguienteEstacion = new javax.swing.JButton();
        btnPrecioTotal = new javax.swing.JButton();
        lblCiudadActual = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnAsiento1 = new javax.swing.JButton();
        btnAsiento2 = new javax.swing.JButton();
        btnAsiento3 = new javax.swing.JButton();
        btnAsiento4 = new javax.swing.JButton();
        btnAsiento5 = new javax.swing.JButton();
        btnAsiento6 = new javax.swing.JButton();
        btnAsiento7 = new javax.swing.JButton();
        btnAsiento8 = new javax.swing.JButton();
        btnAsiento9 = new javax.swing.JButton();
        btnAsiento10 = new javax.swing.JButton();
        btnAsiento11 = new javax.swing.JButton();
        btnAsiento12 = new javax.swing.JButton();
        btnAsiento13 = new javax.swing.JButton();
        btnAsiento14 = new javax.swing.JButton();
        btnAsiento15 = new javax.swing.JButton();
        btnAsiento16 = new javax.swing.JButton();
        btnAsiento17 = new javax.swing.JButton();
        btnAsiento18 = new javax.swing.JButton();
        btnAsiento19 = new javax.swing.JButton();
        btnAsiento20 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        tblPasajeros.setBackground(new java.awt.Color(255, 255, 255));
        tblPasajeros.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        tblPasajeros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Pasajero", "Origen", "Destino", "Precio"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblPasajeros);

        jPanel2.setBackground(new java.awt.Color(0, 153, 204));

        btnSiguienteEstacion.setBackground(new java.awt.Color(204, 204, 204));
        btnSiguienteEstacion.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        btnSiguienteEstacion.setForeground(new java.awt.Color(0, 0, 0));
        btnSiguienteEstacion.setText("Siguiente estación");
        btnSiguienteEstacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSiguienteEstacionActionPerformed(evt);
            }
        });

        btnPrecioTotal.setBackground(new java.awt.Color(204, 255, 204));
        btnPrecioTotal.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        btnPrecioTotal.setForeground(new java.awt.Color(0, 0, 0));
        btnPrecioTotal.setText("Ganancia total");
        btnPrecioTotal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrecioTotalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnSiguienteEstacion)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnPrecioTotal)
                .addGap(141, 141, 141))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnPrecioTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSiguienteEstacion, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        lblCiudadActual.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        lblCiudadActual.setForeground(new java.awt.Color(0, 0, 0));
        lblCiudadActual.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        jPanel3.setBackground(new java.awt.Color(204, 204, 204));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Asientos", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 1, 14), new java.awt.Color(0, 0, 0))); // NOI18N
        jPanel3.setForeground(new java.awt.Color(0, 0, 0));

        btnAsiento1.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento1.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento1.setText("01");
        btnAsiento1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento1ActionPerformed(evt);
            }
        });

        btnAsiento2.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento2.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento2.setText("02");
        btnAsiento2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento2ActionPerformed(evt);
            }
        });

        btnAsiento3.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento3.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento3.setText("03");
        btnAsiento3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento3ActionPerformed(evt);
            }
        });

        btnAsiento4.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento4.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento4.setText("04");
        btnAsiento4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento4ActionPerformed(evt);
            }
        });

        btnAsiento5.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento5.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento5.setText("05");
        btnAsiento5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento5ActionPerformed(evt);
            }
        });

        btnAsiento6.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento6.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento6.setText("06");
        btnAsiento6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento6ActionPerformed(evt);
            }
        });

        btnAsiento7.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento7.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento7.setText("07");
        btnAsiento7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento7ActionPerformed(evt);
            }
        });

        btnAsiento8.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento8.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento8.setText("08");
        btnAsiento8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento8ActionPerformed(evt);
            }
        });

        btnAsiento9.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento9.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento9.setText("09");
        btnAsiento9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento9ActionPerformed(evt);
            }
        });

        btnAsiento10.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento10.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento10.setText("10");
        btnAsiento10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento10ActionPerformed(evt);
            }
        });

        btnAsiento11.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento11.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento11.setText("11");
        btnAsiento11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento11ActionPerformed(evt);
            }
        });

        btnAsiento12.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento12.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento12.setText("12");
        btnAsiento12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento12ActionPerformed(evt);
            }
        });

        btnAsiento13.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento13.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento13.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento13.setText("13");
        btnAsiento13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento13ActionPerformed(evt);
            }
        });

        btnAsiento14.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento14.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento14.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento14.setText("14");
        btnAsiento14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento14ActionPerformed(evt);
            }
        });

        btnAsiento15.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento15.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento15.setText("15");
        btnAsiento15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento15ActionPerformed(evt);
            }
        });

        btnAsiento16.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento16.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento16.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento16.setText("16");
        btnAsiento16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento16ActionPerformed(evt);
            }
        });

        btnAsiento17.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento17.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento17.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento17.setText("17");
        btnAsiento17.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento17ActionPerformed(evt);
            }
        });

        btnAsiento18.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento18.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento18.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento18.setText("18");
        btnAsiento18.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento18ActionPerformed(evt);
            }
        });

        btnAsiento19.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento19.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento19.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento19.setText("19");
        btnAsiento19.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento19ActionPerformed(evt);
            }
        });

        btnAsiento20.setBackground(new java.awt.Color(51, 255, 51));
        btnAsiento20.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAsiento20.setForeground(new java.awt.Color(0, 0, 0));
        btnAsiento20.setText("20");
        btnAsiento20.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsiento20ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnAsiento9, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAsiento10, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addComponent(btnAsiento7, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnAsiento8, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(btnAsiento5, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnAsiento6, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                    .addComponent(btnAsiento3, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(btnAsiento4, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(btnAsiento1, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(btnAsiento2, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 69, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnAsiento19, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAsiento20, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addComponent(btnAsiento17, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(btnAsiento18, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(btnAsiento15, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnAsiento16, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                    .addComponent(btnAsiento13, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(btnAsiento14, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(btnAsiento11, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(btnAsiento12, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addGap(25, 25, 25))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAsiento11, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAsiento12, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAsiento13, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAsiento14, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAsiento15, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAsiento16, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAsiento17, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAsiento18, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAsiento19, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAsiento20, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAsiento1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAsiento2, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAsiento3, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAsiento4, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAsiento5, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAsiento6, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAsiento7, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAsiento8, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAsiento9, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAsiento10, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        jLabel2.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel2.setText("Terminal actual:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jScrollPane1)
                                .addGap(18, 18, 18))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblCiudadActual)
                                .addGap(87, 87, 87)))
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11))
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblCiudadActual, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        jMenu1.setText("File");
        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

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

    private void btnAsiento1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento1ActionPerformed
        abrirVentanaAsiento("01");
    }//GEN-LAST:event_btnAsiento1ActionPerformed

    private void btnAsiento2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento2ActionPerformed
        abrirVentanaAsiento("02");
    }//GEN-LAST:event_btnAsiento2ActionPerformed

    private void btnAsiento3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento3ActionPerformed
        abrirVentanaAsiento("03");
    }//GEN-LAST:event_btnAsiento3ActionPerformed

    private void btnAsiento4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento4ActionPerformed
        abrirVentanaAsiento("04");
    }//GEN-LAST:event_btnAsiento4ActionPerformed

    private void btnAsiento5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento5ActionPerformed
        abrirVentanaAsiento("05");
    }//GEN-LAST:event_btnAsiento5ActionPerformed

    private void btnAsiento6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento6ActionPerformed
        abrirVentanaAsiento("06");
    }//GEN-LAST:event_btnAsiento6ActionPerformed

    private void btnAsiento7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento7ActionPerformed
        abrirVentanaAsiento("07");
    }//GEN-LAST:event_btnAsiento7ActionPerformed

    private void btnAsiento8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento8ActionPerformed
        abrirVentanaAsiento("08");
    }//GEN-LAST:event_btnAsiento8ActionPerformed

    private void btnAsiento9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento9ActionPerformed
        abrirVentanaAsiento("09");
    }//GEN-LAST:event_btnAsiento9ActionPerformed

    private void btnAsiento10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento10ActionPerformed
        abrirVentanaAsiento("10");
    }//GEN-LAST:event_btnAsiento10ActionPerformed

    private void btnAsiento11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento11ActionPerformed
        abrirVentanaAsiento("11");
    }//GEN-LAST:event_btnAsiento11ActionPerformed

    private void btnAsiento12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento12ActionPerformed
        abrirVentanaAsiento("12");
    }//GEN-LAST:event_btnAsiento12ActionPerformed

    private void btnAsiento13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento13ActionPerformed
        abrirVentanaAsiento("13");
    }//GEN-LAST:event_btnAsiento13ActionPerformed

    private void btnAsiento14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento14ActionPerformed
        abrirVentanaAsiento("14");
    }//GEN-LAST:event_btnAsiento14ActionPerformed

    private void btnAsiento15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento15ActionPerformed
        abrirVentanaAsiento("15");
    }//GEN-LAST:event_btnAsiento15ActionPerformed

    private void btnAsiento16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento16ActionPerformed
        abrirVentanaAsiento("16");
    }//GEN-LAST:event_btnAsiento16ActionPerformed

    private void btnAsiento17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento17ActionPerformed
        abrirVentanaAsiento("17");
    }//GEN-LAST:event_btnAsiento17ActionPerformed

    private void btnAsiento18ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento18ActionPerformed
        abrirVentanaAsiento("18");
    }//GEN-LAST:event_btnAsiento18ActionPerformed

    private void btnAsiento19ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento19ActionPerformed
        abrirVentanaAsiento("19");
    }//GEN-LAST:event_btnAsiento19ActionPerformed

    private void btnAsiento20ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsiento20ActionPerformed
        abrirVentanaAsiento("20");
    }//GEN-LAST:event_btnAsiento20ActionPerformed

    private void btnSiguienteEstacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSiguienteEstacionActionPerformed
        avanzarAutobus();
    }//GEN-LAST:event_btnSiguienteEstacionActionPerformed

    private void btnPrecioTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrecioTotalActionPerformed
        //Se instancia la ventana y se pasan valores de la lista y el monto acumulado:
        HistorialPrecioView hp = new HistorialPrecioView(this, true, historialPasajeros, montoAcumulado);
        hp.setLocationRelativeTo(this);
        hp.setVisible(true);
    }//GEN-LAST:event_btnPrecioTotalActionPerformed
    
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
            java.util.logging.Logger.getLogger(MainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainView().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAsiento1;
    private javax.swing.JButton btnAsiento10;
    private javax.swing.JButton btnAsiento11;
    private javax.swing.JButton btnAsiento12;
    private javax.swing.JButton btnAsiento13;
    private javax.swing.JButton btnAsiento14;
    private javax.swing.JButton btnAsiento15;
    private javax.swing.JButton btnAsiento16;
    private javax.swing.JButton btnAsiento17;
    private javax.swing.JButton btnAsiento18;
    private javax.swing.JButton btnAsiento19;
    private javax.swing.JButton btnAsiento2;
    private javax.swing.JButton btnAsiento20;
    private javax.swing.JButton btnAsiento3;
    private javax.swing.JButton btnAsiento4;
    private javax.swing.JButton btnAsiento5;
    private javax.swing.JButton btnAsiento6;
    private javax.swing.JButton btnAsiento7;
    private javax.swing.JButton btnAsiento8;
    private javax.swing.JButton btnAsiento9;
    private javax.swing.JButton btnPrecioTotal;
    private javax.swing.JButton btnSiguienteEstacion;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCiudadActual;
    private javax.swing.JTable tblPasajeros;
    // End of variables declaration//GEN-END:variables
}