import dao.GenericDao;
import model.Pessoa;

void main(){

    try{
        GenericDao<Pessoa> daoPessoa = new GenericDao<>(
                "Pessoas.dat");
        if(daoPessoa.deletar(new Pessoa("111.111.111-01",
                "João da Silva"))){
            System.out.println("Salvo com sucesso");
        }else{
            System.out.println("Falha ao salvar");
        }
        System.out.println(daoPessoa.read());
    }catch(IOException | ClassNotFoundException ex){
        System.out.println("Falha ao manipular arquivo");
    }

}