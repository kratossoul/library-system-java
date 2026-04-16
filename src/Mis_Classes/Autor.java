
package Mis_Classes;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;


public class Autor {
    
    
    
    private int id;
    private String primerNombre;
    private String Apellido;
    private String campo_de_experiencia;
    private String about;

    public Autor (){
    
    }
        public Autor (int _id,String _pnombre, String _apellido, String _experiencia, String _about )
            
    {
    
        this.id = _id;
        this.primerNombre = _pnombre;
        this.Apellido = _apellido;
        this.campo_de_experiencia = _experiencia;
        this.about = _about;
        
        
      
    }
   
    
    public void setId(int id) {
        this.id = id;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public void setCampo_de_experiencia(String campo_de_experiencia) {
        this.campo_de_experiencia = campo_de_experiencia;
    }

    public void setAbout(String about) {
        this.about = about;
    }
    

    public int getId() {
        return id;
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public String getCampo_de_experiencia() {
        return campo_de_experiencia;
    }

    public String getAbout() {
        return about;
    }
    
    //Funciones
    Mis_Classes.Func_Class func = new  Func_Class();
    
    
     public void addAutor(String _pnombre,String _apellido,String _experiencia,String _about)
    {
        String insertQuery = "INSERT INTO `author`(`primerNombre`, `apellido`, `experiencia`, `about`) VALUES (?,?,?,?)";
        try {
            
            PreparedStatement ps = DB.getConnection().prepareStatement(insertQuery);
                   //DB.getConnection().prepareStatement(insertQuery);
            
            ps.setString(1, _pnombre);
            ps.setString(2, _apellido);
            ps.setString(3, _experiencia);
            ps.setString(4, _about);
            
            if(ps.executeUpdate() != 0)
            {
                JOptionPane.showMessageDialog(null, "Autor Agregado","Agregar Autor",1);
            }
            else 
            {
                
                JOptionPane.showMessageDialog(null, "Autor No Agregado","Agregar Autor",2);
                
            }
            
            
        } catch (SQLException ex) {
            Logger.getLogger(Autor.class.getName()).log(Level.SEVERE, null, ex);
        }
        
       
    }
        public void editAutor (int _id, String _pnombre,String _apellido,String _experiencia,String _about)
    {
        String editQuery = "UPDATE `author` SET `primerNombre`=?,`apellido`=?,`experiencia`=?,`about`=? WHERE `id` = ?";
        try {
            
            PreparedStatement ps = DB.getConnection().prepareStatement(editQuery);
                    //getConnection().prepareStatement(editQuery);
            
            ps.setString(1, _pnombre);
            ps.setString(2, _apellido);
            ps.setString(3, _experiencia);
            ps.setString(4, _about);
            ps.setInt(5, _id);
            
            if(ps.executeUpdate() != 0)
            {
                JOptionPane.showMessageDialog(null, "Autor Editado","Editar Autor",1);
            }
            else 
            {
                
                JOptionPane.showMessageDialog(null, "Autor No Editado","Editar Autor",2);
                
            }
            
            
        } catch (SQLException ex) {
            Logger.getLogger(Autor.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
     
        }
        
        // remover autores 
   public void removeAutor (int _id)
    {
        String removeQuery = "DELETE FROM `author` WHERE `id` = ?";
        try {
            
            PreparedStatement ps = DB.getConnection().prepareStatement(removeQuery);
            //BD.getConnection().prepareStatement(removeQuery);
            
            ps.setInt(1, _id);
            
            
            if(ps.executeUpdate() != 0)
            {
                JOptionPane.showMessageDialog(null, "Autor Eliminado","Remover Autor",1);
            }
            else 
            {
                
                JOptionPane.showMessageDialog(null, "Autor No Eliminado","Remover",2);
                
            }
            
            
        } catch (SQLException ex) {
            Logger.getLogger(Autor.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        
     
    }
   
   // funcion para el populate en arraylist con autores

public ArrayList<Autor> autoresList()
    {
        ArrayList<Autor> aList = new ArrayList<>();
        
        
        try {
            
            
            
            ResultSet rs = func.getData("SELECT * FROM `author`");
            
           Autor autor;
            
            while (rs.next()) 
            {   
                autor = new Autor(rs.getInt("id"), rs.getString("primerNombre"),rs.getString("apellido"),rs.getString("experiencia"),rs.getString("about"));
                aList.add(autor);
                
            }
            
            
            
            
        } catch (SQLException ex) {
            
            Logger.getLogger(Autor.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return  aList;
    } 
    
    //funcion para obtener el id del autor
    public Autor getAutorById(Integer id)
    {
        ResultSet rs = func.getData("SELECT * FROM `author` where id = "+id);
            
           Autor autor = null;
            
        try {
            if (rs.next())   
            {
                autor = new Autor(rs.getInt("id"), rs.getString("primerNombre"),rs.getString("apellido"),rs.getString("experiencia"),rs.getString("about"));
                
                
            }
        } catch (SQLException ex) {
            Logger.getLogger(Autor.class.getName()).log(Level.SEVERE, null, ex);
        }
            return  autor;
    }

}
