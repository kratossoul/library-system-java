/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Mis_Classes;

import java.sql.ResultSet;
import java.awt.Image;
import java.io.File;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.naming.spi.DirStateFactory;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.filechooser.FileNameExtensionFilter;
 
/**
 *
 * @author ALUMNO
 */
public class Func_Class {
    
    public void displayImage(int width, int height,byte[] imagebyte,String imagePath,JLabel label)
    {
            
        //obtnener imagen
            ImageIcon imgIco;
        
        
        if(imagebyte !=null) // obtener imagen usando bytes 
        {
          imgIco= new ImageIcon(imagebyte);
        }
        else // usando path
        {
         imgIco= new ImageIcon(getClass().getResource(imagePath));
        }
        
        // hacer la iamgen compatible
        
        Image image = imgIco.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        
        // poner imagen en el label
        
        label.setIcon(new ImageIcon(image));
        
        
    }
    
    //crear funcion para actualizar el resultado de la edicion 
    
    public ResultSet getData(String query){
       
        PreparedStatement ps;
        ResultSet rs = null;
        
        try {
            
            ps = DB.getConnection().prepareStatement(query);
                    
            rs = ps.executeQuery();
                 
        } 
        catch (SQLException ex) {
            
        Logger.getLogger(Func_Class.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return rs;
        
    }
        
}   
    // crear una funcion para seleccionar la imagen 
// la funcion va a retornar la imagen path
   // public String selectImage()


  /* Seleccionar foto:
        
        JFileChooser fileChooser = new  JFileChooser();
        fileChooser.setDialogTitle("Seleccionar Portada de Libro");
        
        fileChooser.setCurrentDirectory(new File("C:Users\\"));
        
        FileNameExtensionFilter extensionFilter = new FileNameExtensionFilter("Image",".png",".jpg",".jpeg");
        fileChooser.addChoosableFileFilter(extensionFilter);
        
        int fileState = fileChooser.showSaveDialog(null);
        String path = "";
        
        if (fileState == JFileChooser.APPROVE_OPTION) 
        {
            path = fileChooser.getSelectedFile().getAbsolutePath();
        }
        
        return  path;




    


}
    
    */
    
    
    
        
       
    
    


