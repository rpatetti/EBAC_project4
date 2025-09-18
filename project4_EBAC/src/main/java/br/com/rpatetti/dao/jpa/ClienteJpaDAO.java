/**
 * 
 */
package br.com.rpatetti.dao.jpa;

import br.com.rpatetti.dao.generic.jpa.GenericJpaDAO;
import br.com.rpatetti.domain.jpa.ClienteJpa;

/**
 * 
 *
 */
public class ClienteJpaDAO extends GenericJpaDAO<ClienteJpa, Long> implements IClienteJpaDAO {

	public ClienteJpaDAO() {
		super(ClienteJpa.class);
	}

}
