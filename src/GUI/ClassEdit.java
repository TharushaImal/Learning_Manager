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
public class ClassEdit extends javax.swing.JFrame {

    //class ID
    String classId;

    public ClassEdit(String id) {
        initComponents();
        teacherLoad();
        subjectLoad();
        dayLoad();
        graderLoad();
        this.classId = id;
        classLoad();

        //diable field
        comboBoxTeacher.setEnabled(false);
        comboBoxSubject.setEnabled(false);
        comboBoxDay.setEnabled(false);
        comboBoxGrade.setEnabled(false);
        textFieldStartTime.setEnabled(false);
        textFieldEndTime.setEnabled(false);
        textFieldClassFee.setEnabled(false);
    }

    // load teacher
    private final Map<String, Integer> teacherMap = new HashMap<>();

    private void teacherLoad() {
        try {
            ResultSet result = MYSQL.search("SELECT * FROM `teacher`");

            comboBoxTeacher.removeAllItems();
            teacherMap.clear();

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

    // class load
    private void classLoad() {
        try {
            ResultSet result = MYSQL.search("SELECT "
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
                    + "INNER JOIN `student_grade` ON `student_grade`.`id` = `class`.`student_grade_id` "
                    + "WHERE `class`.`id` = '" + classId + "' ");

            while (result.next()) {
                String teacherId = result.getString("teacher_id");
                String subjectId = result.getString("subject_id");
                String startTime = result.getString("start_time");
                String endTime = result.getString("end_time");
                String dayId = result.getString("date_id");
                String gradeId = result.getString("student_grade_id");
                String classFee = result.getString("class_fee");

                setTimeSpinner(textFieldStartTime, startTime);
                setTimeSpinner(textFieldEndTime, endTime);

                textFieldClassFee.setText(classFee);

                for (Map.Entry<String, Integer> entry : teacherMap.entrySet()) {
                    if (entry.getValue().toString().equals(teacherId)) {
                        comboBoxTeacher.setSelectedItem(entry.getKey());
                        break;
                    }
                }

                for (Map.Entry<String, Integer> entry : subjectMap.entrySet()) {
                    if (entry.getValue().toString().equals(subjectId)) {
                        comboBoxSubject.setSelectedItem(entry.getKey());
                        break;
                    }
                }

                for (Map.Entry<String, Integer> entry : dayMap.entrySet()) {
                    if (entry.getValue().toString().equals(dayId)) {
                        comboBoxDay.setSelectedItem(entry.getKey());
                        break;
                    }
                }

                for (Map.Entry<String, Integer> entry : gradeMap.entrySet()) {
                    if (entry.getValue().toString().equals(gradeId)) {
                        comboBoxGrade.setSelectedItem(entry.getKey());
                        break;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // time spinner
    private void setTimeSpinner(JSpinner spinner, String time) {
        try {
            String[] timeParts = time.split(":");

            int hours = Integer.parseInt(timeParts[0]);
            int minutes = Integer.parseInt(timeParts[1]);
            int seconds = (timeParts.length > 2) ? Integer.parseInt(timeParts[2]) : 0;

            Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.HOUR_OF_DAY, hours);
            calendar.set(Calendar.MINUTE, minutes);
            calendar.set(Calendar.SECOND, seconds);

            Date date = calendar.getTime();

            SpinnerDateModel timeModel = new SpinnerDateModel(date, null, null, Calendar.HOUR_OF_DAY);
            spinner.setModel(timeModel);
            JSpinner.DateEditor timeEditor = new JSpinner.DateEditor(spinner, "HH:mm:ss");
            spinner.setEditor(timeEditor);
        } catch (Exception e) {
            System.out.println("Error setting time spinner: " + e);
        }
    }

    //class edit
    private void classEdit() {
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
        if ("00:00:00".equals(formattedstartTime)) {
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
                    MYSQL.iud("UPDATE `class` "
                            + "SET `teacher_id` = '" + teacherId + "', "
                            + "`subject_id` = '" + subjectId + "', "
                            + "`start_time` = '" + formattedstartTime + "', "
                            + "`end_time` = '" + formattedendTime + "', "
                            + "`date_id` = '" + dayId + "', "
                            + "`student_grade_id` = '" + gradeId + "', "
                            + "`class_fee` = '" + classFee + "' "
                            + "WHERE `id` = '" + classId + "'"
                    );

                    JOptionPane.showMessageDialog(this, "Class updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                    this.dispose();
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Class Fee must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    //class delete
    private void classDelete() {
        int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this class?", "Delete Class", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                MYSQL.iud("DELETE FROM `class` WHERE `id` = '" + classId + "' ");
                JOptionPane.showMessageDialog(null, "Class deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                this.dispose();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error deleting class: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
        btnEdit = new javax.swing.JButton();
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
        btnDelete = new javax.swing.JButton();
        btnEnableEdit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(111, 129, 151));
        jPanel1.setPreferredSize(new java.awt.Dimension(611, 50));

        jLabel1.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Class Edit");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(206, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(231, 231, 231))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addContainerGap())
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

        btnEdit.setBackground(new java.awt.Color(205, 66, 54));
        btnEdit.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        btnEdit.setForeground(new java.awt.Color(255, 255, 255));
        btnEdit.setText("Update");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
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

        btnDelete.setBackground(new java.awt.Color(102, 0, 0));
        btnDelete.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnEnableEdit.setBackground(new java.awt.Color(0, 0, 0));
        btnEnableEdit.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        btnEnableEdit.setForeground(new java.awt.Color(255, 255, 255));
        btnEnableEdit.setText("Active Edit");
        btnEnableEdit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnEnableEditMouseClicked(evt);
            }
        });
        btnEnableEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEnableEditActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout teacherLayout = new javax.swing.GroupLayout(teacher);
        teacher.setLayout(teacherLayout);
        teacherLayout.setHorizontalGroup(
            teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(teacherLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(teacherLayout.createSequentialGroup()
                        .addComponent(textFieldStartTime, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(144, 144, 144)
                        .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(textFieldClassFee, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(49, Short.MAX_VALUE))
                    .addGroup(teacherLayout.createSequentialGroup()
                        .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(comboBoxTeacher, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(comboBoxDay, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(teacherLayout.createSequentialGroup()
                                    .addComponent(jLabel3)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel6)
                                        .addComponent(textFieldEndTime, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addComponent(jLabel)
                            .addComponent(jLabel8))
                        .addGap(18, 18, 18)
                        .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(comboBoxSubject, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comboBoxGrade, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9)
                            .addComponent(jLabel5))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(teacherLayout.createSequentialGroup()
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEnableEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(22, 22, 22))))
        );
        teacherLayout.setVerticalGroup(
            teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(teacherLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboBoxTeacher, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboBoxSubject, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19)
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comboBoxDay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboBoxGrade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel6)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textFieldStartTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(textFieldEndTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(textFieldClassFee, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addGroup(teacherLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete)
                    .addComponent(btnEnableEdit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(19, 19, 19))
        );

        getContentPane().add(teacher, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
        classEdit();
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnEnableEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnableEditActionPerformed

    }//GEN-LAST:event_btnEnableEditActionPerformed

    private void btnEnableEditMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEnableEditMouseClicked
        //enable field
        comboBoxTeacher.setEnabled(true);
        comboBoxSubject.setEnabled(true);
        comboBoxDay.setEnabled(true);
        comboBoxGrade.setEnabled(true);
        textFieldStartTime.setEnabled(true);
        textFieldEndTime.setEnabled(true);
        textFieldClassFee.setEnabled(true);
    }//GEN-LAST:event_btnEnableEditMouseClicked

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        classDelete();
    }//GEN-LAST:event_btnDeleteActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnEnableEdit;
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
