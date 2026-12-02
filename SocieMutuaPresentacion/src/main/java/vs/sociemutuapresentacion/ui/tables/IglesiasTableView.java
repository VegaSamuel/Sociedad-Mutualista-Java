package vs.sociemutuapresentacion.ui.tables;

import java.awt.Color;
import java.awt.Frame;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import vs.sociemutuadominio.interfaces.IIglesiaRepository;
import vs.sociemutuadominio.interfaces.ISocioRepository;
import vs.sociemutuadominio.models.Iglesia;
import vs.sociemutuadominio.models.Socio;
import vs.sociemutuadto.dto.IglesiaDTO;
import vs.sociemutuadto.mapper.IglesiaDTOMapper;
import vs.sociemutuadto.mapper.SocioDTOMapper;
import vs.sociemutuapersistencia.persistence.IglesiaRepositoryImpl;
import vs.sociemutuapersistencia.persistence.SocioRepositoryImpl;
import vs.sociemutuapresentacion.enums.Operations;
import vs.sociemutuapresentacion.ui.IglesiaView;
import vs.sociemutuapresentacion.utils.TableManager;

/**
 * Esta clase muestra las tablas de cualquiera de las entidades.
 * @author Samuel Vega
 */
public class IglesiasTableView extends javax.swing.JDialog {
    private final TableManager tm;
    private final IIglesiaRepository iglesiaRepo;
    private final ISocioRepository socioRepo;
    private final List<IglesiaDTO> iglesias;
    private final List<IglesiaDTO> filtradas;

    /**
     * Creates new form IglesiasListView
     * @param parent Ventana que abrio este cuadro.
     * @param modal Si bloquea otras ventanas o no.
     */
    public IglesiasTableView(Frame parent, boolean modal) {
        super(parent, modal);
        this.tm = new TableManager();
        this.iglesiaRepo = new IglesiaRepositoryImpl();
        this.socioRepo = new SocioRepositoryImpl();
        this.iglesias = new ArrayList<>();
        this.filtradas = new ArrayList<>();

        initComponents();
        
        this.lblInfo.setText("Todas las iglesias");
        this.cbxSearchOptions.setSelectedItem("");
        this.ObtenerIglesias();
        this.btnEditar.setEnabled(false);
        this.btnReset.setVisible(false);
        this.configurarDesign();
    }
    
