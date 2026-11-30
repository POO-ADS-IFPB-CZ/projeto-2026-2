import dao.GenericDao;
import model.Pessoa;

void main(){

    try{
        GenericDao<Pessoa> daoPessoa = new GenericDao<>(
                "Pessoas.dat");
        if(daoPessoa.create(new Pessoa("111.111.111-01",
                "João"))){
            System.out.println("Salvo com sucesso");
        }else{
            System.out.println("Falha ao salvar");
        }
    }catch(IOException | ClassNotFoundException ex){
        System.out.println("Falha ao manipular arquivo");
    }

}