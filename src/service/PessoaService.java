package service;

import dao.GenericDao;
import exceptions.BusinessException;
import model.Pessoa;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;

//Gerenciar as regras de negócio
public class PessoaService {

    GenericDao<Pessoa> pessoaDao;

    public PessoaService(File parent) throws IOException {
        String path = parent.getAbsolutePath()+"/Pessoas.dat";
        pessoaDao = new GenericDao<>(path);
    }

    public PessoaService() throws IOException {
        pessoaDao = new GenericDao<>("Pessoas.dat");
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

    public boolean deletar(Pessoa pessoa) throws IOException,
            ClassNotFoundException {
        return pessoaDao.deletar(pessoa);
    }

    public List<Pessoa> listar() throws IOException,
            ClassNotFoundException {
        return pessoaDao.read().stream().toList();
    }

    //TODO: Criar método para atualizar. Tratar exceções
    public boolean atualizar(Pessoa pessoa) throws BusinessException,
            IOException, ClassNotFoundException {
        if(pessoa.getIdade()<18){
            throw new BusinessException(
                    "Idade deve ser maior que 18");
        }
        return pessoaDao.update(pessoa);
    }

}
