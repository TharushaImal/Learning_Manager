/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package GUI;

import Model.MYSQL;
import java.io.File;
import java.io.FileNotFoundException;

import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import javax.swing.ButtonModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.compilers.ReportClassFilter;
import net.sf.jasperreports.engine.JRResultSetDataSource;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Random;

/**
 *
 * @author Administrator
 */
public class payment extends javax.swing.JPanel {

    /**
     * Creates new form payment
     */
    public payment() {
        initComponents();
        loadClass();
        loadStudent();
    }

    private Map<String, String> classMap = new HashMap<>();
    private Map<String, String> studentMap = new HashMap<>();
    private Map<String, Double> classPrice = new HashMap<>();

    private void loadClass() {
        try {
            ResultSet result = MYSQL.search(
                    "SELECT "
                    + "class.id AS class_id, "
                    + "teacher.id AS teacher_id, "
                    + "teacher.fname, "
                    + "teacher.lname, "
                    + "teacher.lname, "
                    + "class.class_fee, "
                    + "subject.subject_name AS subject_name "
                    + "FROM class "
                    + "INNER JOIN teacher ON teacher.id = class.teacher_id "
                    + "INNER JOIN subject ON subject.id = class.subject_id"
            );

            classSelector.removeAllItems();
            classMap.clear();
            classPrice.clear();

            classSelector.addItem("Select a class");
            classMap.put("Select a class", null);

            while (result.next()) {
                String classId = result.getString("class_id");
                String teacherName = result.getString("fname") + " " + result.getString("lname");
                String subjectName = result.getString("subject_name");
                double ClassPrice = result.getDouble("class_fee");

                String displayValue = teacherName + " (" + subjectName + ")";
                classSelector.addItem(displayValue);
                classMap.put(displayValue, classId);
                classPrice.put(displayValue, ClassPrice);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void loadStudent() {
        try {
            ResultSet result = MYSQL.search("SELECT * FROM `student`");

            studentFild.removeAllItems();
            studentMap.clear();

            studentFild.addItem("Select a Student");
            studentMap.put("Select a Student", null);

            while (result.next()) {
                String classId = result.getString("id");
                String teacherName = result.getString("fname") + " " + result.getString("lname");

                studentFild.addItem(teacherName);
                studentMap.put(teacherName, classId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String allAmount = "0.0";

    private void generateReport(String uniqueID) {
        System.out.println(uniqueID);
        try {
            String reportPath = "src\\Report\\payment1.jasper";

            try (Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/learning_manager", "root", "T200275701170h@")) {

                String query = "SELECT\n"
                        + "system_paymennt.id AS payment_id,\n"
                        + "system_paymennt.amount AS payment,\n"
                        + "system_paymennt.date AS payment_date,\n"
                        + "teacher.fname AS teacher_fname,\n"
                        + "teacher.lname AS teacher_lname,\n"
                        + "subject.subject_name AS subject_name,\n"
                        + "subject.description AS subject_description,\n"
                        + "student.fname AS student_fname,\n"
                        + "student.lname AS student_lname,\n"
                        + "student.mobile AS student_mobile,\n"
                        + "student.email AS student_email\n"
                        + "FROM system_paymennt\n"
                        + "INNER JOIN class ON class.id = system_paymennt.class_id\n"
                        + "INNER JOIN student ON student.id = system_paymennt.student_id\n"
                        + "INNER JOIN teacher ON teacher.id = class.teacher_id\n"
                        + "INNER JOIN subject ON subject.id = class.subject_id WHERE system_paymennt.invoice = ?";

                try (PreparedStatement stmt = connection.prepareStatement(query, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY)) {
                    stmt.setString(1, uniqueID);

                    try (ResultSet resultSet = stmt.executeQuery()) {
                        if (!resultSet.isBeforeFirst()) {
                            System.out.println("No data found for invoice ID: " + uniqueID);
                            return;
                        }

                        resultSet.next();
                        String studentFName = resultSet.getString("student_fname");
                        String studentLName = resultSet.getString("student_lname");
                        String studentEmail = resultSet.getString("student_email");
                        double totalAmount = resultSet.getDouble("payment");

                        Map<String, Object> parameters = new HashMap<>();
                        parameters.put("student_fname", studentFName);
                        parameters.put("student_lname", studentLName);
                        parameters.put("student_email", studentEmail);
                        parameters.put("date", resultSet.getString("payment_date"));
                        parameters.put("invoice_no", uniqueID);
                        parameters.put("total_amount", allAmount);
                        parameters.put("invoice_id", uniqueID);

                        JasperPrint jasperPrint = JasperFillManager.fillReport(reportPath, parameters, connection);

                        JasperViewer.viewReport(jasperPrint, false);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error generating report: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refresh () {
        loadClass();
        loadStudent();

        allAmount = "0.0";
        classfee.setText(allAmount);

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        studentFild.setEnabled(true);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        classSelector = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel4 = new javax.swing.JLabel();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jLabel6 = new javax.swing.JLabel();
        studentFild = new javax.swing.JComboBox<>();
        jButton3 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        classfee = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(111, 129, 151));
        jPanel1.setPreferredSize(new java.awt.Dimension(798, 50));

        jLabel1.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Payment");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(452, 452, 452)
                .addComponent(jLabel1)
                .addContainerGap(539, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Select class");

        classSelector.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        classSelector.setForeground(new java.awt.Color(102, 102, 102));
        classSelector.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        classSelector.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                classSelectorActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(28, 55, 91));
        jLabel5.setText("Review and change class fee");

        jLabel4.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("Payment Method");

        buttonGroup1.add(jRadioButton1);
        jRadioButton1.setSelected(true);
        jRadioButton1.setText("Paid");

        buttonGroup1.add(jRadioButton2);
        jRadioButton2.setText("Free Card");

        jLabel6.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Select Student");

        studentFild.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        studentFild.setForeground(new java.awt.Color(102, 102, 102));
        studentFild.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        studentFild.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                studentFildActionPerformed(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(28, 55, 91));
        jButton3.setText("ADD");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(studentFild, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(classSelector, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel2))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jRadioButton2)
                                        .addGap(40, 40, 40)
                                        .addComponent(jRadioButton1)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator2)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(0, 120, Short.MAX_VALUE)))))
                .addGap(21, 21, 21))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(studentFild, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(classSelector, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButton1)
                    .addComponent(jRadioButton2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 105, Short.MAX_VALUE)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(49, 49, 49))
        );

        jLabel16.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(28, 55, 91));
        jLabel16.setText("Current value");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Student Name", "Class Name", "Payment Method", "Date Time", "Amount"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setResizable(false);
            jTable1.getColumnModel().getColumn(1).setResizable(false);
            jTable1.getColumnModel().getColumn(2).setResizable(false);
            jTable1.getColumnModel().getColumn(3).setResizable(false);
            jTable1.getColumnModel().getColumn(4).setResizable(false);
        }

        classfee.setFont(new java.awt.Font("Arial Rounded MT Bold", 1, 36)); // NOI18N
        classfee.setForeground(new java.awt.Color(102, 102, 102));
        classfee.setText("0.00");

        jLabel14.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(102, 102, 102));
        jLabel14.setText("LKR");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel16)
                .addContainerGap(576, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(classfee, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(classfee))
                .addContainerGap())
        );

        jButton4.setBackground(new java.awt.Color(205, 66, 54));
        jButton4.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Payment");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(28, 55, 91));
        jButton5.setText("Refresh ");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jSeparator1, javax.swing.GroupLayout.DEFAULT_SIZE, 564, Short.MAX_VALUE)
                                .addGap(281, 281, 281))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)))
                        .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, 175, Short.MAX_VALUE)
                        .addGap(43, 43, 43))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(24, 24, 24))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(71, 71, 71))
        );

        add(jPanel2, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:

        if (classSelector.getSelectedItem() == "Select a class") {

            System.out.println("Plase Select Class");
            JOptionPane.showMessageDialog(this, "Please Select Class", "Warning", JOptionPane.WARNING_MESSAGE);

        } else if (studentFild.getSelectedItem() == "Select a Student") {

            System.out.println("Plase Select Student");
            JOptionPane.showMessageDialog(this, "Please Select Student", "Warning", JOptionPane.WARNING_MESSAGE);

        } else {

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String currentDate = sdf.format(new Date());

            studentFild.setEnabled(false);

            try {

                double amount = 0.0;
                String selectedItem = (String) classSelector.getSelectedItem();
                Double classFee = classPrice.get(selectedItem);

                if (classFee != null) {
                    amount = classFee;
                } else {
                    JOptionPane.showMessageDialog(this, "No valid class selected. Please check and try again.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (jRadioButton1.isSelected()) {

                    System.out.println("paid");

                    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                    Vector v = new Vector();
                    v.add(studentFild.getSelectedItem());
                    v.add(classSelector.getSelectedItem());
                    v.add("paid");
                    v.add(currentDate);
                    v.add(amount);
                    model.addRow(v);

                    allAmount = String.valueOf(Double.parseDouble(allAmount) + amount);
                    classfee.setText(allAmount);

                } else if (jRadioButton2.isSelected() == true) {

                    System.out.println("fee");
                    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                    Vector v = new Vector();
                    v.add(studentFild.getSelectedItem());
                    v.add(classSelector.getSelectedItem());
                    v.add("free card");
                    v.add(currentDate);
                    v.add(amount);
                    model.addRow(v);

                    allAmount = String.valueOf(Double.parseDouble(allAmount) + amount);
                    classfee.setText(allAmount);
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error recording payment. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

    }//GEN-LAST:event_jButton3ActionPerformed

    private void classSelectorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_classSelectorActionPerformed
        // TODO add your handling code here:

//        String selectedItem = (String) classSelector.getSelectedItem();
//
//        Double classFee = classPrice.get(selectedItem);
//
//        if (classFee != null) {
//            classfee.setText(String.valueOf(classFee));
//        } else {
//            System.out.println("No valid class selected.");
//        }
    }//GEN-LAST:event_classSelectorActionPerformed

    private void studentFildActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_studentFildActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_studentFildActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        if (jTable1.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "The table is empty. Please add Payment", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            try {

                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

                Random random = new Random();
                int randomNumber = 100000 + random.nextInt(900000);
                String uniqueID = "STU-" + randomNumber;

                for (int i = 0; i < model.getRowCount(); i++) {
                    String studentName = model.getValueAt(i, 0).toString();
                    String className = model.getValueAt(i, 1).toString();
                    String status = model.getValueAt(i, 2).toString();
                    String date = model.getValueAt(i, 3).toString();
                    double amount = Double.parseDouble(model.getValueAt(i, 4).toString());

                    String studentId = studentMap.get(studentName);

                    int startIndex = className.indexOf('(');
                    int endIndex = className.indexOf(')');

                    if (startIndex == -1 || endIndex == -1) {
                        throw new Exception("Invalid class name format: " + className);
                    }

                    String subject = className.substring(startIndex + 1, endIndex).trim();
                    String teacherName = className.substring(0, startIndex).trim();

                    String[] nameParts = teacherName.split(" ", 2);
                    String firstName = nameParts[0];
                    String lastName = nameParts.length > 1 ? nameParts[1] : "";

                    ResultSet result = MYSQL.search(
                            "SELECT class.id AS class_id FROM class "
                            + "INNER JOIN teacher ON teacher.id = class.teacher_id "
                            + "INNER JOIN subject ON subject.id = class.subject_id "
                            + "WHERE subject.subject_name = '" + subject + "' "
                            + "AND teacher.fname = '" + firstName + "' AND teacher.lname = '" + lastName + "'"
                    );

                    String classId = null;
                    if (result.next()) {
                        classId = result.getString("class_id");
                    }

                    if (classId == null) {
                        throw new Exception("No matching class found for: " + className);
                    }
                    System.out.println(classId);

                    MYSQL.iud("INSERT INTO `system_paymennt` (`amount`, `date`, `class_id`,`invoice`, `student_id`,`payment_status_id`) VALUES ('"
                            + amount + "', '" + date + "', '" + classId + "','" + uniqueID + "', '" + studentId + "', '" + (status.equals("paid") ? "1" : "3") + "')");

                }

                JOptionPane.showMessageDialog(this, "All rows successfully inserted into the database.", "Success", JOptionPane.INFORMATION_MESSAGE);

                generateReport(uniqueID);
                refresh();

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "An error occurred while inserting rows into the database. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        }

    }//GEN-LAST:event_jButton4ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:

        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    int row = jTable1.getSelectedRow();

                    if (row != -1) {
                        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

                        double amount = Double.parseDouble(model.getValueAt(row, 4).toString());

                        String studentName = model.getValueAt(row, 0).toString();
                        String className = model.getValueAt(row, 1).toString();

                        int confirm = JOptionPane.showConfirmDialog(null,
                                "Are you sure you want to delete the selected row?\nStudent: " + studentName + "\nClass: " + className,
                                "Confirm Deletion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

                        if (confirm == JOptionPane.YES_OPTION) {
                            allAmount = String.valueOf(Double.parseDouble(allAmount) - amount);
                            classfee.setText(allAmount);
                            model.removeRow(row);
                            JOptionPane.showMessageDialog(null, "Row deleted successfully.");
                        } else {
                            JOptionPane.showMessageDialog(null, "Row deletion canceled.");
                        }
                    }
                }
            }
        });

    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        refresh();
    }//GEN-LAST:event_jButton5ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> classSelector;
    private javax.swing.JLabel classfee;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTable jTable1;
    private javax.swing.JComboBox<String> studentFild;
    // End of variables declaration//GEN-END:variables
}
