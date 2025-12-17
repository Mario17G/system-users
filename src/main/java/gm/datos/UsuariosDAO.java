package gm.datos;
import gm.dominio.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import static gm.conexion.Conexion.getConexion;

public class UsuariosDAO {

    public List<Usuario> listarUsuarios(){
        List<Usuario> usuarios = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;
        Connection con = getConexion();
        String sql = "SELECT * FROM usuario ORDER BY id_usuario;";
        try{
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while(rs.next()){
                var usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setEmail(rs.getString("email"));
                usuario.setTelefono(rs.getString("telefono"));
                usuarios.add(usuario);
            }
        }catch(Exception e){
            System.out.println("Ocurrio un error al seleccionar datos: " + e.getMessage());
        }finally {
            try{
                con.close();
            }catch(Exception e){
                System.out.println("Ocurrio un error al cerrar conexion: " + e.getMessage());
            }
        }
        return usuarios;
    }

    public boolean agregarUsuario(Usuario usuario){
        PreparedStatement ps;
        Connection con = getConexion();
        String sql = "INSERT INTO usuario(nombre, email, telefono) " +
                " VALUES(?, ?, ?)";
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getTelefono());
            ps.execute();
            return true;
        }catch (Exception e){
            System.out.println("Error al agregar usuario: " + e.getMessage());
        }finally {
            try {
                con.close();
            }catch(Exception e){
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return false;
    }

    public Usuario obtenerUsuarioPorId(Integer id){
        Usuario usuario = null;
        PreparedStatement ps = null;
        Connection con = getConexion();
        ResultSet rs = null;
        String sql = "SELECT * FROM usuario WHERE id_usuario = ?;";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {

                usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setEmail(rs.getString("email"));
                usuario.setTelefono(rs.getString("telefono"));
            }

        } catch (Exception e){
            System.out.println("Error al obtener usuario: " + e.getMessage());
        } finally {
            try{
                con.close();
            }catch (Exception e){
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }

        return usuario;
    }

    public boolean modificarUsuario(Usuario usuario){
        PreparedStatement ps;
        Connection con = getConexion();
        String sql = "UPDATE usuario SET nombre=?,email=?, telefono=? WHERE id_usuario = ?;";
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getTelefono());
            ps.setInt(4, usuario.getIdUsuario());
            ps.execute();
            return true;
        }catch(Exception e){
            System.out.println("Error al modificar usuario: " + e.getMessage());
        }finally {
            try{
                con.close();
            }catch (Exception e){
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return false;
    }

    public boolean eliminarUsuario(Usuario usuario){
        PreparedStatement ps;
        Connection con = getConexion();
        String sql = "DELETE FROM usuario WHERE id_usuario = ?;";
        try{
            ps = con.prepareStatement(sql);
            ps.setInt(1, usuario.getIdUsuario());
            ps.execute();
            return true;
        }catch(Exception e){
            System.out.println("Error al eliminar usuario: " + e.getMessage());
        }finally {
            try{
                con.close();
            }catch(Exception e){
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
        return false;
    }

}
