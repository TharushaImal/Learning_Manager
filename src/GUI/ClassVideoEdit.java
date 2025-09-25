/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import Model.MYSQL;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Administrator
 */
public class ClassVideoEdit extends javax.swing.JFrame {

    String v_id;

    public ClassVideoEdit(String id, String title, String subject, String description, String link, String user_e) {
        initComponents();
        v_id = id;
        loadData();
        classLoad();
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

    //load table
    public void loadData() {
        try {
            ResultSet resultset = MYSQL.search("SELECT * FROM `class_video` WHERE `id` = '" + this.v_id + "'");

            if (resultset.next()) {
                textFieldTitle.setText(resultset.getString("title"));
                textFieldDescription.setText(resultset.getString("description"));
                textFieldLink.setText(resultset.getString("link"));

                int classID = resultset.getInt("class_id");
                System.out.println("Retrieved classID: " + classID);

                for (Map.Entry<String, Integer> entry : classMap.entrySet()) {
                    if (entry.getValue() == classID) {
                        comboBoxClass.setSelectedItem(entry.getKey());
                        System.out.println("Matched classID: " + classID);
                        System.out.println("ComboBox Key: " + entry.getKey());
                        break;
                    }
                }
            } else {
                System.out.println("No data found for video ID: " + this.v_id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Edit
    private void videoEdit() {
        String selectedClass = (String) comboBoxClass.getSelectedItem();
        int classID = classMap.get(selectedClass);
        String title = textFieldTitle.getText();
        String description = textFieldDescription.getText();
        String link = textFieldLink.getText(); // Assuming you have a field to input/select the video ID to update

        // Validate 
        if (title == null || title.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Video Title.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else if (classID == 0) {
            JOptionPane.showMessageDialog(this, "Please Select Class.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else if (description == null || description.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Video Description", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else if (link == null || link.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Video Link", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else {
            try {
                MYSQL.iud("UPDATE `class_video` SET `title` = '" + title + "', `description` = '" + description + "', `link` = '" + link + "', `class_id` = '" + classID + "' WHERE `id` = '" + this.v_id + "'");
                JOptionPane.showMessageDialog(this, "Video updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                this.dispose();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        textFieldTitle = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        comboBoxClass = new javax.swing.JComboBox<>();
        textFieldDescription = new javax.swing.JTextField();
        textFieldLink = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(111, 129, 151));
        jPanel1.setPreferredSize(new java.awt.Dimension(486, 50));

        jLabel6.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Resources/videos.png"))); // NOI18N
        jLabel6.setText("Change Video Details");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(140, 140, 140)
                .addComponent(jLabel6)
                .addContainerGap(155, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel6)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Title");

        textFieldTitle.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        textFieldTitle.setForeground(new java.awt.Color(102, 102, 102));

        jLabel3.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 102, 102));
        jLabel3.setText("Class");

        jLabel4.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setText("Description");

        jLabel5.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Link");

        jButton1.setBackground(new java.awt.Color(28, 55, 91));
        jButton1.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Update");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        comboBoxClass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboBoxClassActionPerformed(evt);
            }
        });

        textFieldDescription.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        textFieldDescription.setForeground(new java.awt.Color(102, 102, 102));
        textFieldDescription.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                textFieldDescriptionActionPerformed(evt);
            }
        });

        textFieldLink.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 12)); // NOI18N
        textFieldLink.setForeground(new java.awt.Color(102, 102, 102));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(textFieldTitle, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(comboBoxClass, javax.swing.GroupLayout.Alignment.LEADING, 0, 435, Short.MAX_VALUE)
                    .addComponent(textFieldDescription, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(textFieldLink, javax.swing.GroupLayout.Alignment.LEADING))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(textFieldTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(comboBoxClass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(textFieldDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(textFieldLink, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        getContentPane().add(jPanel2, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void comboBoxClassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboBoxClassActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboBoxClassActionPerformed

    private void textFieldDescriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_textFieldDescriptionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_textFieldDescriptionActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        videoEdit();
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(ClassVideoEdit.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ClassVideoEdit.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ClassVideoEdit.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ClassVideoEdit.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run(String id, String title, String subject, String description, String link, String user_e) {
                new ClassVideoEdit(id, title, subject, description, link, user_e).setVisible(true);
            }

            @Override
            public void run() {
                throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> comboBoxClass;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField textFieldDescription;
    private javax.swing.JTextField textFieldLink;
    private javax.swing.JTextField textFieldTitle;
    // End of variables declaration//GEN-END:variables
}
