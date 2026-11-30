package service;

import dao.GenericDao;
import exceptions.CpfDuplicadoException;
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
            ClassNotFoundException, CpfDuplicadoException {
        Set<Pessoa> pessoas = pessoaDao.read();
        if(pessoas.contains(pessoa)){
            throw new CpfDuplicadoException(
                    "Já existe usuário com esse CPF");
        }
        return pessoaDao.create(pessoa);
    }
}
