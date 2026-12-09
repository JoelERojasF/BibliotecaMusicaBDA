/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Pantallas;

import Entidades.*;
import Enums.*;
import Exception.NegocioException;
import control.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import org.bson.types.ObjectId;
import utiliddades.Tablas;

/**
 *
 * @author urias
 */
public class PanelBusqueda extends javax.swing.JPanel {

    private frmMain frame;

    private final ControlArtista controlArtista = new ControlArtista();

    private final ControlAlbum controlAlbum = new ControlAlbum();

    private final ControlCancion controlCancion = new ControlCancion();

    private final ControlUsuario controlUsuario = new ControlUsuario();

    private final List<Object> resultados = new ArrayList<>();

    private DefaultTableModel modelo;

    /**
     * Creates new form PanelBusqueda
     */
    public PanelBusqueda(frmMain frame) {
        initComponents();
        this.frame = frame;

        String[] columnas = {"Nombre", "Tipo", "Género"};

        modelo = Tablas.configurar(tblResultados, columnas);
    }

    private void cargarFiltros() {
        cmbTipo.removeAllItems();

        cmbTipo.addItem("Todos");
        cmbTipo.addItem("Solistas");
        cmbTipo.addItem("Bandas");
        cmbTipo.addItem("Álbumes");
        cmbTipo.addItem("Canciones");

        cmbGenero.removeAllItems();
        cmbGenero.addItem("Todos");

        for (GeneroMusicalEnum genero : GeneroMusicalEnum.values()) {
            if (!frame.getUsuario().getListaNegra().contains(genero)) {
                cmbGenero.addItem(genero.name());
            }
        }
    }

    public void actualizarPanel() {
        cargarResultados();
        txtBuscar.setText("");
        cmbGenero.setSelectedIndex(0);
        cmbTipo.setSelectedIndex(0);
        cargarFiltros();
    }

