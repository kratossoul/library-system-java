package Mis_Classes;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author ALUMNO
 */
public class Genero {
    
    private int id;
    private String name;
    
    
    
    // constructores
    public Genero(){};
    
    public Genero(int _id, String _name)
    {
        this.id = _id;
        this.name = _name;
    }
    
    //getters y setters

    public int getId() {
        return id;
    }

    
    public String getName() {
        return name;
    }

    public void setId(int _id) {
        this.id = _id;
    }

    public void setName(String _name) {
        this.name = _name;
    }
    
    // funciones
    
    Mis_Classes.Func_Class func = new  Func_Class();
    
    // insertar una nuevo genero funcion
    public void addGenre(String _name)
    {
        String insertQuery = "INSERT INTO `book_genres`(`name`) VALUES (?)";
        try {
            
            PreparedStatement ps = DB.getConnection().prepareStatement(insertQuery);
            
            ps.setString(1, _name);
            
            if(ps.executeUpdate() != 0)
            {
                JOptionPane.showMessageDialog(null, "Genero Agregado","Agregar Genero",1);
            }
            else 
            {
                
                JOptionPane.showMessageDialog(null, "Genero No Agregado","Agregar Genero",2);
                
            }
            
            
        } catch (SQLException ex) {
            Logger.getLogger(Genero.class.getName()).log(Level.SEVERE, null, ex);
        }
        
       
    }
    
    // editar Genero by id function
    public void editGenre(int _id, String _name)
    {
        String editQuery = "UPDATE `book_genres` SET `name` = ? WHERE `id` = ?";
        try {
            
            PreparedStatement ps = DB.getConnection().prepareStatement(editQuery);
            
            ps.setString(1, _name);
            ps.setInt(2, _id);
            
            
            if(ps.executeUpdate() != 0)
            {
                JOptionPane.showMessageDialog(null, "Genero Editado","Editar Genero",1);
            }
            else 
            {
                
                JOptionPane.showMessageDialog(null, "Genero No Editado","Editar Genero",2);
                
            }
            
            
        } catch (SQLException ex) {
            Logger.getLogger(Genero.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        
     
    }
    
     // remover Genero by id function
    public void removeGenre(int _id)
    {
        String removeQuery = "DELETE FROM `book_genres` WHERE `id` = ?";
        try {
            
            PreparedStatement ps = DB.getConnection().prepareStatement(removeQuery);
            
            
            ps.setInt(1, _id);
            
            
            if(ps.executeUpdate() != 0)
            {
                JOptionPane.showMessageDialog(null, "Genero Eliminado","Remover Genero",1);
            }
            else 
            {
                
                JOptionPane.showMessageDialog(null, "Genero No Eliminado","Remover",2);
                
            }
            
            
        } catch (SQLException ex) {
            Logger.getLogger(Genero.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        
     
    }
    
    
    // funcion para populate en arraylist con generos
    public ArrayList<Genero> generoList()
    {
        ArrayList<Genero> gList = new ArrayList<>();
       
        
        try {
            
            ResultSet rs = func.getData("SELECT * FROM `book_genres`");
            
            Genero genero;
            
            while (rs.next()) 
            {   
                genero = new Genero(rs.getInt("id"), rs.getString("name"));
                gList.add(genero);
                
            }
            
            
            
            
        } catch (SQLException ex) {
            
            Logger.getLogger(Genero.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return  gList;
    }
    
    // crear la funcion para retornar a hashmap
    // string es la key
    //integer es el valor 
    public  HashMap<String, Integer> getGenresMap()
    {
        HashMap<String, Integer> map = new HashMap<>();
        
        try {
            
            ResultSet rs = func.getData("SELECT * FROM `book_genres`");
            
            Genero genero;
            
            while (rs.next()) 
            {   
                genero = new Genero(rs.getInt("id"), rs.getString("name"));
                map.put(genero.getName(), genero.getId());
                
            }
            
            
            
            
        } catch (SQLException ex) {
            
            Logger.getLogger(Genero.class.getName()).log(Level.SEVERE, null, ex);
        }
        return  map;
        
    }
    
    // funcion para obtener el ID del genero
     public Genero getGenreById(Integer id)
    {
        ResultSet rs = func.getData("SELECT * FROM `book_genres` where id = "+id);
            
          Genero genero = null;
            
        try {
            if (rs.next())   
           {
                genero = new Genero(rs.getInt("id"), rs.getString("name"));
                
                
           }
        } catch (SQLException ex) {
            Logger.getLogger(Genero.class.getName()).log(Level.SEVERE, null, ex);
        }
           return  genero;
    }

    
}
