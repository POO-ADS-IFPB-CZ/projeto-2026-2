import model.Usuario;
import service.UsuarioServicePostgre;

import java.sql.SQLException;

void main(){

    UsuarioServicePostgre service = new UsuarioServicePostgre();
    try{
        if(service.salvar(new Usuario(1,
                "paulo@gmail.com",
                "123456"))){
            System.out.println("Salvo com sucesso");
        }
    } catch (SQLException e) {
        throw new RuntimeException(e);
    } catch (IOException e) {
        throw new RuntimeException(e);
    } catch (ClassNotFoundException e) {
        throw new RuntimeException(e);
    }


}