    private void configurarDesign() {
        this.iglesiaTable.putClientProperty("JTable.showHorizontalLines", true);
        this.iglesiaTable.putClientProperty("JTable.style", "showContentLines: true; alternateRowColor: true; selectionArc: 15;");
        this.iglesiaTable.putClientProperty("JComponent.arc", 10);
        this.iglesiaTable.setGridColor(new java.awt.Color(70, 70, 70));
        
        this.iglesiaTable.setRowHeight(30);
        
        this.iglesiaTable.getTableHeader().setBackground(new java.awt.Color(50, 53, 55));
        this.iglesiaTable.getTableHeader().setForeground(Color.WHITE);
        this.iglesiaTable.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        
        this.jScrollPane1.putClientProperty("JComponent.arc", 20);
        this.jScrollPane1.putClientProperty("Component.focusWidth", 0);
        this.jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(70, 70, 70), 1));
        
        this.btnReset.putClientProperty("JButton.buttonType", "toolBarButton");
        this.btnReset.putClientProperty("Component.focusWidth", 0);
        this.btnReset.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(60, 63, 65), 1));
        
        this.txtSearch.putClientProperty("FlatLaf.style", "arc: 10;");
        this.cbxSearchOptions.putClientProperty("JComboBox.buttonStyle", "toolBarButton");
        this.cbxSearchOptions.putClientProperty("Component.focusWidth", 0);
        this.cbxSearchOptions.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(70, 70, 70), 1));
    }
    
    private boolean verificarSeleccionTabla() {
        return this.iglesiaTable.getSelectedRowCount() != 0;
    }
    
    private boolean verificarCamposBusqueda() {
        if(this.cbxSearchOptions.getSelectedItem().toString().isEmpty()) {
            this.mostrarInfo("No ha seleccionado ninguna opción de búsqueda.", "Datos insuficientes");
            return false;
        }
        
        if(this.txtSearch.getText().trim().isEmpty()) {
            this.mostrarInfo("No ha escrito lo que desea buscar.", "Datos insuficientes");
            return false;
        }
        
        return true;
    }
    
    private void ObtenerIglesias() {
        this.iglesias.clear();
        
        for (Iglesia iglesia : iglesiaRepo.obtenerTodos()) {
            this.iglesias.add(IglesiaDTOMapper.toDto(iglesia));
        }
        
        tm.cargarDatosEnTabla(this.iglesiaTable, "iglesias", iglesias);
    }
    
    private void FiltrarIglesias(String filtro, String busqueda) {     
        switch(filtro) {
            case "Iglesia" -> {
                for (IglesiaDTO iglesia : iglesias) {
                    if(iglesia.getNombre().toLowerCase().contains(busqueda.toLowerCase())) {
                        filtradas.add(iglesia);
                    }
                }
            }
            case "Pastor" -> {
                for (IglesiaDTO iglesia : iglesias) {
                    if(iglesia.getPastor().toLowerCase().contains(busqueda.toLowerCase())) {
                        filtradas.add(iglesia);
                    }
                }
            }
        }
        
        tm.cargarDatosEnTabla(this.iglesiaTable, "iglesias", filtradas);
    }
    
     /**
     * Muestra informacion en la pantalla.
     * @param info Mensaje a mostrar.
     * @param motivo De donde viene la informacion (Se muestra en cabecera).
     */
    private void mostrarInfo(String info, String motivo) {
        JOptionPane.showMessageDialog(
                this, 
                info,
                "Tabla de Iglesias | " + motivo,
                JOptionPane.INFORMATION_MESSAGE
            );
    }
    
    private void resetearBusqueda() {
        this.cbxSearchOptions.setSelectedIndex(0);
        this.txtSearch.setText("");
        this.lblInfo.setText("Todas las iglesias");
        this.ObtenerIglesias();
        this.btnReset.setVisible(false);
        this.filtradas.clear();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        iglesiaTable = new javax.swing.JTable();
        btnAgregar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        txtSearch = new javax.swing.JTextField();
        cbxSearchOptions = new javax.swing.JComboBox<>();
        btnBuscar = new javax.swing.JButton();
        lblInfo = new javax.swing.JLabel();
        btnReset = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Tabla de Iglesias");

        iglesiaTable.setModel(new javax.swing.table.DefaultTableModel(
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
        iglesiaTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                iglesiaTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(iglesiaTable);

        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);

        btnEditar.setText("Editar");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnBack.setText("Volver");
        btnBack.addActionListener(this::btnBackActionPerformed);

        cbxSearchOptions.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Iglesia", "Pastor" }));

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        lblInfo.setText("jLabel1");

        btnReset.setText("x");
        btnReset.addActionListener(this::btnResetActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 688, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnBack)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAgregar))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lblInfo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnReset)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnBuscar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbxSearchOptions, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbxSearchOptions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar)
                    .addComponent(lblInfo)
                    .addComponent(btnReset))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 324, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregar)
                    .addComponent(btnEditar)
                    .addComponent(btnBack))
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    private void iglesiaTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_iglesiaTableMouseClicked
        if(this.verificarSeleccionTabla()) {
            this.btnEditar.setEnabled(true);
        }
    }//GEN-LAST:event_iglesiaTableMouseClicked

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        IglesiaDTO iglesia;
        
        if(this.filtradas.isEmpty()) 
            iglesia = this.iglesias.get(this.iglesiaTable.getSelectedRow());
        else 
            iglesia = this.filtradas.get(this.iglesiaTable.getSelectedRow());
        
        for (Socio socio : socioRepo.obtenerTodosPorIglesia(iglesia.getId())) {
            iglesia.addSocio(SocioDTOMapper.toDto(socio));
        }
        
        IglesiaView iv = new IglesiaView(JOptionPane.getFrameForComponent(this), true, iglesia, Operations.ACTUALIZAR);
        iv.setLocationRelativeTo(this);
        iv.setVisible(true);
        this.ObtenerIglesias();
        resetearBusqueda();
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        IglesiaView iv = new IglesiaView(JOptionPane.getFrameForComponent(this), true, new IglesiaDTO(), Operations.AGREGAR);
        iv.setLocationRelativeTo(this);
        iv.setVisible(true);
        resetearBusqueda();
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        if(this.verificarCamposBusqueda()) {
            String filtro = this.cbxSearchOptions.getSelectedItem().toString();
            String busqueda = this.txtSearch.getText();
            this.lblInfo.setText("Búsqueda de Iglesia por " + filtro + ": " + busqueda);
            this.FiltrarIglesias(filtro, busqueda);
            this.btnReset.setVisible(true);
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        this.resetearBusqueda();
    }//GEN-LAST:event_btnResetActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnReset;
    private javax.swing.JComboBox<String> cbxSearchOptions;
    private javax.swing.JTable iglesiaTable;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
