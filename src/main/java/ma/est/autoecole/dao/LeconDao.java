package ma.est.autoecole.dao;

import java.util.List;
import ma.est.autoecole.model.Lecon;

public interface LeconDao {
	List<Lecon> findAll() throws Exception;

	void insert(Lecon l) throws Exception;

	void delete(int id) throws Exception;

	int count() throws Exception;

	boolean hasOverlap(int moniteurId, java.time.LocalDate date, java.time.LocalTime debut, java.time.LocalTime fin)
			throws Exception;
}
