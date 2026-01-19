package com.inventario.vista;

import javax.swing.*;
import java.awt.*;
import com.inventario.excepciones.LoginException;
import com.inventario.modelo.Usuario;
import com.inventario.servicio.ServicioAutenticacion;

public class VentanaLogin extends JFrame {
    private static final long serialVersionUID = 1L;
    private JTextField txtUsuario;
    private JPasswordField txtClave;
    private JButton btnIngresar;
    private JButton btnSalir;
    private ServicioAutenticacion servicioAuth;
    
    public VentanaLogin() {
        servicioAuth = new ServicioAutenticacion();
        inicializarComponentes();
    }
    
    private void inicializarComponentes() {
        setTitle("Sistema de Gestión de Inventario - Login");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Panel principal con diseño moderno
        JPanel panelPrincipal = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Fondo degradado
                Color color1 = new Color(31, 97, 141);
                Color color2 = new Color(52, 152, 219);
                GradientPaint gp = new GradientPaint(0, 0, color1, getWidth(), getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panelPrincipal.setLayout(new GridBagLayout());
        
        // Panel de login (tarjeta blanca)
        JPanel panelLogin = new JPanel();
        panelLogin.setLayout(new BoxLayout(panelLogin, BoxLayout.Y_AXIS));
        panelLogin.setBackground(Color.WHITE);
        panelLogin.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(40, 40, 40, 40)
        ));
        panelLogin.setPreferredSize(new Dimension(350, 400));
        
        // Icono
        JLabel lblIcono = new JLabel("🔐");
        lblIcono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 60));
        lblIcono.setForeground(new Color(41, 128, 185));
        lblIcono.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Título
        JLabel lblTitulo = new JLabel("INICIO DE SESIÓN");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(44, 62, 80));
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblSubtitulo = new JLabel("Sistema de Gestión de Inventario");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitulo.setForeground(new Color(127, 140, 141));
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panelLogin.add(lblIcono);
        panelLogin.add(Box.createRigidArea(new Dimension(0, 15)));
        panelLogin.add(lblTitulo);
        panelLogin.add(Box.createRigidArea(new Dimension(0, 5)));
        panelLogin.add(lblSubtitulo);
        panelLogin.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Campo Usuario
        JPanel panelUsuario = new JPanel();
        panelUsuario.setLayout(new BorderLayout());
        panelUsuario.setBackground(Color.WHITE);
        panelUsuario.setMaximumSize(new Dimension(280, 60));
        
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblUsuario.setForeground(new Color(52, 73, 94));
        
        txtUsuario = new JTextField();
        txtUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsuario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        txtUsuario.setBackground(new Color(248, 248, 248));
        
        panelUsuario.add(lblUsuario, BorderLayout.NORTH);
        panelUsuario.add(txtUsuario, BorderLayout.CENTER);
        
        // Campo Contraseña
        JPanel panelClave = new JPanel();
        panelClave.setLayout(new BorderLayout());
        panelClave.setBackground(Color.WHITE);
        panelClave.setMaximumSize(new Dimension(280, 60));
        
        JLabel lblClave = new JLabel("Contraseña:");
        lblClave.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblClave.setForeground(new Color(52, 73, 94));
        
        txtClave = new JPasswordField();
        txtClave.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtClave.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        txtClave.setBackground(new Color(248, 248, 248));
        txtClave.setEchoChar('•');
        
        panelClave.add(lblClave, BorderLayout.NORTH);
        panelClave.add(txtClave, BorderLayout.CENTER);
        
        // Campos de prueba
        JLabel lblCredenciales = new JLabel("<html><center>Credenciales de prueba:<br>Usuario: admin | Contraseña: admin123</center></html>");
        lblCredenciales.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        lblCredenciales.setForeground(new Color(149, 165, 166));
        lblCredenciales.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(1, 2, 15, 0));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setMaximumSize(new Dimension(280, 45));
        
        btnIngresar = new JButton("INGRESAR");
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setBackground(new Color(46, 204, 113));
        btnIngresar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnIngresar.setFocusPainted(false);
        btnIngresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnIngresar.addActionListener(e -> realizarLogin());
        
        btnSalir = new JButton("SALIR");
        btnSalir.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setBackground(new Color(231, 76, 60));
        btnSalir.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnSalir.setFocusPainted(false);
        btnSalir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSalir.addActionListener(e -> System.exit(0));
        
        // Efectos hover
        agregarEfectoHover(btnIngresar, new Color(39, 174, 96), new Color(46, 204, 113));
        agregarEfectoHover(btnSalir, new Color(192, 57, 43), new Color(231, 76, 60));
        
        panelBotones.add(btnIngresar);
        panelBotones.add(btnSalir);
        
        // Agregar componentes al panel login
        panelLogin.add(panelUsuario);
        panelLogin.add(Box.createRigidArea(new Dimension(0, 15)));
        panelLogin.add(panelClave);
        panelLogin.add(Box.createRigidArea(new Dimension(0, 10)));
        panelLogin.add(lblCredenciales);
        panelLogin.add(Box.createRigidArea(new Dimension(0, 25)));
        panelLogin.add(panelBotones);
        
        // Agregar panel login al principal
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelPrincipal.add(panelLogin, gbc);
        
        // Configurar Enter para login
        getRootPane().setDefaultButton(btnIngresar);
        
        setContentPane(panelPrincipal);
    }
    
    private void agregarEfectoHover(JButton boton, Color hoverColor, Color normalColor) {
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(hoverColor);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(normalColor);
            }
        });
    }
    
    private void realizarLogin() {
        String usuario = txtUsuario.getText().trim();
        String clave = new String(txtClave.getPassword());
        
        try {
            // HU01 - Funcional: Autenticación con excepción personalizada
            Usuario usuarioAutenticado = servicioAuth.autenticar(usuario, clave);
            
            JOptionPane.showMessageDialog(this,
                "¡Bienvenido " + usuarioAutenticado.getNombre() + "!",
                "Autenticación Exitosa",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Cerrar login y abrir menú principal
            dispose();
            VentanaMenuPrincipal menu = new VentanaMenuPrincipal(usuarioAutenticado.getNombre());
            menu.setVisible(true);
            
        } catch (LoginException ex) {
            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Error de Autenticación",
                JOptionPane.ERROR_MESSAGE);
            txtClave.setText("");
            txtUsuario.requestFocus();
        }
    }
}