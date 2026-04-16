/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Mis_Forms;

import Mis_Classes.Autor;
import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ALUMNO
 */
public class Gestion_de_Autor extends javax.swing.JFrame {
    
    
    

    /** Creates new form ManageAutorForm */
    
   
    Mis_Classes.Autor autor = new Mis_Classes.Autor();
    
    public Gestion_de_Autor() {
        initComponents();
        
        // centrar el form
        
        this.setLocationRelativeTo(null);
        
        // agregar color gris a los bordes del panel
        Border panelHeaderBorder = BorderFactory.createMatteBorder(3, 3, 3, 3, Color.gray);
        jPanel1.setBorder(panelHeaderBorder);
        
        
        Mis_Classes.Func_Class func = new Mis_Classes.Func_Class();
        func.displayImage(75, 60,null,"/Mi_Images/oldbooks.jpg", jLabel_FormTitle);
        
        // modificar la jtable
        jTable_Autores_.setSelectionBackground(Color.PINK);
        jTable_Autores_.setSelectionForeground(Color.white);
        jTable_Autores_.setRowHeight(30);
        jTable_Autores_.setShowGrid(false);
        jTable_Autores_.setBackground(new Color(248,248,248));
        
        //modificar el header
        jTable_Autores_.getTableHeader().setBackground(Color.PINK); //arreglarlo
        jTable_Autores_.getTableHeader().setForeground(Color.white);
        jTable_Autores_.getTableHeader().setFont(new Font("Vendana",Font.BOLD, 20));
        jTable_Autores_.getTableHeader().setOpaque(false);
        
        // ocultar jlabel "nombre vacio"

       jLabel_Nombre_Vacio.setVisible(false);
       jLabel_Apellido_Vacio.setVisible(false);
        
        
        //populateJtable With author
        populateJtableWithAutores();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel_FormTitle = new javax.swing.JLabel();
        jLabel_CloseForm_ = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField_ID = new javax.swing.JTextField();
        jTextField_Apellido = new javax.swing.JTextField();
        jButton_Add_ = new javax.swing.JButton();
        jButton_Edit_ = new javax.swing.JButton();
        jButton_Delete_ = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable_Autores_ = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jTextField_PrimerNombre = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField_Experiencia = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel_Apellido_Vacio = new javax.swing.JLabel();
        jLabel_Nombre_Vacio = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea_Acerca = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel_FormTitle.setBackground(new java.awt.Color(255, 51, 102));
        jLabel_FormTitle.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel_FormTitle.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_FormTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel_FormTitle.setText("Gestion De Autores");
        jLabel_FormTitle.setOpaque(true);

        jLabel_CloseForm_.setBackground(new java.awt.Color(255, 51, 102));
        jLabel_CloseForm_.setFont(new java.awt.Font("Verdana", 0, 16)); // NOI18N
        jLabel_CloseForm_.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_CloseForm_.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel_CloseForm_.setText("X");
        jLabel_CloseForm_.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel_CloseForm_.setOpaque(true);
        jLabel_CloseForm_.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_CloseForm_MouseClicked(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel1.setText("Primer Nombre");

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel2.setText("ID:");

        jTextField_ID.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N

        jTextField_Apellido.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        jTextField_Apellido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_ApellidoActionPerformed(evt);
            }
        });

        jButton_Add_.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jButton_Add_.setText("Agregar");
        jButton_Add_.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_Add_ActionPerformed(evt);
            }
        });

        jButton_Edit_.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jButton_Edit_.setText("Editar");
        jButton_Edit_.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_Edit_ActionPerformed(evt);
            }
        });

        jButton_Delete_.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jButton_Delete_.setText("Eliminar");
        jButton_Delete_.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_Delete_ActionPerformed(evt);
            }
        });

        jTable_Autores_.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jTable_Autores_.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jTable_Autores_.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable_Autores_MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable_Autores_);

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel3.setText("Apellido");

        jTextField_PrimerNombre.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        jTextField_PrimerNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_PrimerNombreActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel4.setText("Experiencia");

        jTextField_Experiencia.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Verdana", 0, 18)); // NOI18N
        jLabel5.setText("Acerca:");

        jLabel_Apellido_Vacio.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLabel_Apellido_Vacio.setForeground(new java.awt.Color(255, 0, 0));
        jLabel_Apellido_Vacio.setText("*Inserte el Apellido");
        jLabel_Apellido_Vacio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_Apellido_VacioMouseClicked(evt);
            }
        });

        jLabel_Nombre_Vacio.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLabel_Nombre_Vacio.setForeground(new java.awt.Color(255, 0, 0));
        jLabel_Nombre_Vacio.setText("*Inserte el primer Nombre");
        jLabel_Nombre_Vacio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_Nombre_VacioMouseClicked(evt);
            }
        });

        jTextArea_Acerca.setColumns(20);
        jTextArea_Acerca.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        jTextArea_Acerca.setRows(5);
        jScrollPane2.setViewportView(jTextArea_Acerca);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_Nombre_Vacio, javax.swing.GroupLayout.DEFAULT_SIZE, 364, Short.MAX_VALUE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel_Apellido_Vacio, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel3)
                                            .addComponent(jLabel4)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jLabel2)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jTextField_ID, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGap(0, 0, Short.MAX_VALUE)))
                                .addGap(39, 39, 39))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jButton_Add_, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton_Edit_, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton_Delete_, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel5)
                                    .addComponent(jTextField_PrimerNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField_Apellido, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextField_Experiencia, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 576, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel_FormTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel_CloseForm_, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel_FormTitle, javax.swing.GroupLayout.DEFAULT_SIZE, 96, Short.MAX_VALUE)
                    .addComponent(jLabel_CloseForm_, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jTextField_ID, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jTextField_PrimerNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel_Nombre_Vacio, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField_Apellido, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel_Apellido_Vacio, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField_Experiencia, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton_Delete_, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton_Edit_, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton_Add_, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1)))
                .addGap(117, 117, 117))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel_CloseForm_MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_CloseForm_MouseClicked
        // Cerrar form
        
        this.dispose();
        
    }//GEN-LAST:event_jLabel_CloseForm_MouseClicked

    private void jButton_Edit_ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_Edit_ActionPerformed
        // Editar autor
        
        String pnombre = jTextField_PrimerNombre.getText();
        String apellido = jTextField_Apellido.getText();
        String experiencia = jTextField_Experiencia.getText();
        String about = jTextArea_Acerca.getText();
        
        
         // CHECK SI EL TEXTFIELD ESTA VACIO
          if (pnombre.trim().isEmpty()) 
          {
            
            jLabel_Nombre_Vacio.setVisible(true);
            
        } else if (apellido.trim().isEmpty()) {
            
            jLabel_Apellido_Vacio.setVisible(true);
            
        }
        else // si el texto no esta vacio
        {
            try 
            {
              int id = Integer.parseInt(jTextField_ID.getText());
              autor.editAutor(id,pnombre,apellido,experiencia,about); 
                
                // Actualizar populate Jtable con autores
            
               //populateJtableWithAutores();
            } 
            catch(NumberFormatException ex)
            {
                JOptionPane.showMessageDialog(null, " ID de Autor No Valido - " + ex.getMessage(),"Error",0);
                
            }
            
        }

        
    }//GEN-LAST:event_jButton_Edit_ActionPerformed

    private void jButton_Delete_ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_Delete_ActionPerformed

        // borrar el autor escrito
        try 
            {
                 int id = Integer.parseInt(jTextField_ID.getText());
                 autor.removeAutor(id);
                 
                 //autor.removeAutor(id);
                // Actualizar populate Jtable con generos 
            
                //populateJtableWithGenres();
                
                
                // limpiar texto del form 
                jTextField_ID.setText("");
                jTextField_PrimerNombre.setText("");
                jTextField_Apellido.setText("");
                jTextField_Experiencia.setText("");
                jTextArea_Acerca.setText("");
                
                
                
                
            } 
            catch(NumberFormatException ex)
            {
                JOptionPane.showMessageDialog(null, " ID de Autor No Valido - " + ex.getMessage(),"Error",0);
                
            }
        


        
    }//GEN-LAST:event_jButton_Delete_ActionPerformed

    private void jButton_Add_ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_Add_ActionPerformed
        // agregar nuevo autor 
        String pnombre = jTextField_PrimerNombre.getText();
        String apellido = jTextField_Apellido.getText();
        String experiencia = jTextField_Experiencia.getText();
        String about = jTextArea_Acerca.getText();
         
        
        // CHECK SI EL TEXTFIELD ESTA VACIO
        if (pnombre.isEmpty()) {
            
            jLabel_Nombre_Vacio.setVisible(true);
            
        } 
        else if (apellido.isEmpty()) {
            
            jLabel_Apellido_Vacio.setVisible(true);
            
        }
        else // si el texto no esta vacio
        {
            
            autor.addAutor(pnombre,apellido,experiencia,about);
            
            // Actualizar populate Jtable con 
            
           populateJtableWithAutores();
            
            
        }


        
    }//GEN-LAST:event_jButton_Add_ActionPerformed

    private void jTable_Autores_MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable_Autores_MouseClicked
        // mostrar lo seleccionado
        
        // obtener seleccion de row en el menu 
        
        int index = jTable_Autores_.getSelectedRow();
        
        // obtener valores 
        String id = jTable_Autores_.getValueAt(index, 0).toString();
        String primerNombre = jTable_Autores_.getValueAt(index, 1).toString();
        String apellido = jTable_Autores_.getValueAt(index, 2).toString();
        String experiencia = jTable_Autores_.getValueAt(index, 3).toString(); 
        String about = jTable_Autores_.getValueAt(index, 4).toString();
        
        
        // mostrar datos en textfields
        jTextField_ID.setText(id);
        jTextField_PrimerNombre.setText(primerNombre);
        jTextField_Apellido.setText(apellido);
        jTextField_Experiencia.setText(experiencia);
        jTextArea_Acerca.setText(about);
        
        
        
    }//GEN-LAST:event_jTable_Autores_MouseClicked

    private void jLabel_Apellido_VacioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_Apellido_VacioMouseClicked
        // esconder el jñlabel on click
        jLabel_Apellido_Vacio.setVisible(false);

    }//GEN-LAST:event_jLabel_Apellido_VacioMouseClicked

    private void jLabel_Nombre_VacioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_Nombre_VacioMouseClicked
       jLabel_Nombre_Vacio.setVisible(false);
    }//GEN-LAST:event_jLabel_Nombre_VacioMouseClicked

    private void jTextField_PrimerNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_PrimerNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_PrimerNombreActionPerformed

    private void jTextField_ApellidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_ApellidoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_ApellidoActionPerformed

    // crear funcion para el jtable autor
    public void populateJtableWithAutores()
    {
       
        ArrayList<Mis_Classes.Autor> autoresList = autor.autoresList();
        
        // jtable columnas
        String[] colNames = {"ID","Nombre","Apellido","Experiencia","About"};
        
        //row
        Object[][] rows = new Object[autoresList.size()][colNames.length];
        
        for (int i = 0; i <autoresList.size(); i++) 
        {
            rows[i][0] = autoresList.get(i).getId();
            rows[i][1] = autoresList.get(i).getPrimerNombre();
            rows[i][2] = autoresList.get(i).getApellido();
            rows[i][3] = autoresList.get(i).getCampo_de_experiencia();
            rows[i][4] = autoresList.get(i).getAbout();
            
        }
        
        DefaultTableModel model = new DefaultTableModel(rows,colNames);
        jTable_Autores_.setModel(model);
        
    }
    
    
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
                    
                    // javax.swing.UIManager.getSystemLookAndFeelClassName());
                    javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
                    
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Gestion_de_Autor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Gestion_de_Autor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Gestion_de_Autor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Gestion_de_Autor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Gestion_de_Autor().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_Add_;
    private javax.swing.JButton jButton_Delete_;
    private javax.swing.JButton jButton_Edit_;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel_Apellido_Vacio;
    private javax.swing.JLabel jLabel_CloseForm_;
    private javax.swing.JLabel jLabel_FormTitle;
    private javax.swing.JLabel jLabel_Nombre_Vacio;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable_Autores_;
    private javax.swing.JTextArea jTextArea_Acerca;
    private javax.swing.JTextField jTextField_Apellido;
    private javax.swing.JTextField jTextField_Experiencia;
    private javax.swing.JTextField jTextField_ID;
    private javax.swing.JTextField jTextField_PrimerNombre;
    // End of variables declaration//GEN-END:variables

}
