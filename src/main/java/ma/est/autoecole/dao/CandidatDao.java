package ma.est.autoecole.dao;
import java.util.List;
import ma.est.autoecole.model.Candidat;
public interface CandidatDao {
 List<Candidat> search(String mot, Integer forfaitId) throws Exception;
 void insert(Candidat c) throws Exception;
 void delete(int id) throws Exception;
 int count() throws Exception;
 int countLessons(int candidatId) throws Exception;
 int forfaitLimit(int candidatId) throws Exception;
}
