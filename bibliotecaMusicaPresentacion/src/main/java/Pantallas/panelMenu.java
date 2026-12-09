/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Pantallas;

import Entidades.ArtistaEntidad;
import Entidades.AlbumEntidad;
import Entidades.UsuarioEntidad;
import Exception.NegocioException;
import control.ControlArtista;
import control.ControlAlbum;
import java.awt.Image;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 *
 * @author le0jx
 */
public class panelMenu extends javax.swing.JPanel {

    private frmMain frame;
    private final ControlArtista controlArtista = new ControlArtista();
    private final ControlAlbum controlAlbum = new ControlAlbum();
    private List<AlbumEntidad> listaAlbumes = new ArrayList<>();
    private List<ArtistaEntidad> listaArtistas = new ArrayList<>();

    /**
     * Creates new form panelMenu
     */
    public panelMenu(frmMain frame) {
        initComponents();
        this.frame = frame;
    }

    //vaciar panel para llenarlo con otra cosa
    public void actualizarPanel() throws NegocioException {
        holaUserLbl.setText("Hola, " + frame.getUsuario().getNombre());
        UsuarioEntidad usuario = frame.getUsuario();
        String rutaFoto = usuario.getFotoPerfilUrl();

        if (rutaFoto == null || rutaFoto.trim().isEmpty()) {
            rutaFoto = "/imagenes/usuarios/foto0.jpg";
        }

        URL urlFoto = getClass().getResource(rutaFoto);

        if (urlFoto == null) {
            urlFoto = getClass().getResource("/imagenes/usuarios/foto0.jpg");
        }

        if (urlFoto != null) {
            ImageIcon icono = new ImageIcon(urlFoto);

            int ancho = 72;
            if (fotoPerfilBtn.getWidth() > 0) {
                ancho = fotoPerfilBtn.getWidth();
            }

            int alto = 78;
            if (fotoPerfilBtn.getHeight() > 0) {
                alto = fotoPerfilBtn.getHeight();
            }

            Image imagenOriginal = icono.getImage();
            Image imagenEscalada = imagenOriginal.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
            ImageIcon iconoEscalado = new ImageIcon(imagenEscalada);

            fotoPerfilBtn.setIcon(iconoEscalado);
        }

        listaAlbumes = new ArrayList<>();
        listaArtistas = new ArrayList<>();

        seleccionAleatoria();

        artista1Lbl.setVisible(true);
        btnArtista1.setVisible(true);
        artista2Lbl.setVisible(true);
        btnArtista2.setVisible(true);
        artista3Lbl.setVisible(true);
        btnArtista3.setVisible(true);
        artista4Lbl.setVisible(true);
        btnArtista4.setVisible(true);
        artista5Lbl.setVisible(true);
        btnArtista5.setVisible(true);
        artista6Lbl.setVisible(true);
        btnArtista6.setVisible(true);
        artista7Lbl.setVisible(true);
        btnArtista7.setVisible(true);
        
        album1Lbl.setVisible(true);
        btnAlbum1.setVisible(true);
        album2Lbl.setVisible(true);
        btnAlbum2.setVisible(true);
        album3Lbl.setVisible(true);
        btnAlbum3.setVisible(true);
        album4Lbl.setVisible(true);
        btnAlbum4.setVisible(true);
        album5Lbl.setVisible(true);
        btnAlbum5.setVisible(true);
        album6Lbl.setVisible(true);
        btnAlbum6.setVisible(true);
        album7Lbl.setVisible(true);
        btnAlbum7.setVisible(true);
        album8Lbl.setVisible(true);
        btnAlbum8.setVisible(true);
        album9Lbl.setVisible(true);
        btnAlbum9.setVisible(true);
        album10Lbl.setVisible(true);
        btnAlbum10.setVisible(true);
        album11Lbl.setVisible(true);
        btnAlbum11.setVisible(true);
        album12Lbl.setVisible(true);
        btnAlbum12.setVisible(true);
        album13Lbl.setVisible(true);
        btnAlbum13.setVisible(true);
        album14Lbl.setVisible(true);
        btnAlbum14.setVisible(true);

        
        try{
        artista1Lbl.setText(listaArtistas.get(0).getNombre());
        btnArtista1.setIcon(new ImageIcon(getClass().getResource(listaArtistas.get(0).getImagenURL())));
        }catch(Exception e){
            artista1Lbl.setVisible(false);
            btnArtista1.setVisible(false);
        }
        try{
        artista2Lbl.setText(listaArtistas.get(1).getNombre());
        btnArtista2.setIcon(new ImageIcon(getClass().getResource(listaArtistas.get(1).getImagenURL())));
        } catch (Exception e) {
            artista2Lbl.setVisible(false);
            btnArtista2.setVisible(false);
        }
        try{
        artista3Lbl.setText(listaArtistas.get(2).getNombre());
        btnArtista3.setIcon(new ImageIcon(getClass().getResource(listaArtistas.get(2).getImagenURL())));
        } catch (Exception e) {
            artista3Lbl.setVisible(false);
            btnArtista3.setVisible(false);
        }
        try{
        artista4Lbl.setText(listaArtistas.get(3).getNombre());
        btnArtista4.setIcon(new ImageIcon(getClass().getResource(listaArtistas.get(3).getImagenURL())));
        } catch (Exception e) {
            artista4Lbl.setVisible(false);
            btnArtista4.setVisible(false);
        }
        try{
        artista5Lbl.setText(listaArtistas.get(4).getNombre());
        btnArtista5.setIcon(new ImageIcon(getClass().getResource(listaArtistas.get(4).getImagenURL())));
        } catch (Exception e) {
            artista5Lbl.setVisible(false);
            btnArtista5.setVisible(false);
        }
        try{
        artista6Lbl.setText(listaArtistas.get(5).getNombre());
        btnArtista6.setIcon(new ImageIcon(getClass().getResource(listaArtistas.get(5).getImagenURL())));
        } catch (Exception e) {
            artista6Lbl.setVisible(false);
            btnArtista6.setVisible(false);
        }
        try{
        artista7Lbl.setText(listaArtistas.get(6).getNombre());
        btnArtista7.setIcon(new ImageIcon(getClass().getResource(listaArtistas.get(6).getImagenURL())));
        } catch (Exception e) {
            artista7Lbl.setVisible(false);
            btnArtista7.setVisible(false);
        }
        
        

        try{
        album1Lbl.setText(listaAlbumes.get(0).getNombre());
        btnAlbum1.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(0).getImagenPortadaURL())));
        } catch (Exception e) {
            album1Lbl.setVisible(false);
            btnAlbum1.setVisible(false);
        }
        
        try{
        album2Lbl.setText(listaAlbumes.get(1).getNombre());
        btnAlbum2.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(1).getImagenPortadaURL())));
        } catch (Exception e) {
            album2Lbl.setVisible(false);
            btnAlbum2.setVisible(false);
        }
        try{
        album3Lbl.setText(listaAlbumes.get(2).getNombre());
        btnAlbum3.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(2).getImagenPortadaURL())));
        } catch (Exception e) {
            album3Lbl.setVisible(false);
            btnAlbum3.setVisible(false);
        }
        try{
        album4Lbl.setText(listaAlbumes.get(3).getNombre());
        btnAlbum4.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(3).getImagenPortadaURL())));
        } catch (Exception e) {
            album4Lbl.setVisible(false);
            btnAlbum4.setVisible(false);
        }
        try{
        album5Lbl.setText(listaAlbumes.get(4).getNombre());
        btnAlbum5.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(4).getImagenPortadaURL())));
        } catch (Exception e) {
            album5Lbl.setVisible(false);
            btnAlbum5.setVisible(false);
        }
        try{
        album6Lbl.setText(listaAlbumes.get(5).getNombre());
        btnAlbum6.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(5).getImagenPortadaURL())));
        } catch (Exception e) {
            album6Lbl.setVisible(false);
            btnAlbum6.setVisible(false);
        }
        try{
        album7Lbl.setText(listaAlbumes.get(6).getNombre());
        btnAlbum7.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(6).getImagenPortadaURL())));
        } catch (Exception e) {
            album7Lbl.setVisible(false);
            btnAlbum7.setVisible(false);
        }
        try{
        album8Lbl.setText(listaAlbumes.get(7).getNombre());
        btnAlbum8.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(7).getImagenPortadaURL())));
        } catch (Exception e) {
            album8Lbl.setVisible(false);
            btnAlbum8.setVisible(false);
        }
        try{
        album9Lbl.setText(listaAlbumes.get(8).getNombre());
        btnAlbum9.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(8).getImagenPortadaURL())));
        } catch (Exception e) {
            album9Lbl.setVisible(false);
            btnAlbum9.setVisible(false);
        }
        try{
        album10Lbl.setText(listaAlbumes.get(9).getNombre());
        btnAlbum10.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(9).getImagenPortadaURL())));
        } catch (Exception e) {
            album10Lbl.setVisible(false);
            btnAlbum10.setVisible(false);
        }
        try{
        album11Lbl.setText(listaAlbumes.get(10).getNombre());
        btnAlbum11.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(10).getImagenPortadaURL())));
        } catch (Exception e) {
            album11Lbl.setVisible(false);
            btnAlbum11.setVisible(false);
        }
        try{
        album12Lbl.setText(listaAlbumes.get(11).getNombre());
        btnAlbum12.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(11).getImagenPortadaURL())));
        } catch (Exception e) {
            album12Lbl.setVisible(false);
            btnAlbum12.setVisible(false);
        }
        try{
        album13Lbl.setText(listaAlbumes.get(12).getNombre());
        btnAlbum13.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(12).getImagenPortadaURL())));
        } catch (Exception e) {
            album13Lbl.setVisible(false);
            btnAlbum13.setVisible(false);
        }
        try{
        album14Lbl.setText(listaAlbumes.get(13).getNombre());
        btnAlbum14.setIcon(new ImageIcon(getClass().getResource(listaAlbumes.get(13).getImagenPortadaURL())));
        } catch (Exception e) {
            album14Lbl.setVisible(false);
            btnAlbum14.setVisible(false);
        }
    }

    public void seleccionAleatoria() throws NegocioException {
        try {
            int maximosArtistas = 7;
            int maximosAlbumes = 14;

            List<AlbumEntidad> listaAlbumesCompleta = controlAlbum.consultarAlbumes();
            List<ArtistaEntidad> listaArtistasCompleta = controlArtista.consultarArtistas();

            Collections.shuffle(listaArtistasCompleta);
            Collections.shuffle(listaAlbumesCompleta);

            for (ArtistaEntidad a : listaArtistasCompleta) {
                if (!frame.getUsuario().getListaNegra().contains(a.getGeneroMusical())) {
                    listaArtistas.add(a);
                }
            }

            for (AlbumEntidad a : listaAlbumesCompleta) {
                if (!frame.getUsuario().getListaNegra().contains(a.getGeneroMusical())) {
                    listaAlbumes.add(a);
                }
            }

            listaArtistas = listaArtistas.subList(0, maximosArtistas);

            listaAlbumes = listaAlbumes.subList(0, maximosAlbumes);

        } catch (Exception ex) {
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        favoritoBtn = new javax.swing.JButton();
        perfilBtn = new javax.swing.JButton();
        salirBtn = new javax.swing.JButton();
        fotoPerfilBtn = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        holaUserLbl = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        buscarBtn = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        btnArtista1 = new javax.swing.JButton();
        btnArtista2 = new javax.swing.JButton();
        btnArtista3 = new javax.swing.JButton();
        btnArtista4 = new javax.swing.JButton();
        artista1Lbl = new javax.swing.JLabel();
        artista2Lbl = new javax.swing.JLabel();
        artista3Lbl = new javax.swing.JLabel();
        artista4Lbl = new javax.swing.JLabel();
        btnArtista7 = new javax.swing.JButton();
        artista7Lbl = new javax.swing.JLabel();
        btnArtista6 = new javax.swing.JButton();
        artista6Lbl = new javax.swing.JLabel();
        btnArtista5 = new javax.swing.JButton();
        artista5Lbl = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        btnAlbum2 = new javax.swing.JButton();
        btnAlbum3 = new javax.swing.JButton();
        btnAlbum4 = new javax.swing.JButton();
        album1Lbl = new javax.swing.JLabel();
        album2Lbl = new javax.swing.JLabel();
        album3Lbl = new javax.swing.JLabel();
        album4Lbl = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        btnAlbum1 = new javax.swing.JButton();
        btnAlbum5 = new javax.swing.JButton();
        btnAlbum6 = new javax.swing.JButton();
        btnAlbum7 = new javax.swing.JButton();
        album7Lbl = new javax.swing.JLabel();
        album6Lbl = new javax.swing.JLabel();
        album5Lbl = new javax.swing.JLabel();
        btnAlbum9 = new javax.swing.JButton();
        btnAlbum8 = new javax.swing.JButton();
        btnAlbum10 = new javax.swing.JButton();
        btnAlbum11 = new javax.swing.JButton();
        btnAlbum12 = new javax.swing.JButton();
        btnAlbum13 = new javax.swing.JButton();
        btnAlbum14 = new javax.swing.JButton();
        album14Lbl = new javax.swing.JLabel();
        album13Lbl = new javax.swing.JLabel();
        album12Lbl = new javax.swing.JLabel();
        album11Lbl = new javax.swing.JLabel();
        album10Lbl = new javax.swing.JLabel();
        album9Lbl = new javax.swing.JLabel();
        album8Lbl = new javax.swing.JLabel();

        setMaximumSize(new java.awt.Dimension(810, 549));
        setMinimumSize(new java.awt.Dimension(810, 549));
        setPreferredSize(new java.awt.Dimension(810, 549));

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/logo1.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("BibliotecaMusical");

        favoritoBtn.setBackground(new java.awt.Color(0, 204, 0));
        favoritoBtn.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        favoritoBtn.setForeground(new java.awt.Color(0, 0, 0));
        favoritoBtn.setText("Favoritos");
        favoritoBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                favoritoBtnActionPerformed(evt);
            }
        });

        perfilBtn.setBackground(new java.awt.Color(0, 204, 0));
        perfilBtn.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        perfilBtn.setForeground(new java.awt.Color(0, 0, 0));
        perfilBtn.setText("Mi Perfil");
        perfilBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                perfilBtnActionPerformed(evt);
            }
        });

        salirBtn.setBackground(new java.awt.Color(255, 0, 0));
        salirBtn.setFont(new java.awt.Font("Ebrima", 1, 12)); // NOI18N
        salirBtn.setForeground(new java.awt.Color(255, 255, 255));
        salirBtn.setText("Cerrar Sesion");
        salirBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salirBtnActionPerformed(evt);
            }
        });

        fotoPerfilBtn.setBackground(new java.awt.Color(255, 255, 255));
        fotoPerfilBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/usuarios/foto0.jpg"))); // NOI18N
        fotoPerfilBtn.setMaximumSize(new java.awt.Dimension(72, 78));
        fotoPerfilBtn.setMinimumSize(new java.awt.Dimension(72, 78));
        fotoPerfilBtn.setPreferredSize(new java.awt.Dimension(72, 78));
        fotoPerfilBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fotoPerfilBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                        .addComponent(jLabel2))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(fotoPerfilBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(favoritoBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 135, Short.MAX_VALUE)
                                .addComponent(perfilBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(salirBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(fotoPerfilBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(perfilBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(favoritoBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(salirBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );

        jPanel3.setBackground(new java.awt.Color(51, 51, 51));

        holaUserLbl.setFont(new java.awt.Font("Ebrima", 1, 36)); // NOI18N
        holaUserLbl.setForeground(new java.awt.Color(255, 255, 255));
        holaUserLbl.setText("¡Hola, User!");

        jLabel4.setFont(new java.awt.Font("Ebrima", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(204, 204, 204));
        jLabel4.setText("Descubre y disfruta tu musica favorita");

        buscarBtn.setBackground(new java.awt.Color(0, 204, 0));
        buscarBtn.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        buscarBtn.setForeground(new java.awt.Color(0, 0, 0));
        buscarBtn.setText("Buscar");
        buscarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(holaUserLbl))
                .addGap(171, 171, 171)
                .addComponent(buscarBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(buscarBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(holaUserLbl)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4)))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(0, 0, 0));

        jLabel5.setFont(new java.awt.Font("Ebrima", 0, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Artista destacados");

        btnArtista1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Gabriel.png"))); // NOI18N
        btnArtista1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnArtista1ActionPerformed(evt);
            }
        });

        btnArtista2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/BadBunny.png"))); // NOI18N
        btnArtista2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnArtista2ActionPerformed(evt);
            }
        });

        btnArtista3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/vertigo.png"))); // NOI18N
        btnArtista3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnArtista3ActionPerformed(evt);
            }
        });

        btnArtista4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/isa.png"))); // NOI18N
        btnArtista4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnArtista4ActionPerformed(evt);
            }
        });

        artista1Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        artista1Lbl.setForeground(new java.awt.Color(255, 255, 255));
        artista1Lbl.setText("Juan Gabriel");

        artista2Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        artista2Lbl.setForeground(new java.awt.Color(255, 255, 255));
        artista2Lbl.setText("Bad Bunny");

        artista3Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        artista3Lbl.setForeground(new java.awt.Color(255, 255, 255));
        artista3Lbl.setText("Vertigo");

        artista4Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        artista4Lbl.setForeground(new java.awt.Color(255, 255, 255));
        artista4Lbl.setText("Isabella");

        btnArtista7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/vertigo.png"))); // NOI18N
        btnArtista7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnArtista7ActionPerformed(evt);
            }
        });

        artista7Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        artista7Lbl.setForeground(new java.awt.Color(255, 255, 255));
        artista7Lbl.setText("Vertigo");

        btnArtista6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/BadBunny.png"))); // NOI18N
        btnArtista6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnArtista6ActionPerformed(evt);
            }
        });

        artista6Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        artista6Lbl.setForeground(new java.awt.Color(255, 255, 255));
        artista6Lbl.setText("Bad Bunny");

        btnArtista5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Gabriel.png"))); // NOI18N
        btnArtista5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnArtista5ActionPerformed(evt);
            }
        });

        artista5Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        artista5Lbl.setForeground(new java.awt.Color(255, 255, 255));
        artista5Lbl.setText("Juan Gabriel");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnArtista1, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(artista1Lbl)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(artista2Lbl))
                            .addComponent(btnArtista2, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnArtista3, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(artista3Lbl)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(artista4Lbl))
                            .addComponent(btnArtista4, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnArtista5, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(artista5Lbl)))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnArtista6, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(artista6Lbl)))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnArtista7, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(artista7Lbl)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnArtista4, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(btnArtista3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(btnArtista1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(btnArtista2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(artista1Lbl)
                                .addComponent(artista2Lbl)
                                .addComponent(artista3Lbl))
                            .addComponent(artista4Lbl)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnArtista7, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(btnArtista5, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(btnArtista6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(artista6Lbl)
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(artista7Lbl)
                                .addComponent(artista5Lbl)))))
                .addGap(0, 11, Short.MAX_VALUE))
        );

        jPanel6.setBackground(new java.awt.Color(0, 0, 0));

        btnAlbum2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/arti.png"))); // NOI18N
        btnAlbum2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum2ActionPerformed(evt);
            }
        });

        btnAlbum3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/starboy.png"))); // NOI18N
        btnAlbum3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum3ActionPerformed(evt);
            }
        });

        btnAlbum4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/comienzo.png"))); // NOI18N
        btnAlbum4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum4ActionPerformed(evt);
            }
        });

        album1Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album1Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album1Lbl.setText("DtMf");

        album2Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album2Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album2Lbl.setText("AM");

        album3Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album3Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album3Lbl.setText("STARBOY");

        album4Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album4Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album4Lbl.setText("El Comienzo");

        jLabel14.setFont(new java.awt.Font("Ebrima", 0, 24)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("ALbumes recientes");

        btnAlbum1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Dtmf.png"))); // NOI18N
        btnAlbum1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum1ActionPerformed(evt);
            }
        });

        btnAlbum5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Dtmf.png"))); // NOI18N
        btnAlbum5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum5ActionPerformed(evt);
            }
        });

        btnAlbum6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/arti.png"))); // NOI18N
        btnAlbum6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum6ActionPerformed(evt);
            }
        });

        btnAlbum7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/starboy.png"))); // NOI18N
        btnAlbum7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum7ActionPerformed(evt);
            }
        });

        album7Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album7Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album7Lbl.setText("STARBOY");

        album6Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album6Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album6Lbl.setText("AM");

        album5Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album5Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album5Lbl.setText("DtMf");

        btnAlbum9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/arti.png"))); // NOI18N
        btnAlbum9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum9ActionPerformed(evt);
            }
        });

        btnAlbum8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Dtmf.png"))); // NOI18N
        btnAlbum8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum8ActionPerformed(evt);
            }
        });

        btnAlbum10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/starboy.png"))); // NOI18N
        btnAlbum10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum10ActionPerformed(evt);
            }
        });

        btnAlbum11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/comienzo.png"))); // NOI18N
        btnAlbum11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum11ActionPerformed(evt);
            }
        });

        btnAlbum12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Dtmf.png"))); // NOI18N
        btnAlbum12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum12ActionPerformed(evt);
            }
        });

        btnAlbum13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/arti.png"))); // NOI18N
        btnAlbum13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum13ActionPerformed(evt);
            }
        });

        btnAlbum14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/starboy.png"))); // NOI18N
        btnAlbum14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlbum14ActionPerformed(evt);
            }
        });

        album14Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album14Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album14Lbl.setText("STARBOY");

        album13Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album13Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album13Lbl.setText("AM");

        album12Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album12Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album12Lbl.setText("DtMf");

        album11Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album11Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album11Lbl.setText("El Comienzo");

        album10Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album10Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album10Lbl.setText("STARBOY");

        album9Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album9Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album9Lbl.setText("AM");

        album8Lbl.setFont(new java.awt.Font("Ebrima", 0, 14)); // NOI18N
        album8Lbl.setForeground(new java.awt.Color(255, 255, 255));
        album8Lbl.setText("DtMf");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAlbum8, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album8Lbl)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album9Lbl))
                            .addComponent(btnAlbum9, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAlbum10, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album10Lbl)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAlbum11, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album11Lbl)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album12Lbl))
                            .addComponent(btnAlbum12, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album13Lbl))
                            .addComponent(btnAlbum13, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(34, 34, 34)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album14Lbl))
                            .addComponent(btnAlbum14, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel14)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAlbum1, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album1Lbl)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album2Lbl))
                            .addComponent(btnAlbum2, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAlbum3, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album3Lbl)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAlbum4, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album4Lbl)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAlbum5, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album5Lbl)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAlbum6, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album6Lbl)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(album7Lbl))
                            .addComponent(btnAlbum7, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnAlbum1, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAlbum2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(album1Lbl)
                            .addComponent(album2Lbl)))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnAlbum3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(btnAlbum4, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(album3Lbl)
                            .addComponent(album4Lbl)))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAlbum5, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAlbum6, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAlbum7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(album5Lbl)
                            .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(album6Lbl)
                                .addComponent(album7Lbl)))))
                .addGap(14, 14, 14)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnAlbum8, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAlbum9, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(album8Lbl)
                            .addComponent(album9Lbl)))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnAlbum10, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(btnAlbum11, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(album11Lbl)
                            .addComponent(album10Lbl)))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnAlbum12, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAlbum13, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(album12Lbl)
                            .addComponent(album13Lbl)))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(btnAlbum14, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(album14Lbl)))
                .addGap(0, 7, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

    private void btnArtista1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnArtista1ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarArtista(listaArtistas.get(0));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnArtista1ActionPerformed

    private void btnArtista2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnArtista2ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarArtista(listaArtistas.get(1));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnArtista2ActionPerformed

    private void btnArtista3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnArtista3ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarArtista(listaArtistas.get(2));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnArtista3ActionPerformed

    private void btnArtista4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnArtista4ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarArtista(listaArtistas.get(3));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnArtista4ActionPerformed

    private void btnAlbum1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum1ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(0));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum1ActionPerformed

    private void btnAlbum2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum2ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(1));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum2ActionPerformed

    private void btnAlbum3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum3ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(2));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum3ActionPerformed

    private void btnAlbum4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum4ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(3));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum4ActionPerformed

    private void salirBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salirBtnActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarPanel("inicioSesion");
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_salirBtnActionPerformed

    private void favoritoBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_favoritoBtnActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarPanel("favoritos");
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_favoritoBtnActionPerformed

    private void perfilBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_perfilBtnActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarPanel("perfil");
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_perfilBtnActionPerformed

    private void fotoPerfilBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fotoPerfilBtnActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarPanel("perfil");
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_fotoPerfilBtnActionPerformed

    private void btnArtista7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnArtista7ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarArtista(listaArtistas.get(6));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnArtista7ActionPerformed

    private void btnArtista6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnArtista6ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarArtista(listaArtistas.get(5));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnArtista6ActionPerformed

    private void btnArtista5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnArtista5ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarArtista(listaArtistas.get(4));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnArtista5ActionPerformed

    private void btnAlbum5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum5ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(4));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum5ActionPerformed

    private void btnAlbum6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum6ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(5));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum6ActionPerformed

    private void btnAlbum7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum7ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(6));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum7ActionPerformed

    private void btnAlbum9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum9ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(8));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum9ActionPerformed

    private void btnAlbum8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum8ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(7));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum8ActionPerformed

    private void btnAlbum10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum10ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(9));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum10ActionPerformed

    private void btnAlbum11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum11ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(10));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum11ActionPerformed

    private void btnAlbum12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum12ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(11));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum12ActionPerformed

    private void btnAlbum13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum13ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(12));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum13ActionPerformed

    private void btnAlbum14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlbum14ActionPerformed
        try {
            // TODO add your handling code here:
            frame.mostrarAlbum(listaAlbumes.get(13));
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnAlbum14ActionPerformed

    private void buscarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarBtnActionPerformed
        // TODO add your handling code here:
        try {
            // TODO add your handling code here:
            frame.mostrarPanel("busqueda");
        } catch (NegocioException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_buscarBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel album10Lbl;
    private javax.swing.JLabel album11Lbl;
    private javax.swing.JLabel album12Lbl;
    private javax.swing.JLabel album13Lbl;
    private javax.swing.JLabel album14Lbl;
    private javax.swing.JLabel album1Lbl;
    private javax.swing.JLabel album2Lbl;
    private javax.swing.JLabel album3Lbl;
    private javax.swing.JLabel album4Lbl;
    private javax.swing.JLabel album5Lbl;
    private javax.swing.JLabel album6Lbl;
    private javax.swing.JLabel album7Lbl;
    private javax.swing.JLabel album8Lbl;
    private javax.swing.JLabel album9Lbl;
    private javax.swing.JLabel artista1Lbl;
    private javax.swing.JLabel artista2Lbl;
    private javax.swing.JLabel artista3Lbl;
    private javax.swing.JLabel artista4Lbl;
    private javax.swing.JLabel artista5Lbl;
    private javax.swing.JLabel artista6Lbl;
    private javax.swing.JLabel artista7Lbl;
    private javax.swing.JButton btnAlbum1;
    private javax.swing.JButton btnAlbum10;
    private javax.swing.JButton btnAlbum11;
    private javax.swing.JButton btnAlbum12;
    private javax.swing.JButton btnAlbum13;
    private javax.swing.JButton btnAlbum14;
    private javax.swing.JButton btnAlbum2;
    private javax.swing.JButton btnAlbum3;
    private javax.swing.JButton btnAlbum4;
    private javax.swing.JButton btnAlbum5;
    private javax.swing.JButton btnAlbum6;
    private javax.swing.JButton btnAlbum7;
    private javax.swing.JButton btnAlbum8;
    private javax.swing.JButton btnAlbum9;
    private javax.swing.JButton btnArtista1;
    private javax.swing.JButton btnArtista2;
    private javax.swing.JButton btnArtista3;
    private javax.swing.JButton btnArtista4;
    private javax.swing.JButton btnArtista5;
    private javax.swing.JButton btnArtista6;
    private javax.swing.JButton btnArtista7;
    private javax.swing.JButton buscarBtn;
    private javax.swing.JButton favoritoBtn;
    private javax.swing.JButton fotoPerfilBtn;
    private javax.swing.JLabel holaUserLbl;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JButton perfilBtn;
    private javax.swing.JButton salirBtn;
    // End of variables declaration//GEN-END:variables
}
