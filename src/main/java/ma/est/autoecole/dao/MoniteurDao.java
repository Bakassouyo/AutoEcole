package ma.est.autoecole.dao;

import java.util.List;
import ma.est.autoecole.model.Moniteur;

public interface MoniteurDao {
	List<Moniteur> findAll() throws Exception;

	void insert(Moniteur m) throws Exception;

	void delete(int id) throws Exception;

	int count() throws Exception;
}
