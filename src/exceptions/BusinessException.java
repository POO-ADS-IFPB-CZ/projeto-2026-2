package exceptions;

//Esta exceção trata todas as exceções de negócio
public class BusinessException
        extends Exception{

    public BusinessException(String mensagem){
        super(mensagem);
    }

}
