
package GUI;

import Model.MYSQL;
import java.awt.Color;
import java.awt.Cursor;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author shalon
 */
public class Attendance extends javax.swing.JFrame {

    String classId;
    String studentId;
    
    public Attendance(){
    }

    public Attendance(String id) {
        initComponents();
        this.classId = id;
        tableLoad();
        studentLoad();
        textFieldClassDetails.setEnabled(false);
        classDetailsLoad();
    }

    //Load class details 
    private void classDetailsLoad() {
        try {
            // Corrected SQL query
            ResultSet result = MYSQL.search("SELECT `class`.*, `teacher`.`fname`, `teacher`.`lname`, `subject`.`subject_name` "
                    + "FROM `class` "
                    + "INNER JOIN `teacher` ON `class`.`teacher_id` = `teacher`.`id` "
                    + "INNER JOIN `subject` ON `class`.`subject_id` = `subject`.`id`"
                    + "WHERE `class`.`id` = '" + this.classId + "' ");

            while (result.next()) {
                String teacherFullName = result.getString("fname") + " " + result.getString("lname");
                String subjectName = result.getString("subject_name");

                textFieldClassDetails.setText(teacherFullName + " " + subjectName);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Load teacher
    private final Map<String, Integer> studntMap = new HashMap<>();

    //Load student list
    void studentLoad() {
        try {
            ResultSet result = MYSQL.search(""
                    + "SELECT `student`.* FROM `class_enrollment` "
                    + "INNER JOIN `student` ON `class_enrollment`.`student_id` = `student`.`id` "
                    + "WHERE `class_enrollment`.`class_id` = '" + this.classId + "'");

            comboBoxStudent.removeAllItems();
            studntMap.clear();

            comboBoxStudent.addItem("Select");
            studntMap.put("Select", 0);

            while (result.next()) {
                int id = result.getInt("id");
                String name = result.getString("mobile") + " " + result.getString("fname") + " " + result.getString("lname");

                comboBoxStudent.addItem(name);
                studntMap.put(name, id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Table load 
    private void tableLoad() {

        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        String serchText = serchField.getText();

        try {
            // query
            String query = "SELECT "
                    + "`attendance`.`id`, " // Added explicit selection of the 'id' field
                    + "`attendance`.*, "
                    + "`student`.`id` AS student_id, "
                    + "`student`.`fname` AS student_fname, "
                    + "`student`.`lname` AS student_lname, "
                    + "`student`.`mobile` AS student_mobile, "
                    + "`student`.`email` AS student_email, "
                    + "`student`.`gender_id` AS student_gender_id, "
                    + "`gender`.`gender_type` AS gender_gender_type "
                    + "FROM `attendance` "
                    + "INNER JOIN `student` ON `attendance`.`student` = `student`.`id` "
                    + "INNER JOIN `class` ON `attendance`.`class` = `class`.`id` "
                    + "INNER JOIN `gender` ON `student`.`gender_id` = `gender`.`id` ";

            // search filter
            if (!serchText.isEmpty()) {
                query += " WHERE "
                        + "(student.fname LIKE '%" + serchText + "%' "
                        + "OR student.lname LIKE '%" + serchText + "%' "
                        + "OR student.mobile LIKE '%" + serchText + "%' "
                        + "OR student.email LIKE '%" + serchText + "%') ";
            }

            // Order results
            query += " AND attendance.class = '" + this.classId + "' ORDER BY `attendance`.`time` ASC;";

            // Execute the query
            ResultSet result = MYSQL.search(query);

            // result set
            while (result.next()) {
                String id = result.getString("student_id");  // Ensure you're fetching 'id' correctly
                String student = result.getString("student_fname") + " - " + result.getString("student_lname");
                String mobile = result.getString("student_mobile");
                String email = result.getString("student_email");
                String time = result.getString("time");

                // table model
                model.addRow(new Object[]{id, student, mobile, email, time});
            }

            // Set to the table
            table.setModel(model);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    //Class delete
    private void classDelete(String id) {
        int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this?", "Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                MYSQL.iud("DELETE FROM `attendance` WHERE `id` = '" + id + "' ");
                JOptionPane.showMessageDialog(null, "Deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                tableLoad();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error deleting class: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Get current date-time 
    private String currentDateTime() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    // Get current date 
    private String currentDate() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    // Mark Attendance
    private void MarkAttendance() {
        String selectedStudent = (String) comboBoxStudent.getSelectedItem();
        int studentId = studntMap.get(selectedStudent);

        if (studentId == 0) {
            JOptionPane.showMessageDialog(this, "Please select a Student.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String query = "SELECT * FROM `attendance` WHERE `student` = '" + studentId + "' AND DATE(`time`) = '" + currentDate() + "'";

            if (MYSQL.search(query).next()) {
                JOptionPane.showMessageDialog(this, "Attendance already marked for today.", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else {
                MYSQL.iud("INSERT INTO `attendance`(`time`, `student`, `class`) VALUES ('" + currentDateTime() + "', '" + studentId + "', '" + this.classId + "')");
                tableLoad();
            }
        } catch (Exception ex) {
            Logger.getLogger(Attendance.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    //Load Jasper
    private void loadJasper() {
        try {
            String path = "src/Report/Attendence.jasper";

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
        textFieldClassDetails = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        comboBoxStudent = new javax.swing.JComboBox<>();
        btnAttendanceMark = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        serchField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        searchIcon = new javax.swing.JLabel();
        btnDelete = new javax.swing.JButton();
        btnMarkAttendanceQr = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(245, 245, 245));

        jLabel1.setText("Students");

        jLabel2.setText("Class Details");

        comboBoxStudent.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        comboBoxStudent.setForeground(new java.awt.Color(102, 102, 102));
        comboBoxStudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboBoxStudentActionPerformed(evt);
            }
        });

        btnAttendanceMark.setBackground(new java.awt.Color(28, 55, 91));
        btnAttendanceMark.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        btnAttendanceMark.setForeground(new java.awt.Color(255, 255, 255));
        btnAttendanceMark.setText("Mark Attendance");
        btnAttendanceMark.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAttendanceMarkActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(245, 245, 245));

        serchField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                serchFieldKeyReleased(evt);
            }
        });

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Student Name", "Student Mobile", "Student Email", "Date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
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

        jPanel4.setBackground(new java.awt.Color(245, 245, 245));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 52, Short.MAX_VALUE)
        );

        searchIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resources/search (2).png"))); // NOI18N
        searchIcon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                searchIconMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                searchIconMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                searchIconMouseExited(evt);
            }
        });

        btnDelete.setBackground(new java.awt.Color(205, 66, 54));
        btnDelete.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnMarkAttendanceQr.setBackground(new java.awt.Color(28, 55, 91));
        btnMarkAttendanceQr.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        btnMarkAttendanceQr.setForeground(new java.awt.Color(255, 255, 255));
        btnMarkAttendanceQr.setText("QR ");
        btnMarkAttendanceQr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMarkAttendanceQrActionPerformed(evt);
            }
        });

        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resources/PrintReport.png"))); // NOI18N
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 682, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnDelete)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMarkAttendanceQr)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton6)
                        .addGap(149, 149, 149)
                        .addComponent(serchField, javax.swing.GroupLayout.PREFERRED_SIZE, 327, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(searchIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton6, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(serchField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnMarkAttendanceQr, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 407, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(searchIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, 0))
        );

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel4.setText("Mark Attendance");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(comboBoxStudent, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(textFieldClassDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(btnAttendanceMark, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(15, 15, 15)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(textFieldClassDetails, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboBoxStudent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnAttendanceMark, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, 0))
        );

        jPanel5.setBackground(new java.awt.Color(111, 129, 151));
        jPanel5.setPreferredSize(new java.awt.Dimension(846, 50));

        jLabel5.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(245, 245, 245));
        jLabel5.setText("Attendance");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(407, 407, 407)
                .addComponent(jLabel5)
                .addContainerGap(546, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, 1058, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnMarkAttendanceQrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMarkAttendanceQrActionPerformed
        ClassAdd addn_n_class = new ClassAdd();
        addn_n_class.setVisible(true);
    }//GEN-LAST:event_btnMarkAttendanceQrActionPerformed

    private void btnAttendanceMarkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAttendanceMarkActionPerformed
        MarkAttendance();
    }//GEN-LAST:event_btnAttendanceMarkActionPerformed

