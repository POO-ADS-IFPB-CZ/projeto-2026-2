import model.Usuario;
import service.UsuarioServicePostgre;

import java.sql.SQLException;

void main(){

    UsuarioServicePostgre service = new UsuarioServicePostgre();
    try{
        System.out.println(service.getUsuarios());
    } catch (SQLException e) {
        throw new RuntimeException(e);
    } catch (IOException e) {
        throw new RuntimeException(e);
    } catch (ClassNotFoundException e) {
        throw new RuntimeException(e);
    }


}