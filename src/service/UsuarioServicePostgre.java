package service;

import database.ConFactory;
import model.Usuario;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioServicePostgre {

    public boolean salvar(Usuario usuario) throws SQLException,
            IOException, ClassNotFoundException {
        ConFactory factory = new ConFactory();
        try(Connection con = factory.getConnection()){
            PreparedStatement stmt = con.prepareStatement(
                    "INSERT INTO usuario (email,senha)" +
                            "VALUES (?,?)"
            );
            stmt.setString(1, usuario.getEmail());
            stmt.setString(2, usuario.getSenha());
            return stmt.executeUpdate()>0;
        }
    }

    public List<Usuario> getUsuarios() throws SQLException,
            IOException, ClassNotFoundException {
        List<Usuario> usuarios = new ArrayList<>();
        ConFactory conFactory = new ConFactory();
        try(Connection connection = conFactory.getConnection()){
            PreparedStatement stmt = connection.prepareStatement(
                    "SELECT * FROM usuario");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                int id = rs.getInt("id");
                String email = rs.getString("email");
                String senha = rs.getString("senha");
                Usuario usuario = new Usuario(id, email, senha);
                usuarios.add(usuario);
            }
        }
        return usuarios;
    }

}
