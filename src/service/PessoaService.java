package service;

import dao.GenericDao;
import exceptions.BusinessException;
import model.Pessoa;

import java.io.IOException;
import java.util.Set;

//Gerenciar as regras de negócio
public class PessoaService {

    GenericDao<Pessoa> pessoaDao;

    public PessoaService() throws IOException {
        pessoaDao = new GenericDao<>("Pessoa.dat");
    }

    public boolean salvar(Pessoa pessoa) throws IOException,
            ClassNotFoundException, BusinessException{
        Set<Pessoa> pessoas = pessoaDao.read();

        if(pessoas.contains(pessoa)){
            throw new BusinessException(
                    "Já existe usuário com esse CPF");
        }

        if(pessoa.getIdade()<18){
            throw new BusinessException(
                    "Pessoa deve ter mais de 18 anos"
            );
        }

        return pessoaDao.create(pessoa);
    }
}
