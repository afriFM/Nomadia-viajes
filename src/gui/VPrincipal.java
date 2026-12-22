
package gui;

import aplicacion.Paquete;
import aplicacion.Usuario;

/*
 * @authors Miguel, Antón, África
 */

public class VPrincipal extends javax.swing.JFrame {

    aplicacion.FachadaAplicacion fa;
    
    /* @param fa */
    public VPrincipal(aplicacion.FachadaAplicacion fa) {
        this.fa=fa;
        initComponents();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Panel = new javax.swing.JPanel();
        labelID = new javax.swing.JLabel();
        labelDestino = new javax.swing.JLabel();
        campoNombre = new javax.swing.JTextField();
        campoDestino = new javax.swing.JTextField();
        labelNombre = new javax.swing.JLabel();
        labelOrigen = new javax.swing.JLabel();
        campoOrigen = new javax.swing.JTextField();
        campoID = new javax.swing.JTextField();
        labelNumPersonas = new javax.swing.JLabel();
        campoNumPersonas = new javax.swing.JTextField();
        labelPrecio = new javax.swing.JLabel();
        campoPrecio = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaPaquetes = new javax.swing.JTable();
        botonBuscar = new javax.swing.JButton();
        botonOfertas = new javax.swing.JButton();
        botonEditar = new javax.swing.JButton();
        botonNuevo = new javax.swing.JButton();
        botonBorrar = new javax.swing.JButton();
        botonReservar = new javax.swing.JButton();
        comboBoxOrdenarPor = new javax.swing.JComboBox<>();
        labelOrdenarPor = new javax.swing.JLabel();
        labelOrden = new javax.swing.JLabel();
        comboBoxOrden = new javax.swing.JComboBox<>();
        barraMenu = new javax.swing.JMenuBar();
        menuAdministracion = new javax.swing.JMenu();
        menuItemClientes = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/gui/logo_nomadia.png")).getImage());

        Panel.setBackground(new java.awt.Color(26, 79, 79));
        Panel.setForeground(new java.awt.Color(26, 79, 79));

        labelID.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        labelID.setForeground(new java.awt.Color(255, 197, 96));
        labelID.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelID.setText("ID");

        labelDestino.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        labelDestino.setForeground(new java.awt.Color(255, 197, 96));
        labelDestino.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelDestino.setText("Destino");

        campoNombre.setBackground(new java.awt.Color(243, 231, 218));
        campoNombre.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        campoNombre.setForeground(new java.awt.Color(255, 128, 64));
        campoNombre.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        campoNombre.setMinimumSize(new java.awt.Dimension(209, 21));

        campoDestino.setBackground(new java.awt.Color(243, 231, 218));
        campoDestino.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        campoDestino.setForeground(new java.awt.Color(255, 128, 64));
        campoDestino.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        campoDestino.setMinimumSize(new java.awt.Dimension(209, 21));

        labelNombre.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        labelNombre.setForeground(new java.awt.Color(255, 197, 96));
        labelNombre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelNombre.setText("Nombre");

        labelOrigen.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        labelOrigen.setForeground(new java.awt.Color(255, 197, 96));
        labelOrigen.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelOrigen.setText("Origen");

        campoOrigen.setBackground(new java.awt.Color(243, 231, 218));
        campoOrigen.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        campoOrigen.setForeground(new java.awt.Color(255, 128, 64));
        campoOrigen.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        campoOrigen.setMinimumSize(new java.awt.Dimension(209, 21));

        campoID.setBackground(new java.awt.Color(243, 231, 218));
        campoID.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        campoID.setForeground(new java.awt.Color(255, 128, 64));
        campoID.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        campoID.setMinimumSize(new java.awt.Dimension(209, 21));

        labelNumPersonas.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        labelNumPersonas.setForeground(new java.awt.Color(255, 197, 96));
        labelNumPersonas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelNumPersonas.setText("Nº Personas");

        campoNumPersonas.setBackground(new java.awt.Color(243, 231, 218));
        campoNumPersonas.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        campoNumPersonas.setForeground(new java.awt.Color(255, 128, 64));
        campoNumPersonas.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        campoNumPersonas.setMinimumSize(new java.awt.Dimension(209, 21));

        labelPrecio.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        labelPrecio.setForeground(new java.awt.Color(255, 197, 96));
        labelPrecio.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelPrecio.setText("Precio");

        campoPrecio.setBackground(new java.awt.Color(243, 231, 218));
        campoPrecio.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        campoPrecio.setForeground(new java.awt.Color(255, 128, 64));
        campoPrecio.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        campoPrecio.setMinimumSize(new java.awt.Dimension(209, 21));

        jScrollPane1.setFont(new java.awt.Font("sansserif", 0, 12)); // NOI18N

        tablaPaquetes.setFont(new java.awt.Font("sansserif", 0, 12)); // NOI18N
        tablaPaquetes.setModel(new ModeloTablaPaquetes());
        jScrollPane1.setViewportView(tablaPaquetes);

        botonBuscar.setBackground(new java.awt.Color(26, 79, 79));
        botonBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gui/Logo_lupa_64x78.png"))); // NOI18N
        botonBuscar.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        botonBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonBuscarActionPerformed(evt);
            }
        });

        botonOfertas.setBackground(new java.awt.Color(26, 79, 79));
        botonOfertas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gui/logo_ofertas_transparente_115x88.png"))); // NOI18N
        botonOfertas.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        botonOfertas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonOfertasActionPerformed(evt);
            }
        });

        botonEditar.setBackground(new java.awt.Color(245, 163, 92));
        botonEditar.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        botonEditar.setForeground(new java.awt.Color(74, 43, 27));
        botonEditar.setText("Editar");
        botonEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonEditarActionPerformed(evt);
            }
        });

        botonNuevo.setBackground(new java.awt.Color(245, 163, 92));
        botonNuevo.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        botonNuevo.setForeground(new java.awt.Color(74, 43, 27));
        botonNuevo.setText("Nuevo");
        botonNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonNuevoActionPerformed(evt);
            }
        });

        botonBorrar.setBackground(new java.awt.Color(245, 163, 92));
        botonBorrar.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        botonBorrar.setForeground(new java.awt.Color(74, 43, 27));
        botonBorrar.setText("Borrar");
        botonBorrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonBorrarActionPerformed(evt);
            }
        });

        botonReservar.setBackground(new java.awt.Color(245, 163, 92));
        botonReservar.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        botonReservar.setForeground(new java.awt.Color(74, 43, 27));
        botonReservar.setText("Reservar");
        botonReservar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonReservarActionPerformed(evt);
            }
        });

        comboBoxOrdenarPor.setBackground(new java.awt.Color(243, 231, 218));
        comboBoxOrdenarPor.setForeground(new java.awt.Color(255, 128, 64));
        comboBoxOrdenarPor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ID", "Nombre", "Nº Personas", "Destino", "Origen", "Precio" }));

        labelOrdenarPor.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        labelOrdenarPor.setForeground(new java.awt.Color(255, 197, 96));
        labelOrdenarPor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelOrdenarPor.setText("Ordenar Por");

        labelOrden.setFont(new java.awt.Font("sansserif", 0, 14)); // NOI18N
        labelOrden.setForeground(new java.awt.Color(255, 197, 96));
        labelOrden.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelOrden.setText("Con Orden");

        comboBoxOrden.setBackground(new java.awt.Color(243, 231, 218));
        comboBoxOrden.setForeground(new java.awt.Color(255, 128, 64));
        comboBoxOrden.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ascendiente", "Descendiente" }));

        javax.swing.GroupLayout PanelLayout = new javax.swing.GroupLayout(Panel);
        Panel.setLayout(PanelLayout);
        PanelLayout.setHorizontalGroup(
            PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelLayout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(botonOfertas, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelLayout.createSequentialGroup()
                                .addComponent(botonNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(botonBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PanelLayout.createSequentialGroup()
                                .addComponent(botonEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(botonReservar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(labelOrdenarPor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(labelOrden, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(comboBoxOrdenarPor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboBoxOrden, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelLayout.createSequentialGroup()
                        .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelLayout.createSequentialGroup()
                                .addComponent(labelDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(campoDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(labelOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(campoOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(labelPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(campoPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PanelLayout.createSequentialGroup()
                                .addComponent(labelNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(campoNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(labelID, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(campoID, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(labelNumPersonas, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(campoNumPersonas, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addComponent(botonBuscar)
                        .addContainerGap(27, Short.MAX_VALUE))))
        );
        PanelLayout.setVerticalGroup(
            PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelLayout.createSequentialGroup()
                        .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(labelNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(campoNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(labelID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(campoID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(labelNumPersonas, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(campoNumPersonas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(9, 9, 9)
                        .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(labelDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(campoDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(campoOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(campoPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(botonBuscar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelLayout.createSequentialGroup()
                        .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(botonNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboBoxOrdenarPor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelOrdenarPor, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(botonReservar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(botonEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelOrden, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboBoxOrden, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(botonOfertas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        barraMenu.setBackground(new java.awt.Color(26, 107, 102));
        barraMenu.setForeground(new java.awt.Color(255, 197, 96));

        menuAdministracion.setForeground(new java.awt.Color(255, 197, 96));
        menuAdministracion.setText("Administración");

        menuItemClientes.setBackground(new java.awt.Color(26, 107, 102));
        menuItemClientes.setForeground(new java.awt.Color(255, 197, 96));
        menuItemClientes.setText("Clientes");
        menuItemClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuItemClientesActionPerformed(evt);
            }
        });
        menuAdministracion.add(menuItemClientes);

        barraMenu.add(menuAdministracion);

        setJMenuBar(barraMenu);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void botonBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonBuscarActionPerformed
        buscarPaquetes();
    }//GEN-LAST:event_botonBuscarActionPerformed

    private void botonOfertasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonOfertasActionPerformed
        ModeloTablaPaquetes mp= (ModeloTablaPaquetes)tablaPaquetes.getModel();
        
        Paquete paqueteSeleccionado = mp.obtenerPaquete(tablaPaquetes.getSelectedRow());
        
        VOfertas vo = new VOfertas(this,true, fa, paqueteSeleccionado);
        vo.setVisible(true);
    }//GEN-LAST:event_botonOfertasActionPerformed

    private void botonNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonNuevoActionPerformed
        
        if(fa.getUsuarioLogin().getTipoUsuario().equals("Cliente")){
            fa.muestraExcepcion("Para poder crear un nuevo paquete, debes pertenecer al personal. Es decir, debes ser un Trabajador o un Jefe.");
            return;
        }
        
        fa.nuevoPaquete();
    }//GEN-LAST:event_botonNuevoActionPerformed

    private void botonBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonBorrarActionPerformed
        
        if(fa.getUsuarioLogin().getTipoUsuario().equals("Cliente")){
            fa.muestraExcepcion("Para poder eliminar un paquete existente, debes pertenecer al personal. Es decir, debes ser un Trabajador o un Jefe.");
            return;
        }
        
        ModeloTablaPaquetes mp= (ModeloTablaPaquetes)tablaPaquetes.getModel();
        
        Paquete paqueteABorrar= mp.obtenerPaquete(tablaPaquetes.getSelectedRow());
        fa.borrarPaquete(paqueteABorrar.getID());
        buscarPaquetes();
        
    }//GEN-LAST:event_botonBorrarActionPerformed

    private void botonEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonEditarActionPerformed
        
        if(fa.getUsuarioLogin().getTipoUsuario().equals("Cliente")){
            fa.muestraExcepcion("Para poder editar un paquete existente, debes pertenecer al personal. Es decir, debes ser un Trabajador o un Jefe.");
            return;
        }
        
        ModeloTablaPaquetes tabla = (ModeloTablaPaquetes)tablaPaquetes.getModel();
        Paquete paqueteAEditar = tabla.obtenerPaquete(tablaPaquetes.getSelectedRow());
        fa.iniciaVGestionPaquetes(paqueteAEditar);
    }//GEN-LAST:event_botonEditarActionPerformed

    private void botonReservarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonReservarActionPerformed
        // TODO add your handling code here:
        fa.muestraExcepcion("Para este grupo de implementación no es necesario implementar la reserva de paquetes.");
    }//GEN-LAST:event_botonReservarActionPerformed

    private void menuItemClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuItemClientesActionPerformed
        // TODO add your handling code here:
        Usuario usuario = fa.getUsuarioLogin();
        if(!usuario.getTipoUsuario().equals("Cliente")){
            VGestionClientes vu = new VGestionClientes(this, true, fa);
            vu.setVisible(true);
        }
        else{
            VAviso aviso = new VAviso((java.awt.Frame) this.getParent(), true, "Solo pueden acceder trabajadores a la ventana de gestión de clientes");
            aviso.setLocationRelativeTo(null);
            aviso.setVisible(true);
        }
    }//GEN-LAST:event_menuItemClientesActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Panel;
    private javax.swing.JMenuBar barraMenu;
    private javax.swing.JButton botonBorrar;
    private javax.swing.JButton botonBuscar;
    private javax.swing.JButton botonEditar;
    private javax.swing.JButton botonNuevo;
    private javax.swing.JButton botonOfertas;
    private javax.swing.JButton botonReservar;
    private javax.swing.JTextField campoDestino;
    private javax.swing.JTextField campoID;
    private javax.swing.JTextField campoNombre;
    private javax.swing.JTextField campoNumPersonas;
    private javax.swing.JTextField campoOrigen;
    private javax.swing.JTextField campoPrecio;
    private javax.swing.JComboBox<String> comboBoxOrden;
    private javax.swing.JComboBox<String> comboBoxOrdenarPor;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labelDestino;
    private javax.swing.JLabel labelID;
    private javax.swing.JLabel labelNombre;
    private javax.swing.JLabel labelNumPersonas;
    private javax.swing.JLabel labelOrden;
    private javax.swing.JLabel labelOrdenarPor;
    private javax.swing.JLabel labelOrigen;
    private javax.swing.JLabel labelPrecio;
    private javax.swing.JMenu menuAdministracion;
    private javax.swing.JMenuItem menuItemClientes;
    private javax.swing.JTable tablaPaquetes;
    // End of variables declaration//GEN-END:variables

    public void buscarPaquetes(){
        ModeloTablaPaquetes tabla = (ModeloTablaPaquetes)tablaPaquetes.getModel();
        
        Integer ID = null, Num_Personas = null;
        String Nombre = null, Origen = null, Destino = null, OrdenarPor = null, ConOrden = null;
        float Precio = -1, Precio_Min = -1, Precio_Max = -1;
                
        if(!campoID.getText().isEmpty() && !campoID.getText().isBlank()){ID = Integer.valueOf(campoID.getText());}
        if(!campoNombre.getText().isEmpty() && !campoNombre.getText().isBlank()){Nombre = campoNombre.getText();}
        if(!campoOrigen.getText().isEmpty() && !campoOrigen.getText().isBlank()){Origen = campoOrigen.getText();}
        if(!campoDestino.getText().isEmpty() && !campoDestino.getText().isBlank()){Destino = campoDestino.getText();}
        if(!campoNumPersonas.getText().isEmpty() && !campoNumPersonas.getText().isBlank()){Num_Personas = Integer.valueOf(campoNumPersonas.getText());}
        if(!campoPrecio.getText().isEmpty() && !campoPrecio.getText().isBlank()){Precio = Float.parseFloat(campoPrecio.getText());}
        
        if(!comboBoxOrdenarPor.getSelectedItem().toString().isEmpty() && !comboBoxOrdenarPor.getSelectedItem().toString().isBlank()){OrdenarPor = comboBoxOrdenarPor.getSelectedItem().toString();}
        if(!comboBoxOrden.getSelectedItem().toString().isEmpty() && !comboBoxOrden.getSelectedItem().toString().isBlank()){ConOrden = comboBoxOrden.getSelectedItem().toString();}
        
        Paquete datosFiltrado = new Paquete(ID,Nombre,Origen,Destino,Num_Personas,Precio, Precio_Min, Precio_Max);
        
        tabla.setFilas(fa.buscarPaquetes(datosFiltrado,OrdenarPor,ConOrden));

        if(tabla.getRowCount() > 0){
            tablaPaquetes.setRowSelectionInterval(0,0);
            
            Paquete paqueteSeleccionado = tabla.obtenerPaquete(tablaPaquetes.getSelectedRow());

            botonOfertas.setEnabled(true);
            botonEditar.setEnabled(true);
            botonBorrar.setEnabled(true);
            botonReservar.setEnabled(true);
        }
        else{
            botonEditar.setEnabled(false);
            botonBorrar.setEnabled(false);
            botonReservar.setEnabled(false);
            botonOfertas.setEnabled(false);
        }
    }

}
