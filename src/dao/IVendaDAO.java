package Br.com.Oliveira.dao;

import Br.com.Oliveira.Generic.IGenericDAO;
import Br.com.Oliveira.domain.Venda;
import Br.com.Oliveira.exceptions.DAOException;
import Br.com.Oliveira.exceptions.TipoChaveNaoEncontradaException;

public interface IVendaDAO extends IGenericDAO<Venda, String> {

    public void finalizarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException;

    public void cancelarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException;
}