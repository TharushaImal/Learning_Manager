/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import Model.MYSQL;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;

/**
 *
 * @author shalon
 */
public class ClassAdd extends javax.swing.JFrame {

    /**
     * Creates new form addNewClass
     */
    public ClassAdd() {
        initComponents();
        teacherLoad();
        subjectLoad();
        dayLoad();
        graderLoad();
    }

    // load teacher
    private final Map<String, Integer> teacherMap = new HashMap<>();

    private void teacherLoad() {
        try {
            ResultSet result = MYSQL.search("SELECT * FROM `teacher`");

            comboBoxTeacher.removeAllItems();
            teacherMap.clear();

            comboBoxTeacher.addItem("Select");
            teacherMap.put("Select", 0);

            while (result.next()) {
                int id = result.getInt("id");
                String name = result.getString("fname") + " " + result.getString("lname");

                comboBoxTeacher.addItem(name);
                teacherMap.put(name, id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // subject load
    private final Map<String, Integer> subjectMap = new HashMap<>();

    private void subjectLoad() {
        try {
            ResultSet result = MYSQL.search("SELECT * FROM `subject`");

            comboBoxSubject.removeAllItems();
            subjectMap.clear();

            comboBoxSubject.addItem("Select");
            subjectMap.put("Select", 0);

            while (result.next()) {
                int id = result.getInt("id");
                String name = result.getString("subject_name");

                comboBoxSubject.addItem(name);
                subjectMap.put(name, id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // day load
    private final Map<String, Integer> dayMap = new HashMap<>();

    private void dayLoad() {
        try {
            ResultSet result = MYSQL.search("SELECT * FROM `date`");

            comboBoxDay.removeAllItems();
            dayMap.clear();

            comboBoxDay.addItem("Select");
            dayMap.put("Select", 0);

            while (result.next()) {
                int id = result.getInt("id");
                String name = result.getString("date_name");

                comboBoxDay.addItem(name);
                dayMap.put(name, id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // day load
    private final Map<String, Integer> gradeMap = new HashMap<>();

    private void graderLoad() {
        try {
            ResultSet result = MYSQL.search("SELECT * FROM `student_grade`");

            comboBoxGrade.removeAllItems();
            gradeMap.clear();

            comboBoxGrade.addItem("Select");
            gradeMap.put("Select", 0);

            while (result.next()) {
                int id = result.getInt("id");
                String name = result.getString("grade");

                comboBoxGrade.addItem(name);
                gradeMap.put(name, id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //class add
    private void classAdd() {
        // teacher
        String selectedTeacher = (String) comboBoxTeacher.getSelectedItem();
        int teacherId = teacherMap.get(selectedTeacher);

        // subject
        String selectedSubject = (String) comboBoxSubject.getSelectedItem();
        int subjectId = subjectMap.get(selectedSubject);

        // day
        String selectedDay = (String) comboBoxDay.getSelectedItem();
        int dayId = dayMap.get(selectedDay);

        // grade
        String selectedGrade = (String) comboBoxGrade.getSelectedItem();
        int gradeId = gradeMap.get(selectedGrade);

        // time
        Date startTime = (Date) textFieldStartTime.getValue();
        Date endTime = (Date) textFieldEndTime.getValue();
        SimpleDateFormat TimeFormat = new SimpleDateFormat("HH:mm:ss");
        String formattedstartTime = TimeFormat.format(startTime);
        String formattedendTime = TimeFormat.format(endTime);

        // fee
        String classFee = textFieldClassFee.getText();

        // Validate
        if (teacherId == 0) {
            JOptionPane.showMessageDialog(this, "Please select a Teacher.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else if (subjectId == 0) {
            JOptionPane.showMessageDialog(this, "Please select a Subject.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else if (dayId == 0) {
            JOptionPane.showMessageDialog(this, "Please select a Day.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else if (gradeId == 0) {
            JOptionPane.showMessageDialog(this, "Please select a Grade.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else if ("00:00:00".equals(formattedstartTime)) {
            JOptionPane.showMessageDialog(this, "Please enter Start Time.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else if ("00:00:00".equals(formattedendTime)) {
            JOptionPane.showMessageDialog(this, "Please enter End Time.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else if (classFee == null || classFee.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Class Fee.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else {
            try {
                double value = Double.parseDouble(classFee.trim());
                if (value <= 0) {
                    JOptionPane.showMessageDialog(this, "Class Fee must be a positive number.", "Input Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    // Insert query
                    MYSQL.iud("INSERT INTO `class`"
                            + "(`teacher_id`, `subject_id`, `start_time`, `end_time`, `date_id`, `student_grade_id`, `class_fee`) "
                            + "VALUES ("
                            + "'" + teacherId + "', '" + subjectId + "', '" + formattedstartTime + "', '" + formattedendTime + "', '"
                            + dayId + "', '" + gradeId + "', '" + classFee + "')");

                    JOptionPane.showMessageDialog(this, "Class added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                    this.dispose();
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Class Fee must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        teacher = new javax.swing.JPanel();
        jLabel = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnAddClass = new javax.swing.JButton();
        comboBoxSubject = new javax.swing.JComboBox<>();
        comboBoxTeacher = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        comboBoxDay = new javax.swing.JComboBox<>();
        comboBoxGrade = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        textFieldClassFee = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        Date date = calendar.getTime();

        SpinnerDateModel sm = new SpinnerDateModel(date, null, null, Calendar.HOUR_OF_DAY);
        textFieldStartTime = new javax.swing.JSpinner(sm);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(Calendar.HOUR_OF_DAY, 0);
        calendar2.set(Calendar.MINUTE, 0);
        calendar2.set(Calendar.SECOND, 0);
        calendar2.set(Calendar.MILLISECOND, 0);

        Date date2 = calendar2.getTime();

        SpinnerDateModel sm2 = new SpinnerDateModel(date2, null, null, Calendar.HOUR_OF_DAY);
        textFieldEndTime = new javax.swing.JSpinner(sm2);
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(111, 129, 151));
        jPanel1.setPreferredSize(new java.awt.Dimension(611, 50));

        jLabel1.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Class");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(195, 195, 195)
                .addComponent(jLabel1)
                .addContainerGap(265, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.PAGE_START);

        teacher.setBackground(new java.awt.Color(255, 255, 255));

        jLabel.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel.setForeground(new java.awt.Color(102, 102, 102));
        jLabel.setText("Teacher");

        jLabel3.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 102, 102));
        jLabel3.setText("Start Time");

        jLabel5.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Subject");

        btnAddClass.setBackground(new java.awt.Color(28, 55, 91));
        btnAddClass.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        btnAddClass.setForeground(new java.awt.Color(255, 255, 255));
        btnAddClass.setText("Add New");
        btnAddClass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddClassActionPerformed(evt);
            }
        });

        comboBoxSubject.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        comboBoxSubject.setForeground(new java.awt.Color(102, 102, 102));

        comboBoxTeacher.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        comboBoxTeacher.setForeground(new java.awt.Color(102, 102, 102));

        jLabel8.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setText("Select a specific day on week");

        comboBoxDay.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        comboBoxDay.setForeground(new java.awt.Color(102, 102, 102));

        comboBoxGrade.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        comboBoxGrade.setForeground(new java.awt.Color(102, 102, 102));

        jLabel9.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(102, 102, 102));
        jLabel9.setText("Grader");

        jLabel4.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("Class Fee");

        JSpinner.DateEditor de = new JSpinner.DateEditor(textFieldStartTime, "HH:mm:ss");
        textFieldStartTime.setEditor(de);

        JSpinner.DateEditor de2 = new JSpinner.DateEditor(textFieldEndTime, "HH:mm:ss");
        textFieldEndTime.setEditor(de2);

        jLabel6.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("End Time");

        javax.swing.GroupLayout teacherLayout = new javax.swing.GroupLayout(teacher);
        teacher.setLayout(teacherLayout);
        teacherLayout.setHorizontalGroup(
            teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(teacherLayout.createSequentialGroup()
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel)
                    .addComponent(comboBoxTeacher, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(comboBoxDay, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(teacherLayout.createSequentialGroup()
                        .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(textFieldStartTime, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(teacherLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(textFieldEndTime, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel6))))
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(teacherLayout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(comboBoxSubject, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5)
                            .addComponent(comboBoxGrade, 0, 226, Short.MAX_VALUE)
                            .addComponent(jLabel9)
                            .addComponent(jLabel4))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, teacherLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                        .addComponent(textFieldClassFee, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, teacherLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnAddClass, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        teacherLayout.setVerticalGroup(
            teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(teacherLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(teacherLayout.createSequentialGroup()
                        .addComponent(jLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(comboBoxTeacher, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboBoxSubject, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(19, 19, 19))
                    .addGroup(teacherLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(50, 50, 50)))
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboBoxDay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboBoxGrade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(teacherLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(textFieldClassFee, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(teacherLayout.createSequentialGroup()
                        .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(textFieldStartTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(textFieldEndTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addComponent(btnAddClass)
                .addGap(22, 22, 22))
        );

        getContentPane().add(teacher, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddClassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddClassActionPerformed
        classAdd();
    }//GEN-LAST:event_btnAddClassActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ClassAdd.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ClassAdd.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ClassAdd.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ClassAdd.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ClassAdd().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddClass;
    private javax.swing.JComboBox<String> comboBoxDay;
    private javax.swing.JComboBox<String> comboBoxGrade;
    private javax.swing.JComboBox<String> comboBoxSubject;
    private javax.swing.JComboBox<String> comboBoxTeacher;
    private javax.swing.JLabel jLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel teacher;
    private javax.swing.JTextField textFieldClassFee;
    private javax.swing.JSpinner textFieldEndTime;
    private javax.swing.JSpinner textFieldStartTime;
    // End of variables declaration//GEN-END:variables
}
