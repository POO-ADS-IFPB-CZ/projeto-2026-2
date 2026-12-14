package service;

import database.ConFactory;
import model.Usuario;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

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

}
