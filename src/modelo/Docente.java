/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author jhonn
 */
public class Docente extends Persona {
    
    Conexion cn;
    private String codigo;
    private int id,id_profesion;
    private float salario;
  
    
    public Docente(){
        
    }
    
    public Docente(String codigo,int id,int id_profesion,float salario,String nit,String nombres,String apellidos,String direccion,String telefono,String fecha_nacimiento,boolean genero){
           super (nit,nombres,apellidos,direccion,telefono,fecha_nacimiento,genero);
        
        this.codigo = codigo;
        this.id = id;
        this.id_profesion = id_profesion;
        this.salario = salario;
        
    }

    public float getSalario() {
        return salario;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getId() {
        return id;
    }

    public int getId_profesion() {
        return id_profesion;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setId_profesion(int id_profesion) {
        this.id_profesion = id_profesion;
    }
    
     @Override
  public DefaultTableModel leer(){
  DefaultTableModel tabla = new DefaultTableModel();
  try{
      cn = new Conexion();
      cn.abrir_conexion();
      String query = "select e.id_docente as id,e.codigo,e.nit,e.nombres,e.apellidos,e.direccion,e.telefono,e.fecha_nacimiento,e.salario,e.genero,concat(p.id_profesion,') ',p.profesion) as profesion from docentes as e inner join profesiones as p on e.id_profesion = p.id_profesion;";
      ResultSet consulta = cn.conexionBD.createStatement().executeQuery(query);
      String encabezado[] = {"Id","Codigo","Nit","Nombres","Apellidos","Direccion","Telefono","Nacimiento","Salario","Genero","Profesion"};
      tabla.setColumnIdentifiers(encabezado);
      String datos[] = new String[11];
      while(consulta.next()){
          datos[0] = consulta.getString("id");
          datos[1] = consulta.getString("codigo");
          datos[2] = consulta.getString("nit");
          datos[3] = consulta.getString("nombres");
          datos[4] = consulta.getString("apellidos");
          datos[5] = consulta.getString("direccion");
          datos[6] = consulta.getString("telefono");
          datos[7] = consulta.getString("fecha_nacimiento");
          datos[8] = consulta.getString("salario");
          datos[9] = consulta.getString("genero");
          datos[10] = consulta.getString("profesion");
          tabla.addRow(datos);
      }
      cn.cerrar_conexion();
  }catch(SQLException ex){
  System.out.println("Error: " + ex.getMessage());
  }
  return tabla;
  }  
  
  
    @Override
  public void crear(){
    try{
      PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "INSERT INTO docentes(codigo,nit,nombres,apellidos,direccion,telefono,fecha_nacimiento,salario,genero,id_profesion) VALUES(?,?,?,?,?,?,?,?,?,?)";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setString(1, getCodigo());
          parametro.setString(2, getNit());
          parametro.setString(3, getNombres());
          parametro.setString(4, getApellidos());
          parametro.setString(5, getDireccion());
          parametro.setString(6, getTelefono());
          parametro.setString(7, getFecha_nacimiento());
          parametro.setFloat(8,getSalario());
          parametro.setBoolean(9,getGenero());
          parametro.setInt(10, getId_profesion());
          int executar = parametro.executeUpdate();
          System.out.println("Se inserto " + Integer.toString(executar)  + " Registo");
          cn.cerrar_conexion();
      }catch(SQLException ex){
  System.out.println("Error: " + ex.getMessage());
  }
      
  }
  
  @Override
  public void actualizar(){
    try{
      PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "update docentes set codigo=?,nit=?,nombres=?,apellidos=?,direccion=?,telefono=?,fecha_nacimiento=?,salario=?,genero=?,id_profesion=? where id_docente=?;";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setString(1, getCodigo());
          parametro.setString(2, getNit());
          parametro.setString(3, getNombres());
          parametro.setString(4, getApellidos());
          parametro.setString(5, getDireccion());
          parametro.setString(6, getTelefono());
          parametro.setString(7, getFecha_nacimiento());
          parametro.setFloat(8,getSalario());
          parametro.setBoolean(9,getGenero());
          parametro.setInt(10, getId_profesion());
          int executar = parametro.executeUpdate();
          System.out.println("Se actualizo " + Integer.toString(executar)  + " Registo");
          cn.cerrar_conexion();
      }catch(SQLException ex){
  System.out.println("Error: " + ex.getMessage());
  }
      
  }
  
  @Override
  public void borrar(){
    try{
      PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "delete from docentes where id_docente=?;";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setInt(1,getId());
          int executar = parametro.executeUpdate();
          System.out.println("Se borro " + Integer.toString(executar)  + " Registo");
          cn.cerrar_conexion();
      }catch(SQLException ex){
  System.out.println("Error: " + ex.getMessage());
  }
      
  }
  
  }  
    
