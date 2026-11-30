package service;

import dao.GenericDao;
import exceptions.BusinessException;
import model.Pessoa;
import model.Produto;

import java.io.IOException;
import java.util.Set;

public class ProdutoService {

    private GenericDao<Produto> produtoDao;

    public ProdutoService() throws IOException {
        produtoDao = new GenericDao<>("Produtos.dat");
    }

    public boolean salvar(Produto produto) throws IOException,
            ClassNotFoundException, BusinessException {
        Set<Produto> produtos = produtoDao.read();
        if(produtos.contains(produto)){
            throw new BusinessException("Produto já cadastrado");
        }
        if(produto.getPreco()<0){
            throw new BusinessException("Preço deve ser maior que zero");
        }
        return produtoDao.create(produto);
    }

    //TODO: fazer o resto (deletar, atualizar e listar)

}
