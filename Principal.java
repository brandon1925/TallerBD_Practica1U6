public class Principal extends javax.swing.JFrame {

    public Principal() {
        initComponents();
        setTitle("Sistema de Gestión — Pedidos Cliente");
        setLocationRelativeTo(null); // Centrar ventana
    }
    private void initComponents() {

        jPanelFondo = new javax.swing.JPanel();
        jLabelTitulo = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        menuArchivo = new javax.swing.JMenu();
        menuSalir = new javax.swing.JMenuItem();
        menuOperaciones = new javax.swing.JMenu();
        menuAgregar = new javax.swing.JMenu();
        mAgregarCliente = new javax.swing.JMenuItem();
        mAgregarProducto = new javax.swing.JMenuItem();
        mAgregarPedido = new javax.swing.JMenuItem();
        menuConsultar = new javax.swing.JMenu();
        mConsultarClientes = new javax.swing.JMenuItem();
        mConsultarProductos = new javax.swing.JMenuItem();
        mConsultarPedidos = new javax.swing.JMenuItem();
        menuActualizar = new javax.swing.JMenu();
        mActualizarCliente = new javax.swing.JMenuItem();
        mActualizarProducto = new javax.swing.JMenuItem();
        menuEliminar = new javax.swing.JMenu();
        mEliminarCliente = new javax.swing.JMenuItem();
        mEliminarProducto = new javax.swing.JMenuItem();
        mEliminarPedido = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 600));

        // === PANEL DE FONDO ===
        jPanelFondo.setBackground(new java.awt.Color(240, 240, 240));

        jLabelTitulo.setFont(new java.awt.Font("Segoe UI", 1, 26));
        jLabelTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTitulo.setText("Sistema de Gestión de Pedidos");

        javax.swing.GroupLayout jPanelFondoLayout = new javax.swing.GroupLayout(jPanelFondo);
        jPanelFondo.setLayout(jPanelFondoLayout);
        jPanelFondoLayout.setHorizontalGroup(
            jPanelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabelTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE)
        );
        jPanelFondoLayout.setVerticalGroup(
            jPanelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFondoLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabelTitulo)
                .addContainerGap(540, Short.MAX_VALUE))
        );

        // ============================
        //           MENÚS
        // ============================

        // --- Archivo ---
        menuArchivo.setText("Archivo");

        menuSalir.setText("Salir");
        menuSalir.addActionListener(evt -> System.exit(0));
        menuArchivo.add(menuSalir);

        jMenuBar1.add(menuArchivo);

        // --- Operaciones ---
        menuOperaciones.setText("Operaciones");

        // SUBMENÚ: Agregar
        menuAgregar.setText("Agregar");

        mAgregarCliente.setText("Cliente");
        menuAgregar.add(mAgregarCliente);
        mAgregarCliente.setText("Cliente");
        mAgregarCliente.addActionListener(evt -> new AGCL().setVisible(true));

        mAgregarProducto.setText("Producto");
        menuAgregar.add(mAgregarProducto);

        mAgregarPedido.setText("Pedido");
        menuAgregar.add(mAgregarPedido);

        menuOperaciones.add(menuAgregar);

        // SUBMENÚ: Consultar
        menuConsultar.setText("Consultar");

        mConsultarClientes.setText("Clientes");
        menuConsultar.add(mConsultarClientes);

        mConsultarProductos.setText("Productos");
        menuConsultar.add(mConsultarProductos);

        mConsultarPedidos.setText("Pedidos");
        menuConsultar.add(mConsultarPedidos);

        menuOperaciones.add(menuConsultar);

        // SUBMENÚ: Actualizar
        menuActualizar.setText("Actualizar");

        mActualizarCliente.setText("Cliente");
        menuActualizar.add(mActualizarCliente);

        mActualizarProducto.setText("Producto");
        menuActualizar.add(mActualizarProducto);

        menuOperaciones.add(menuActualizar);

        // SUBMENÚ: Eliminar
        menuEliminar.setText("Eliminar");

        mEliminarCliente.setText("Cliente");
        menuEliminar.add(mEliminarCliente);

        mEliminarProducto.setText("Producto");
        menuEliminar.add(mEliminarProducto);

        mEliminarPedido.setText("Pedido");
        menuEliminar.add(mEliminarPedido);

        menuOperaciones.add(menuEliminar);

        jMenuBar1.add(menuOperaciones);

        setJMenuBar(jMenuBar1);

        // --- Layout principal ---
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanelFondo, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanelFondo, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );

        pack();
    }

    public static void main(String args[]) {
        try {
            javax.swing.UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {}
        
        java.awt.EventQueue.invokeLater(() -> {
            new Principal().setVisible(true);
        });
    }

    // Variables
    private javax.swing.JPanel jPanelFondo;
    private javax.swing.JLabel jLabelTitulo;
    private javax.swing.JMenuBar jMenuBar1;

    private javax.swing.JMenu menuArchivo;
    private javax.swing.JMenuItem menuSalir;

    private javax.swing.JMenu menuOperaciones;

    private javax.swing.JMenu menuAgregar;
    private javax.swing.JMenuItem mAgregarCliente;
    private javax.swing.JMenuItem mAgregarProducto;
    private javax.swing.JMenuItem mAgregarPedido;

    private javax.swing.JMenu menuConsultar;
    private javax.swing.JMenuItem mConsultarClientes;
    private javax.swing.JMenuItem mConsultarProductos;
    private javax.swing.JMenuItem mConsultarPedidos;

    private javax.swing.JMenu menuActualizar;
    private javax.swing.JMenuItem mActualizarCliente;
    private javax.swing.JMenuItem mActualizarProducto;

    private javax.swing.JMenu menuEliminar;
    private javax.swing.JMenuItem mEliminarCliente;
    private javax.swing.JMenuItem mEliminarProducto;
    private javax.swing.JMenuItem mEliminarPedido;
}
