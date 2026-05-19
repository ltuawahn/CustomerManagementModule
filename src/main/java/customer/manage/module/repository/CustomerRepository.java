package customer.manage.module.repository;

import customer.manage.module.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface CustomerRepository extends JpaRepository<Customer, Long> {
    boolean existsByCustomerCodeAndIsDeletedFalse(String customerCode);
    Optional<Customer> findByCustomerIdAndIsDeletedFalse(Long customerId);// “Tìm khách hàng theo customerId và khách hàng đó chưa bị xóa”
    List<Customer> findAllByCustomerCodeContainingAndIsDeletedFalse(String customerCode);

}
