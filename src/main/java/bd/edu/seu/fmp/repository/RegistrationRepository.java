package bd.edu.seu.fmp.repository;

import bd.edu.seu.fmp.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface RegistrationRepository extends JpaRepository<Registration,Integer> {

    Optional<Registration> findByNumber(String number);
//    Optional<Registration> findByRegistrationType(String type);
    Registration findByName(String number);

}