    private void cargarResultados() {
        try {
            resultados.clear();
            modelo.setRowCount(0);

            String texto = txtBuscar.getText().trim().toLowerCase(java.util.Locale.ROOT);

            String tipo = cmbTipo.getSelectedItem().toString();

            String genero = cmbGenero.getSelectedItem().toString();

            List<GeneroMusicalEnum> bloqueados = controlUsuario.consultarBloqueados(frame.getUsuario().getId());

            if (tipo.equals("Todos") || tipo.equals("Solistas") || tipo.equals("Bandas")) {

                for (ArtistaEntidad artista : controlArtista.consultarArtistas()) {

                    if (tipo.equals("Solistas") && artista.getTipo() != TipoArtistaEnum.SOLISTA) {
                        continue;
                    }

                    if (tipo.equals("Bandas") && artista.getTipo() != TipoArtistaEnum.BANDA) {
                        continue;
                    }

                    agregarResultado(artista, artista.getNombre(), artista.getTipo().name(), artista.getGeneroMusical(), texto, genero, bloqueados);
                }
            }

            if (tipo.equals("Todos") || tipo.equals("Álbumes")) {

                for (AlbumEntidad album : controlAlbum.consultarAlbumes()) {

                    agregarResultado(album, album.getNombre(), "Álbum", album.getGeneroMusical(), texto, genero, bloqueados);
                }
            }

            if (tipo.equals("Todos") || tipo.equals("Canciones")) {

                for (CancionEntidad cancion : controlCancion.consultarCanciones()) {
                    agregarResultado(cancion, cancion.getTitulo(), "Canción", cancion.getGeneroMusical(), texto, genero, bloqueados);
                }
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void agregarResultado(Object entidad, String nombre, String tipo, GeneroMusicalEnum genero, String texto, String filtroGenero, List<GeneroMusicalEnum> bloqueados) {
        if (nombre == null || !nombre.toLowerCase().contains(texto)) {
            return;
        }

        if (bloqueados != null && bloqueados.contains(genero)) {
            return;
        }

        if (!filtroGenero.equals("Todos")) {
            if (genero == null || !genero.toString().equals(filtroGenero)) {
                return;
            }
        }

        resultados.add(entidad);
        modelo.addRow(new Object[]{nombre, tipo, genero});
    }

    private Object seleccionado() {

        int fila = Tablas.filaSeleccionada(tblResultados);

        if (fila < 0 || fila >= resultados.size()) {

            JOptionPane.showMessageDialog(this, "Selecciona un elemento de la tabla.");
            return null;
        }

        return resultados.get(fila);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        cmbTipo = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cmbGenero = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        btnDetalle = new javax.swing.JButton();
        btnFavorito = new javax.swing.JButton();
        menuBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblResultados = new javax.swing.JTable();

        jLabel1.setFont(new java.awt.Font("Ebrima", 1, 36)); // NOI18N
        jLabel1.setText("Biblioteca Musical");

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jLabel2.setFont(new java.awt.Font("Ebrima", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Resultados de Busqueda");

        txtBuscar.setBackground(new java.awt.Color(255, 255, 255));
        txtBuscar.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        txtBuscar.setForeground(new java.awt.Color(0, 0, 0));

        btnBuscar.setBackground(new java.awt.Color(0, 204, 0));
        btnBuscar.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(0, 0, 0));
        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        cmbTipo.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        cmbTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", " " }));

        jLabel3.setFont(new java.awt.Font("Ebrima", 0, 24)); // NOI18N
        jLabel3.setText("Tipo:");

        cmbGenero.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        cmbGenero.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", " " }));

        jLabel4.setFont(new java.awt.Font("Ebrima", 0, 24)); // NOI18N
        jLabel4.setText("Genero:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(cmbGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(22, 22, 22))
        );

        btnDetalle.setBackground(new java.awt.Color(0, 204, 0));
        btnDetalle.setFont(new java.awt.Font("Ebrima", 1, 24)); // NOI18N
        btnDetalle.setForeground(new java.awt.Color(0, 0, 0));
        btnDetalle.setText("Ver Detalles");
        btnDetalle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDetalleActionPerformed(evt);
            }
        });

        btnFavorito.setBackground(new java.awt.Color(0, 0, 0));
        btnFavorito.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        btnFavorito.setForeground(new java.awt.Color(0, 204, 0));
        btnFavorito.setText("Agregar a Favoritos");
        btnFavorito.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 204, 0)));
        btnFavorito.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFavoritoActionPerformed(evt);
            }
        });

        menuBtn.setBackground(new java.awt.Color(255, 255, 255));
        menuBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/home.jpg"))); // NOI18N
        menuBtn.setMaximumSize(new java.awt.Dimension(72, 78));
        menuBtn.setMinimumSize(new java.awt.Dimension(72, 78));
        menuBtn.setPreferredSize(new java.awt.Dimension(72, 78));
        menuBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuBtnActionPerformed(evt);
            }
        });

        tblResultados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblResultados);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(menuBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnFavorito, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(btnDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 890, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 186, Short.MAX_VALUE)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(jLabel2))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(menuBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 207, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnFavorito, javax.swing.GroupLayout.DEFAULT_SIZE, 46, Short.MAX_VALUE)
                    .addComponent(btnDetalle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void menuBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuBtnActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarPanel("menu");
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_menuBtnActionPerformed

    private void btnFavoritoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFavoritoActionPerformed
        // TODO add your handling code here:
        Object elemento = seleccionado();

        if (elemento == null) {
            return;
        }

        try {
            TipoFavoritoEnum tipo = null;
            ObjectId id = null;

            if (elemento instanceof ArtistaEntidad) {
                ArtistaEntidad artista = (ArtistaEntidad) elemento;
                tipo = TipoFavoritoEnum.ARTISTA;
                id = artista.getId();
            } else if (elemento instanceof AlbumEntidad) {
                AlbumEntidad album = (AlbumEntidad) elemento;
                tipo = TipoFavoritoEnum.ALBUM;
                id = album.getId();
            } else if (elemento instanceof CancionEntidad) {
                CancionEntidad cancion = (CancionEntidad) elemento;
                tipo = TipoFavoritoEnum.CANCION;
                id = cancion.getId();
            }

            if (tipo != null && id != null) {
                controlUsuario.agregarFavorito(frame.getUsuario().getId(), tipo, id);
                JOptionPane.showMessageDialog(this, "Agregado a favoritos correctamente.");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }//GEN-LAST:event_btnFavoritoActionPerformed

    private void btnDetalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetalleActionPerformed
        // TODO add your handling code here:
        Object elemento = seleccionado();

        if (elemento == null) {
            return;
        }

        try {
            if (elemento instanceof CancionEntidad) {
                CancionEntidad cancion = (CancionEntidad) elemento;
                frame.reproducirCancion(cancion);
            } else if (elemento instanceof AlbumEntidad) {
                AlbumEntidad album = (AlbumEntidad) elemento;
                frame.mostrarAlbum(album);
            } else if (elemento instanceof ArtistaEntidad) {
                ArtistaEntidad artista = (ArtistaEntidad) elemento;
                frame.mostrarArtista(artista);
            }
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }

    }//GEN-LAST:event_btnDetalleActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
        cargarResultados();
    }//GEN-LAST:event_btnBuscarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnDetalle;
    private javax.swing.JButton btnFavorito;
    private javax.swing.JComboBox<String> cmbGenero;
    private javax.swing.JComboBox<String> cmbTipo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton menuBtn;
    private javax.swing.JTable tblResultados;
    private javax.swing.JTextField txtBuscar;
    // End of variables declaration//GEN-END:variables
}
