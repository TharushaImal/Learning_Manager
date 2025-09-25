/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package GUI;

import Model.MYSQL;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;

public class editExamDetails extends javax.swing.JDialog {

    String dDId;
    String eEId;
    Exam e;

    /**
     * Creates new form editExamDetails1
     */
    public editExamDetails(String examId, javax.swing.JPanel jpanel) {
        super((java.awt.Frame) null, true);
        initComponents();
        classSelector();
        jComboBox1.setEnabled(false);
        this.eEId = examId;
        loadExamDetails();

        e = (Exam) jpanel;

    }

    private Map<String, Integer> classMap = new HashMap<>();

    //Load class selector
    private void classSelector() {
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

            jComboBox1.removeAllItems();
            classMap.clear();

            jComboBox1.addItem("Select a class");
            classMap.put("Select a class", 0);

            while (result.next()) {
                int classId = result.getInt("class_id");
                String teacherName = result.getString("fname") + " " + result.getString("lname");
                String subjectName = result.getString("subject_name");

                String displayValue = teacherName + " (" + subjectName + ")";
                jComboBox1.addItem(displayValue);
                classMap.put(displayValue, classId);
            }
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    //Load exam details to field
    private void loadExamDetails() {
        try {
            // Query the database
            ResultSet result = MYSQL.search(
                    "SELECT class.id AS class_id, exam.name, subject.subject_name, exam.description, "
                    + "special_date.date, special_date.start_time, special_date.end_time, special_date.id AS special_date_id "
                    + "FROM exam "
                    + "INNER JOIN special_date ON exam.special_date_id = special_date.id "
                    + "INNER JOIN class ON class.id = exam.class_id "
                    + "INNER JOIN subject ON subject.id = class.subject_id WHERE exam.id = '" + this.eEId + "'  ;");

            while (result.next()) {
                // Retrieve data from the ResultSet
                String name = result.getString("name");
                String description = result.getString("description");
                int cId = result.getInt("class_id");
                this.dDId = result.getString("special_date_id");
                String date = result.getString("date");
                String startTime = result.getString("start_time");
                String endTime = result.getString("end_time");

                //load details to fields
                examName.setText(name);
                examDescription.setText(description);
                for (Map.Entry<String, Integer> entry : classMap.entrySet()) {
                    if (entry.getValue() == cId) {
                        jComboBox1.setSelectedItem(entry.getKey());
                        break;
                    }
                }

                //set date into jDateChooser
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                Date setdate = dateFormat.parse(date);
                jDateChooser1.setDate(setdate);

                // Ensure `startTime` is not null
                if (startTime != null && startTime.contains(":")) {
                    String[] timeParts = startTime.split(":");

                    // Parse the time components
                    int hours = Integer.parseInt(timeParts[0]);
                    int minutes = Integer.parseInt(timeParts[1]);
                    int seconds = (timeParts.length > 2) ? Integer.parseInt(timeParts[2]) : 0;

                    // Create a Calendar instance
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(Calendar.HOUR_OF_DAY, hours);
                    calendar.set(Calendar.MINUTE, minutes);
                    calendar.set(Calendar.SECOND, seconds);

                    // Convert to Date
                    Date dates = calendar.getTime();

                    // Set up the JSpinner with the date
                    SpinnerDateModel timeModel = new SpinnerDateModel(dates, null, null, Calendar.HOUR_OF_DAY);
                    jSpinner1.setModel(timeModel);
                    JSpinner.DateEditor timeEditor = new JSpinner.DateEditor(jSpinner1, "HH:mm:ss");
                    jSpinner1.setEditor(timeEditor);

                } else {
                    System.out.println("Invalid or null start time.");
                }

                // Ensure `endTime` is not null
                if (endTime != null && endTime.contains(":")) {
                    String[] timeParts = endTime.split(":");

                    // Parse the time components
                    int hours = Integer.parseInt(timeParts[0]);  // Hours
                    int minutes = Integer.parseInt(timeParts[1]); // Minutes
                    int seconds = (timeParts.length > 2) ? Integer.parseInt(timeParts[2]) : 0; // Handle missing seconds

                    // Create a Calendar instance
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(Calendar.HOUR_OF_DAY, hours);
                    calendar.set(Calendar.MINUTE, minutes);
                    calendar.set(Calendar.SECOND, seconds);

                    // Convert to Date
                    Date dates = calendar.getTime();

                    // Set up the JSpinner with the date
                    SpinnerDateModel timeModel = new SpinnerDateModel(dates, null, null, Calendar.HOUR_OF_DAY);
                    jSpinner3.setModel(timeModel);
                    JSpinner.DateEditor timeEditor = new JSpinner.DateEditor(jSpinner3, "HH:mm:ss");
                    jSpinner3.setEditor(timeEditor);

                } else {
                    System.err.println("Invalid or null End time.");
                }

            }

        } catch (Exception ex) {
            Logger.getLogger(Exam.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    //update and save details
    private void saveExamDetails() {
        try {

            String eName = examName.getText();
            String eDiscription = examDescription.getText();
            String selectedClass = (String) jComboBox1.getSelectedItem();
            int classId = classMap.get(selectedClass);
            Date date = jDateChooser1.getDate();
            Date startTime = (Date) jSpinner1.getValue();
            Date endTime = (Date) jSpinner3.getValue();

            System.out.println(classId);
            SimpleDateFormat TimeFormat = new SimpleDateFormat("HH:mm:ss");
            String formattedstartTime = TimeFormat.format(startTime);

            String formattedendTime = TimeFormat.format(endTime);

            //valdate exam name
            if (eName == null || eName.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please Enter Exam Name.");

                //validate description    
            } else if (eDiscription == null || eDiscription.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please Enter Discription.");

                //validate class     
            } else if (classId == 0) {
                JOptionPane.showMessageDialog(null, "No class selected or invalid selection.");

                //valide date    
            } else if (date == null) {
                JOptionPane.showMessageDialog(null, "No Date selected.");

                //validate start time
            } else if ("00:00:00".equals(formattedstartTime)) {
                JOptionPane.showMessageDialog(null, "No Start Time set.");

                //validate end time
            } else if ("00:00:00".equals(formattedendTime)) {
                JOptionPane.showMessageDialog(null, "No End Time set.");
            } else {
                //day, month, and year
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                String formattedDate = dateFormat.format(date);

                //update special date table
                MYSQL.iud("UPDATE `special_date` SET `date`= '" + formattedDate + "', `start_time`= '" + formattedstartTime + "', `end_time`= '" + formattedendTime + "' WHERE `id`= '" + this.dDId + "'");

                //update exam table
                MYSQL.iud("UPDATE `exam` SET `name`= '" + eName + "', "
                        + "`description`= '" + eDiscription + "', "
                        + "`class_id`= '" + classId + "', "
                        + "`special_date_id`= '" + this.dDId + "', "
                        + "`time`= '" + formattedstartTime + "' "
                        + "WHERE `id`= '" + this.eEId + "'");

                examName.setText("");
                examDescription.setText("");
                jComboBox1.setSelectedIndex(0);
                jDateChooser1.setDate(null);

                JOptionPane.showMessageDialog(null, "Exam Details Saved   successfully.", "succes", JOptionPane.INFORMATION_MESSAGE);

                //load table and close
                e.loadExamTable();
                e.reLoad();

                this.setVisible(false);

            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage());
            System.out.println(ex);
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
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        examDescription = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jLabel7 = new javax.swing.JLabel();
        examName = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jSpinner1 = new javax.swing.JSpinner();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(Calendar.HOUR_OF_DAY, 0);
        calendar2.set(Calendar.MINUTE, 0);
        calendar2.set(Calendar.SECOND, 0);
        calendar2.set(Calendar.MILLISECOND, 0);

        Date date2 = calendar2.getTime();

        SpinnerDateModel sm2 = new SpinnerDateModel(date2, null, null, Calendar.HOUR_OF_DAY);
        jSpinner3 = new javax.swing.JSpinner(sm2);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(111, 129, 151));
        jPanel1.setMinimumSize(new java.awt.Dimension(100, 50));

        jLabel1.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resources/Exam.png"))); // NOI18N
        jLabel1.setText("Edit exam details");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(160, 160, 160)
                .addComponent(jLabel1)
                .addContainerGap(186, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jLabel2.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Exam name");

        jLabel3.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 102, 102));
        jLabel3.setText("Exam description");

        examDescription.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        examDescription.setForeground(new java.awt.Color(102, 102, 102));

        jLabel4.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("Select class");

        jButton1.setText("Save Changes");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel6.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Date");

        jLabel7.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(102, 102, 102));
        jLabel7.setText("Start Time");

        examName.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        examName.setForeground(new java.awt.Color(102, 102, 102));

        jLabel8.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setText("End Time");

        JSpinner.DateEditor de2 = new JSpinner.DateEditor(jSpinner3, "HH:mm:ss");
        jSpinner3.setEditor(de2);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(examDescription, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jSpinner3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(2, 2, 2))
                    .addComponent(examName, javax.swing.GroupLayout.Alignment.LEADING))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(examName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(examDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jSpinner3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(jPanel2, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you wan't to Update this Exam ? ", "DELETE EXAM", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            saveExamDetails();
            this.setVisible(false);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField examDescription;
    private javax.swing.JTextField examName;
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JSpinner jSpinner3;
    // End of variables declaration//GEN-END:variables
}
