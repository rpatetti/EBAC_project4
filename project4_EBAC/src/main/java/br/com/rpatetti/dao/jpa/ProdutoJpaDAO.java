/**
 * 
 */
package br.com.rpatetti.dao.jpa;

import br.com.rpatetti.dao.generic.jpa.GenericJpaDAO;
import br.com.rpatetti.domain.jpa.ProdutoJpa;

/**
 * 
 *
 */
public class ProdutoJpaDAO extends GenericJpaDAO<ProdutoJpa, Long> implements IProdutoJpaDAO {

	public ProdutoJpaDAO() {
		super(ProdutoJpa.class);
	}

}
