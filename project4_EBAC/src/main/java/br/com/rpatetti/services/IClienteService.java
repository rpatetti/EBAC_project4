/**
 * 
 */
package br.com.rpatetti.services;

import br.com.rpatetti.domain.Cliente;
import br.com.rpatetti.exceptions.DAOException;
import br.com.rpatetti.services.generic.IGenericService;

/**
 * 
 *
 */
public interface IClienteService extends IGenericService<Cliente, Long> {

//	Boolean cadastrar(Cliente cliente) throws TipoChaveNaoEncontradaException;
//
	Cliente buscarPorCPF(Long cpf) throws DAOException;
//
//	void excluir(Long cpf);
//
//	void alterar(Cliente cliente) throws TipoChaveNaoEncontradaException;

}
