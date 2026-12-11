package ma.est.autoecole.dao;

import java.util.List;
import ma.est.autoecole.model.Forfait;

public interface ForfaitDao {
	List<Forfait> findAll() throws Exception;
}
