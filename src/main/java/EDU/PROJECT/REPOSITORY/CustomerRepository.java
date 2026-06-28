package EDU.PROJECT.REPOSITORY;

import org.springframework.data.jpa.repository.JpaRepository;
import EDU.PROJECT.ENTITY.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

	Customer findTopByOrderByIdDesc();
}
