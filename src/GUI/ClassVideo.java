/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package GUI;

import Model.MYSQL;
import java.awt.Color;
import java.awt.Cursor;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author Administrator
 */
public class ClassVideo extends javax.swing.JPanel {

    String user_email = "null";

    /**
     * Creates new form addVideo
     */
    public ClassVideo(String user_e) {
        initComponents();
        loadTable();
        user_email = user_e;
        classLoad();
        btnDeleteVideo.setEnabled(false);
    }

    private Map<String, Integer> classMap = new HashMap<>();

    //Load class selector
    private void classLoad() {
        try {
            // Query to fetch data
            ResultSet result = MYSQL.search(
                    "SELECT "
                    + "`class`.`id` AS class_id, "
                    + "`teacher`.`id` AS teacher_id, "
                    + "`teacher`.`fname`, "
                    + "`teacher`.`lname`, "
                    + "`subject`.`subject_name` AS subject_name "
                    + "FROM `class` "
                    + "INNER JOIN `teacher` ON `teacher`.`id` = `class`.`teacher_id` "
                    + "INNER JOIN `subject` ON `subject`.`id` = `class`.`subject_id`"
            );

            comboBoxClass.removeAllItems();
            classMap.clear();

            comboBoxClass.addItem("Select");
            classMap.put("Select", 0);

            while (result.next()) {
                int classId = result.getInt("class_id");
                String teacherName = result.getString("fname") + " " + result.getString("lname");
                String subjectName = result.getString("subject_name");

                String displayValue = teacherName + " (" + subjectName + ")";
                comboBoxClass.addItem(displayValue);
                classMap.put(displayValue, classId);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    //video add
    private void videoAdd() {
        // class
        String selectedClass = (String) comboBoxClass.getSelectedItem();
        int classID = classMap.get(selectedClass);
        String title = textFieldTitle.getText();
        String link = textFieldLink.getText();
        String description = textFieldDescription.getText();

        // Validate 
        if (title == null || title.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Video Title.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else if (link == null || link.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Video Link", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else if (description == null || description.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Video Description", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else if (classID == 0) {
            JOptionPane.showMessageDialog(this, "Please Select Class.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else {

            MYSQL.iud("INSERT INTO `class_video`(`title`,`description`,`link`,`class_id`) VALUES('" + title + "','" + description + "','" + link + "','" + classID + "')");
            comboBoxClass.setSelectedIndex(0);
            textFieldTitle.setText("");
            textFieldLink.setText("");
            textFieldDescription.setText("");
            loadTable();

        }
    }

    //load table
    public void loadTable() {

        DefaultTableModel classVideoTable = (DefaultTableModel) table.getModel();
        classVideoTable.setRowCount(0);

        try {

            ResultSet resultset = MYSQL.search("SELECT * FROM `class_video`INNER JOIN `class` ON `class`.`id` = `class_video`.`class_id` INNER JOIN `teacher` ON `teacher`.`id`"
                    + "= `class`.`teacher_id` INNER JOIN `subject` ON `subject`.`id` = `class`.`subject_id` ");

            while (resultset.next()) {
                Vector v = new Vector();
                v.add(resultset.getString("class_video.id"));
                v.add(resultset.getString("class_video.title"));
                v.add(resultset.getString("subject.subject_name"));
                v.add(resultset.getString("teacher.fname") + " " + resultset.getString("teacher.lname"));
                v.add(resultset.getString("class_video.description"));
                v.add(resultset.getString("class_video.link"));

                classVideoTable.addRow(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    //video delete
    private void videoDelete(String id) {
        int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this video?", "Delete video", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                MYSQL.iud("DELETE FROM `class_video` WHERE `id` = '" + id + "' ");
                JOptionPane.showMessageDialog(null, "VIdeo deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadTable();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error deleting VIdeo: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    //Load Jasper
    private void loadJasper() {
        try {
            String path = "src/Report/VideoList.jasper";

            JRTableModelDataSource dataSource = new JRTableModelDataSource(table.getModel());
            JasperPrint jasperPrint = JasperFillManager.fillReport(path, null, dataSource);
            JasperViewer.viewReport(jasperPrint, false);

        } catch (Exception e) {
            System.out.println(e);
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
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        textFieldTitle = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel6 = new javax.swing.JLabel();
        comboBoxClass = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        textFieldLink = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        textFieldDescription = new javax.swing.JTextField();
        btnAddVideo = new javax.swing.JButton();
        btnDeleteVideo = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(111, 129, 151));
        jPanel1.setPreferredSize(new java.awt.Dimension(798, 50));

        jLabel1.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Video Upload");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(366, 366, 366)
                .addComponent(jLabel1)
                .addContainerGap(443, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(234, 234, 234));

        jTextField1.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resources/search (2).png"))); // NOI18N
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel3MouseExited(evt);
            }
        });

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Id", "Title", "Subject", "Teacher Name", "Description", "Link"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table.setSelectionBackground(new java.awt.Color(61, 169, 255));
        table.setSelectionForeground(new java.awt.Color(255, 255, 255));
        table.getTableHeader().setReorderingAllowed(false);
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table);
        if (table.getColumnModel().getColumnCount() > 0) {
            table.getColumnModel().getColumn(0).setMinWidth(30);
            table.getColumnModel().getColumn(0).setMaxWidth(30);
        }

        jPanel3.setBackground(new java.awt.Color(245, 245, 245));

        jLabel2.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel2.setText("Video title");

        textFieldTitle.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        textFieldTitle.setForeground(new java.awt.Color(102, 102, 102));

        jLabel5.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 18)); // NOI18N
        jLabel5.setText("Add a new Class Video");

        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));

        jLabel6.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel6.setText("Select class");

        comboBoxClass.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        comboBoxClass.setForeground(new java.awt.Color(102, 102, 102));

        jLabel8.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel8.setText("Embeded Link here");

        textFieldLink.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        textFieldLink.setForeground(new java.awt.Color(102, 102, 102));

        jLabel9.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel9.setText("Short description about video");

        textFieldDescription.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        textFieldDescription.setForeground(new java.awt.Color(102, 102, 102));

        btnAddVideo.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        btnAddVideo.setForeground(new java.awt.Color(102, 102, 102));
        btnAddVideo.setText("Submit");
        btnAddVideo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddVideoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel6)
                        .addComponent(jLabel5)
                        .addComponent(jLabel2)
                        .addComponent(textFieldTitle)
                        .addComponent(jSeparator2)
                        .addComponent(comboBoxClass, 0, 310, Short.MAX_VALUE)
                        .addComponent(jLabel8)
                        .addComponent(textFieldLink)
                        .addComponent(jLabel9)
                        .addComponent(textFieldDescription))
                    .addComponent(btnAddVideo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(textFieldTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(textFieldLink, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(textFieldDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboBoxClass, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(82, 82, 82)
                .addComponent(btnAddVideo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnDeleteVideo.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        btnDeleteVideo.setForeground(new java.awt.Color(255, 0, 0));
        btnDeleteVideo.setText("Remove a video");
        btnDeleteVideo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteVideoActionPerformed(evt);
            }
        });

        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resources/PrintReport.png"))); // NOI18N
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator1)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnDeleteVideo)
                                .addGap(18, 18, 18)
                                .addComponent(jButton4)
                                .addGap(0, 341, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jTextField1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel3))
                            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnDeleteVideo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel3)
                    .addComponent(jButton4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(15, 15, 15))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 354, Short.MAX_VALUE)
                        .addGap(55, 55, 55))))
        );

        add(jPanel2, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseEntered
        jLabel3.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        jLabel3.setBackground(Color.gray);
    }//GEN-LAST:event_jLabel3MouseEntered

    private void jLabel3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseExited
        jLabel3.setCursor(Cursor.getDefaultCursor());
        jLabel3.setBackground(Color.white);
    }//GEN-LAST:event_jLabel3MouseExited


    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked

        if (evt.getClickCount() == 1) {
            btnDeleteVideo.setEnabled(true);
        }

        if (evt.getClickCount() == 2) {
            int selectedRow = table.getSelectedRow();

            String id = String.valueOf(table.getValueAt(selectedRow, 0));
            String title = String.valueOf(table.getValueAt(selectedRow, 1));
            String subject = String.valueOf(table.getValueAt(selectedRow, 2));
            String description = String.valueOf(table.getValueAt(selectedRow, 3));
            String link = String.valueOf(table.getValueAt(selectedRow, 4));

            ClassVideoEdit editclassVideoFrame = new ClassVideoEdit(id, title, subject, description, link, user_email);
            editclassVideoFrame.setVisible(true);

        }

    }//GEN-LAST:event_tableMouseClicked

    private void btnAddVideoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddVideoActionPerformed
        videoAdd();
    }//GEN-LAST:event_btnAddVideoActionPerformed

    private void btnDeleteVideoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteVideoActionPerformed
        int selectedRow = table.getSelectedRow();
        String id = String.valueOf(table.getValueAt(selectedRow, 0));
        videoDelete(id);
    }//GEN-LAST:event_btnDeleteVideoActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        loadJasper();
    }//GEN-LAST:event_jButton4ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddVideo;
    private javax.swing.JButton btnDeleteVideo;
    private javax.swing.JComboBox<String> comboBoxClass;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTable table;
    private javax.swing.JTextField textFieldDescription;
    private javax.swing.JTextField textFieldLink;
    private javax.swing.JTextField textFieldTitle;
    // End of variables declaration//GEN-END:variables
}
