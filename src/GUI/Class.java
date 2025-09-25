package GUI;

import Model.MYSQL;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.sql.ResultSet;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author shalon
 */
public class Class extends javax.swing.JPanel {

    public Class() {
        initComponents();
        tableLoad();

    }

    // Table load 
    private void tableLoad() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        String serchText = serchField.getText();

        try {
            // query
            String query = "SELECT "
                    + "`class`.*, "
                    + "`teacher`.`fname` AS teacher_fname, "
                    + "`teacher`.`lname` AS teacher_lname, "
                    + "`teacher`.`nic` AS teacher_nic, "
                    + "`teacher`.`mobile` AS teacher_mobile, "
                    + "`teacher`.`email` AS teacher_email, "
                    + "`subject`.`subject_name` AS subject_subject_name, "
                    + "`subject`.`description` AS subject_subject_description, "
                    + "`date`.`date_name` AS date_date_name, "
                    + "`student_grade`.`grade` AS student_grade_grade "
                    + "FROM `class` "
                    + "INNER JOIN `teacher` ON `teacher`.`id` = `class`.`teacher_id` "
                    + "INNER JOIN `subject` ON `subject`.`id` = `class`.`subject_id` "
                    + "INNER JOIN `date` ON `date`.`id` = `class`.`date_id` "
                    + "INNER JOIN `student_grade` ON `student_grade`.`id` = `class`.`student_grade_id`";

            //search filter
            if (!serchText.isEmpty()) {
                query += " WHERE "
                        + "teacher.fname LIKE '%" + serchText + "%' "
                        + "OR teacher.lname LIKE '%" + serchText + "%' "
                        + "OR date.date_name LIKE '%" + serchText + "%'"
                        + "OR subject.subject_name LIKE '%" + serchText + "%'";
            }

            // Order results
            query += " ORDER BY `class`.`id` ASC;";

            // Execute the query
            ResultSet result = MYSQL.search(query);

            // result set
            while (result.next()) {
                String id = result.getString("id");
                String teacher = result.getString("teacher_fname") + " - " + result.getString("teacher_lname");
                String subject = result.getString("subject_subject_name");
                String startTime = result.getString("start_time");
                String endTime = result.getString("end_time");
                String day = result.getString("date_date_name");
                String grade = result.getString("student_grade_grade");
                String classFee = result.getString("class_fee");

                // able model
                model.addRow(new Object[]{id, teacher, subject, startTime, endTime, day, grade, classFee});
            }

            // Set  to the table
            table.setModel(model);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    //Load Jasper
    private void loadJasper() {
        try {
            String path = "src/Report/ClassList.jasper";

            JRTableModelDataSource dataSource = new JRTableModelDataSource(table.getModel());
            JasperPrint jasperPrint = JasperFillManager.fillReport(path, null, dataSource);
            JasperViewer.viewReport(jasperPrint, false);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        serchField = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        btnAddClass = new javax.swing.JButton();
        btnAttendance = new javax.swing.JButton();
        printReport = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(111, 129, 151));
        jPanel1.setPreferredSize(new java.awt.Dimension(846, 50));

        jLabel1.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Class");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(557, 557, 557)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        serchField.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        serchField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                serchFieldKeyReleased(evt);
            }
        });

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resources/search (2).png"))); // NOI18N
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel3MouseExited(evt);
            }
        });

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "id", "Teacher", "Subject", "Start Time", "End Time", "Day", "Grade", "Class Fee"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table);

        btnAddClass.setBackground(new java.awt.Color(28, 55, 91));
        btnAddClass.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        btnAddClass.setForeground(new java.awt.Color(255, 255, 255));
        btnAddClass.setText("Add a new class");
        btnAddClass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnAddClassMouseClicked(evt);
            }
        });
        btnAddClass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddClassActionPerformed(evt);
            }
        });

        btnAttendance.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        btnAttendance.setForeground(new java.awt.Color(102, 102, 102));
        btnAttendance.setText(" Attendance Details");
        btnAttendance.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnAttendanceMouseClicked(evt);
            }
        });
        btnAttendance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAttendanceActionPerformed(evt);
            }
        });

        printReport.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resources/PrintReport.png"))); // NOI18N
        printReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printReportActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(83, 83, 83)
                        .addComponent(btnAttendance)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnAddClass)
                        .addGap(28, 28, 28)
                        .addComponent(printReport)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(serchField, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addGap(230, 230, 230))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jSeparator1)))
                .addGap(12, 12, 12))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1007, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(105, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(printReport, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(serchField, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btnAttendance, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnAddClass, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 325, Short.MAX_VALUE)
                .addGap(50, 50, 50))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1197, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseEntered
        

    }//GEN-LAST:event_jLabel3MouseEntered

    private void jLabel3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseExited
      
    }//GEN-LAST:event_jLabel3MouseExited

    private void btnAddClassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddClassActionPerformed
        ClassAdd addn_n_class = new ClassAdd();
        addn_n_class.setVisible(true);
    }//GEN-LAST:event_btnAddClassActionPerformed

    private void serchFieldKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_serchFieldKeyReleased
        tableLoad();
    }//GEN-LAST:event_serchFieldKeyReleased

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        tableLoad();
    }//GEN-LAST:event_jLabel3MouseClicked

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        //single click
        if (evt.getClickCount() == 1) {
            btnAttendance.setEnabled(true);
        }

        //double click (open edit frame)
        if (evt.getClickCount() == 2) {
            int selectedRow = table.getSelectedRow();
            String id = String.valueOf(table.getValueAt(selectedRow, 0));
            new ClassEdit(id).setVisible(true);
        }
    }//GEN-LAST:event_tableMouseClicked

    private void btnAttendanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAttendanceActionPerformed
        Attendance at = new Attendance();
        at.setVisible(true);
        


    }//GEN-LAST:event_btnAttendanceActionPerformed

    private void printReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printReportActionPerformed
        loadJasper();
    }//GEN-LAST:event_printReportActionPerformed

    private void btnAddClassMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAddClassMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAddClassMouseClicked

    private void btnAttendanceMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAttendanceMouseClicked

    }//GEN-LAST:event_btnAttendanceMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddClass;
    private javax.swing.JButton btnAttendance;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JButton printReport;
    private javax.swing.JTextField serchField;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables

    
}
