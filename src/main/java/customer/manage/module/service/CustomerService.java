package customer.manage.module.service;

import customer.manage.module.dto.request.CreateCustomerRequest;
import customer.manage.module.dto.request.CustomerSearchRequest;
import customer.manage.module.dto.request.UpdateCustomerRequest;
import customer.manage.module.dto.response.CustomerResponse;
import customer.manage.module.entity.Customer;
import customer.manage.module.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public interface CustomerService {
     CustomerResponse createCustomer(CreateCustomerRequest request);
     CustomerResponse updateCustomer(Long customerId,UpdateCustomerRequest request);
     CustomerResponse getCustomer(Long customerId);
     List<CustomerResponse> getListCustomer();
     CustomerResponse deleteCustomer(Long customerId);
     List<CustomerResponse> searchListCustomer(CustomerSearchRequest request);

}
