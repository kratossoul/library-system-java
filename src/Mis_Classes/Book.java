
package Mis_Classes;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;


public class Book {

    
    
    private Integer id;
    private String isbn;
    private String name;
    private Integer author_id;
    private Integer genre_id;
    private Integer quantity;
    private double price;
    
    
    
    public Book() {}
    
    public Book(Integer _id,String _isbn,String _name,Integer _author_id,Integer _genre_id,
                Integer _quantity,double _price)
    {
        this.id = _id;
        this.isbn = _isbn;
        this.name = _name;
        this.author_id = _author_id;
        this.genre_id = _genre_id;
        this.quantity = _quantity;
        this.price = _price;
        
            
    }

    public void setId(Integer id) {
        this.id = id;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAuthor_id(Integer author_id) {
        this.author_id = author_id;
    }

    public void setGenre_id(Integer genre_id) {
        this.genre_id = genre_id;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Integer getId() {
        return id;
    }
    
    public String getIsbn() {
        return isbn;
    }

    public String getName() {
        return name;
    }

    public Integer getAuthor_id() {
        return author_id;
    }

    public Integer getGenre_id() {
        return genre_id;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    
    Func_Class func = new Func_Class();
    
    // agregar nueva funcion 
   public void addBook(String _isbn,String _name,Integer _author_id,Integer _genre_id,
                Integer _quantity,double _price)
    {
        String insertQuery = "INSERT INTO `books`(`isbn`, `name`, `author_id`, `genre_id`, `quantity`, `price`) VALUES (?,?,?,?,?,?)";
        
        try {
            
            PreparedStatement ps = DB.getConnection().prepareStatement(insertQuery);
            
            ps.setString(1, _isbn);
            ps.setString(2, _name);
            ps.setInt(3, _author_id);
            ps.setInt(4, _genre_id);
            ps.setInt(5, _quantity);
            ps.setDouble(6, _price);
            
            if(ps.executeUpdate() != 0)
            {
                JOptionPane.showMessageDialog(null, "Libro Agregado","Agregar Libro",1);
            }
            else 
            {
                
                JOptionPane.showMessageDialog(null, "Libro No Agregado","Agregar Libro",2);
                
            }
            
            
        } catch (SQLException ex) {
            Logger.getLogger(Book.class.getName()).log(Level.SEVERE, null, ex);
        }
        
       
    }
   
   ///editar libro seleccionado funcion 
   
    public void editBook(int _id,String _name,Integer _author_id,Integer _genre_id,
                Integer _quantity,double _price)
    {
        String UpdateQuery = "UPDATE `books` SET `name`=?,`author_id`=?,`genre_id`=?,`quantity`=?,`price`=? WHERE `id`=?";
        
        try {
            
            PreparedStatement ps = DB.getConnection().prepareStatement(UpdateQuery);
            
            //ps.setString(1, _isbn);
            ps.setString(1, _name);
            ps.setInt(2, _author_id);
            ps.setInt(3, _genre_id);
            ps.setInt(4, _quantity);
            ps.setDouble(5, _price);
            ps.setInt(6, _id);
            
            if(ps.executeUpdate() != 0)
            {
                JOptionPane.showMessageDialog(null, "Libro editado","Editar Libro",1);
            }
            else 
            {
                
                JOptionPane.showMessageDialog(null, "Libro No Editado","Editar Libro",2);
                
            }
            
            
        } catch (SQLException ex) {
            Logger.getLogger(Book.class.getName()).log(Level.SEVERE, null, ex);
        }
        
       
    }
   
   //
    public void removebook (int _id)
    {
        String removeQuery = "DELETE FROM `books` WHERE `id` = ?";
        try {
            
            PreparedStatement ps = DB.getConnection().prepareStatement(removeQuery);
            //BD.getConnection().prepareStatement(removeQuery);
            
            ps.setInt(1, _id);
            
            
            if(ps.executeUpdate() != 0)
            {
                JOptionPane.showMessageDialog(null, "Libro Eliminado","Remover Autor",1);
            }
            else 
            {
                
                JOptionPane.showMessageDialog(null, "Libro no Eliminado","Remover",2);
                
            }
            
            
        } catch (SQLException ex) {
            Logger.getLogger(Book.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        
     
    }
     
  // creacion de funcion para chequear si el isbn esta duplicado
   
    public  boolean isISBNexists(String _isbn){
        
        String query = "SELECT * FROM `books` WHERE `isbn` = '"+_isbn+"'";
        
        ResultSet rs = func.getData(query);
        try {
                if(rs.next()){
                    return  true; // si el ISBN EXISTE retornar true
                } else
                {
                    return false; // Si el ISBN NO EXISTE retornar false 


                }
        } 
        catch (SQLException ex) 
        {
            Logger.getLogger(Book.class.getName()).log(Level.SEVERE, null, ex);
        }
        return  true;
    }
     
    public Book searchBookbyID_Isbn(int _id, String _isbn){
        
       String query = "SELECT * FROM `books` WHERE `id` = "+_id+" or `isbn` = '"+_isbn+"'";
        
        
        ResultSet rs = func.getData(query);
        Book book = null;
        try {
            
                if(rs.next()){
                    
                    book = new Book(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getInt(5), rs.getInt(6), rs.getDouble(7));
                    
                } 
                else
                {
                    return book;
                }
        } 
        catch (SQLException ex) 
        {
            Logger.getLogger(Book.class.getName()).log(Level.SEVERE, null, ex);
        }
    
        return book;
    }
    
    //funcion para populate en arrayList con los Libros
    
    public ArrayList<Book> booksList(String query)
    {
        ArrayList<Book> bList = new ArrayList<>();
        
        
        try {
            
            if (query.equals("")) // si el usuario ingrea un empty String hacer este el default select
            {
                query = "SELECT * FROM `books`";
            }
            
            ResultSet rs = func.getData(query);
            
           Book book;
            
            while (rs.next()) 
            {   
                book = new Book(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getInt(5), rs.getInt(6), rs.getDouble(7));
                bList.add(book);
                
            }
            
            
            
            
        } catch (SQLException ex) {
            
            Logger.getLogger(Book.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return  bList;
        
    }
        
        //funcion para obtener el id del Libro
        public Book getBookById(Integer _id) throws SQLException
                
                // query para obtener id del libro
    {
        String query = "SELECT * FROM `books` where `id` = "+_id;
        
        ResultSet rs = func.getData(query);
           
            if (rs.next())   
            {
                //retornar libro
                return new Book(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getInt(5), rs.getInt(6), rs.getDouble(7));
                
                
            }
            else 
            {
                //retornar null 
               return null;
              
            }
        
    }
     
}
