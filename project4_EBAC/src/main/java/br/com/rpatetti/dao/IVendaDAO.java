/**
 * 
 */
package br.com.rpatetti.dao;

import br.com.rpatetti.dao.generic.IGenericDAO;
import br.com.rpatetti.domain.Venda;
import br.com.rpatetti.exceptions.DAOException;
import br.com.rpatetti.exceptions.TipoChaveNaoEncontradaException;

/**
 * 
 *
 */
public interface IVendaDAO extends IGenericDAO<Venda, String> {

	public void finalizarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException;
	
	public void cancelarVenda(Venda venda) throws TipoChaveNaoEncontradaException, DAOException;
}
