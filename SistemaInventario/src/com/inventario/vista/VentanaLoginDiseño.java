package com.inventario.vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import com.inventario.excepciones.LoginException;
import com.inventario.modelo.Usuario;
import com.inventario.servicio.ServicioAutenticacion;

public class VentanaLoginDiseño extends JFrame {
    private static final long serialVersionUID = 1L;
    private JTextField txtUsuario;
    private JPasswordField txtClave;
    private JButton btnIngresar;
    private JButton btnCancelar;
    private ServicioAutenticacion servicioAuth;
    
    public VentanaLoginDiseño() {
        servicioAuth = new ServicioAutenticacion();
        inicializarComponentes();
    }
    
    private void inicializarComponentes() {
        setTitle("Sistema de Gestión de Inventario");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Panel principal con degradado
        JPanel panelPrincipal = new JPanel() {
            private static final long serialVersionUID = 1L;
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(41, 128, 185);
                Color color2 = new Color(109, 213, 250);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        panelPrincipal.setLayout(new GridBagLayout());
        
        // Panel de login central
        JPanel panelLogin = new JPanel();
        panelLogin.setLayout(new BoxLayout(panelLogin, BoxLayout.Y_AXIS));
        panelLogin.setBackground(Color.WHITE);
        panelLogin.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(40, 50, 40, 50)
        ));
        panelLogin.setPreferredSize(new Dimension(400, 500));
        
        // Icono
        JPanel panelIcono = new JPanel();
        panelIcono.setLayout(new FlowLayout(FlowLayout.CENTER));
        panelIcono.setBackground(Color.WHITE);
        
        JLabel lblIcono = new JLabel("👤");
        lblIcono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 80));
        lblIcono.setForeground(new Color(41, 128, 185));
        panelIcono.add(lblIcono);
        
        // Título
        JLabel lblTitulo = new JLabel("Inicio de Sesión");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(44, 62, 80));
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblSubtitulo = new JLabel("Sistema de Gestión de Inventario");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitulo.setForeground(new Color(127, 140, 141));
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panelLogin.add(panelIcono);
        panelLogin.add(Box.createRigidArea(new Dimension(0, 10)));
        panelLogin.add(lblTitulo);
        panelLogin.add(Box.createRigidArea(new Dimension(0, 5)));
        panelLogin.add(lblSubtitulo);
        panelLogin.add(Box.createRigidArea(new Dimension(0, 40)));
        
        // Campo de usuario
        JPanel panelUsuario = new JPanel();
        panelUsuario.setLayout(new BorderLayout(10, 5));
        panelUsuario.setBackground(Color.WHITE);
        panelUsuario.setMaximumSize(new Dimension(300, 70));
        
        JLabel lblUsuario = new JLabel("Usuario");
        lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblUsuario.setForeground(new Color(52, 73, 94));
        
        txtUsuario = new JTextField();
        txtUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsuario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        txtUsuario.setPreferredSize(new Dimension(300, 45));
        
        // Placeholder
        txtUsuario.setForeground(Color.GRAY);
        txtUsuario.setText("Ingrese su usuario");
        txtUsuario.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (txtUsuario.getText().equals("Ingrese su usuario")) {
                    txtUsuario.setText("");
                    txtUsuario.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (txtUsuario.getText().isEmpty()) {
                    txtUsuario.setForeground(Color.GRAY);
                    txtUsuario.setText("Ingrese su usuario");
                }
            }
        });
        
        panelUsuario.add(lblUsuario, BorderLayout.NORTH);
        panelUsuario.add(txtUsuario, BorderLayout.CENTER);
        
        // Campo de contraseña
        JPanel panelClave = new JPanel();
        panelClave.setLayout(new BorderLayout(10, 5));
        panelClave.setBackground(Color.WHITE);
        panelClave.setMaximumSize(new Dimension(300, 70));
        
        JLabel lblClave = new JLabel("Contraseña");
        lblClave.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblClave.setForeground(new Color(52, 73, 94));
        
        txtClave = new JPasswordField();
        txtClave.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtClave.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        txtClave.setPreferredSize(new Dimension(300, 45));
        txtClave.setEchoChar('•');
        
        panelClave.add(lblClave, BorderLayout.NORTH);
        panelClave.add(txtClave, BorderLayout.CENTER);
        
        panelLogin.add(panelUsuario);
        panelLogin.add(Box.createRigidArea(new Dimension(0, 20)));
        panelLogin.add(panelClave);
        panelLogin.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Botón Ingresar
        btnIngresar = new JButton("INGRESAR");
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setBackground(new Color(46, 204, 113));
        btnIngresar.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        btnIngresar.setFocusPainted(false);
        btnIngresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnIngresar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnIngresar.setMaximumSize(new Dimension(300, 45));
        
        btnIngresar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnIngresar.setBackground(new Color(39, 174, 96));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnIngresar.setBackground(new Color(46, 204, 113));
            }
        });
        
        btnIngresar.addActionListener(e -> intentarLogin());
        
        // Botón Cancelar
        btnCancelar = new JButton("CANCELAR");
        btnCancelar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnCancelar.setForeground(new Color(127, 140, 141));
        btnCancelar.setBackground(Color.WHITE);
        btnCancelar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        btnCancelar.setFocusPainted(false);
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCancelar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnCancelar.setMaximumSize(new Dimension(300, 40));
        
        btnCancelar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnCancelar.setBackground(new Color(236, 240, 241));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnCancelar.setBackground(Color.WHITE);
            }
        });
        
        btnCancelar.addActionListener(e -> System.exit(0));
        
        panelLogin.add(btnIngresar);
        panelLogin.add(Box.createRigidArea(new Dimension(0, 15)));
        panelLogin.add(btnCancelar);
        panelLogin.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Texto de ayuda
        JLabel lblAyuda = new JLabel("<html><center>Usuario: admin | Contraseña: admin123</center></html>");
        lblAyuda.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblAyuda.setForeground(new Color(149, 165, 166));
        lblAyuda.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelLogin.add(lblAyuda);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelPrincipal.add(panelLogin, gbc);
        
        add(panelPrincipal);
    }
    
    private void intentarLogin() {
        String usuario = txtUsuario.getText();
        
        if (usuario.equals("Ingrese su usuario")) {
            usuario = "";
        }
        
        String clave = new String(txtClave.getPassword());
        
        try {
            Usuario usuarioAutenticado = servicioAuth.autenticar(usuario, clave);
            
            JOptionPane.showMessageDialog(this,
                "¡Bienvenido, " + usuarioAutenticado.getNombre() + "!\nAcceso concedido al sistema.",
                "Login Exitoso",
                JOptionPane.INFORMATION_MESSAGE);
            
            dispose();
            VentanaMenuPrincipal menu = new VentanaMenuPrincipal(usuarioAutenticado.getNombre());
            menu.setVisible(true);
            
        } catch (LoginException ex) {
            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Error de Autenticación",
                JOptionPane.ERROR_MESSAGE);
            txtClave.setText("");
        }
    }
}