    private void comboBoxStudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboBoxStudentActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboBoxStudentActionPerformed

    private void searchIconMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchIconMouseClicked
        tableLoad();
    }//GEN-LAST:event_searchIconMouseClicked

    private void searchIconMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchIconMouseEntered
        
    }//GEN-LAST:event_searchIconMouseEntered

    private void searchIconMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchIconMouseExited
        
    }//GEN-LAST:event_searchIconMouseExited

    private void serchFieldKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_serchFieldKeyReleased
        tableLoad();
    }//GEN-LAST:event_serchFieldKeyReleased

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int selectedRow = table.getSelectedRow();
        String id = String.valueOf(table.getValueAt(selectedRow, 0));
        classDelete(id);
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        loadJasper();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        //double click (open edit frame)
        if (evt.getClickCount() == 2) {
            int selectedRow = table.getSelectedRow();
            this.studentId = String.valueOf(table.getValueAt(selectedRow, 0));
            new Attendance_Student_View(this, rootPaneCheckingEnabled).setVisible(true);
        }
    }//GEN-LAST:event_tableMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAttendanceMark;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnMarkAttendanceQr;
    private javax.swing.JComboBox<String> comboBoxStudent;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel searchIcon;
    private javax.swing.JTextField serchField;
    private javax.swing.JTable table;
    private javax.swing.JTextField textFieldClassDetails;
    // End of variables declaration//GEN-END:variables
}
