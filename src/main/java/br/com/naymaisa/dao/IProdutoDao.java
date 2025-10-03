package br.com.naymaisa.dao;

import br.com.naymaisa.domain.Produto;

public interface IProdutoDao {
    Produto cadastrar(Produto produto);
    Produto buscarPorCodigo(String codigo);
    Produto alterar(Produto produto);
    void excluir(Produto produto);
}