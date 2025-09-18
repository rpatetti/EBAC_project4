/**
 * 
 */
package br.com.rpatetti.services;

import br.com.rpatetti.dao.IProdutoDAO;
import br.com.rpatetti.domain.Produto;
import br.com.rpatetti.services.generic.GenericService;

/**
 * 
 *
 */
public class ProdutoService extends GenericService<Produto, String> implements IProdutoService {

	public ProdutoService(IProdutoDAO dao) {
		super(dao);
	}

}
