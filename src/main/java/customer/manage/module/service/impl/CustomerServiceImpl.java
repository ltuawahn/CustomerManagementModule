package customer.manage.module.service.impl;

import customer.manage.module.dto.request.CreateCustomerRequest;
import customer.manage.module.dto.request.CustomerSearchRequest;
import customer.manage.module.dto.request.UpdateCustomerRequest;
import customer.manage.module.dto.response.CustomerResponse;
import customer.manage.module.entity.Customer;
import customer.manage.module.exception.AppException;
import customer.manage.module.repository.CustomerRepository;
import customer.manage.module.service.CustomerService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Data
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    private CustomerResponse mapToResponse(Customer customer) {

        CustomerResponse response = new CustomerResponse();

        response.setCustomerId(customer.getCustomerId());
        response.setCustomerCode(customer.getCustomerCode());
        response.setCustomerName(customer.getCustomerName());
        response.setCustomerType(customer.getCustomerType());
        response.setPhoneNumber(customer.getPhoneNumber());
        response.setEmail(customer.getEmail());
        response.setAddress(customer.getAddress());
        response.setStatus(customer.getStatus());

        return response;
    }
    @Override // anotation đánh dấu lớp con ghi đè lên lớp cha
    public CustomerResponse createCustomer(CreateCustomerRequest request){

        boolean exists = customerRepository.existsByCustomerCodeAndIsDeletedFalse(request.getCustomerCode());

        if (exists) {
            throw new AppException("Mã khách hàng đã tồn tại");
        }
        Customer customer = new Customer();
        customer.setCustomerCode(request.getCustomerCode());
        customer.setCustomerName(request.getCustomerName());
        customer.setCustomerType(request.getCustomerType());
        customer.setPhoneNumber(request.getPhoneNumber());
        customer.setEmail(request.getEmail());
        customer.setAddress(request.getAddress());
        customer.setStatus(request.getStatus());

        customerRepository.save(customer);
        return mapToResponse(customer);
    }

    @Override
    public CustomerResponse updateCustomer(Long customerId, UpdateCustomerRequest request) {
        Customer customer = customerRepository.findByCustomerIdAndIsDeletedFalse(customerId).orElseThrow(() -> new AppException("Customer not found"));

        customer.setCustomerName(request.getCustomerName());
        customer.setCustomerType(request.getCustomerType());
        customer.setPhoneNumber(request.getPhoneNumber());
        customer.setEmail(request.getEmail());
        customer.setAddress(request.getAddress());
        customer.setStatus(request.getStatus());

        customerRepository.save(customer);
        return  mapToResponse(customer);
    }

    @Override
    public CustomerResponse getCustomer(Long customerId){
        Customer customer = customerRepository.findByCustomerIdAndIsDeletedFalse(customerId).orElseThrow(() -> new AppException("Customer not found"));
        return mapToResponse(customer);
    }

    @Override
    public List<CustomerResponse> getListCustomer(){
        return customerRepository.findAll()
                .stream()
                .filter(customer -> !customer.getIsDeleted()) // lọc dữ liệu loại bỏ khách hàng đã bị xóa
                .map(customer -> mapToResponse(customer))
                .toList();
    }

    @Override
    public CustomerResponse deleteCustomer(Long customerId){
        Customer customer = customerRepository.findByCustomerIdAndIsDeletedFalse(customerId).orElseThrow(() -> new AppException("Customer not found"));
        customer.setIsDeleted(true); // đánh dấu đã xoá mềm
        customerRepository.save(customer);

        return mapToResponse(customer);
    }

    @Override
    public List<CustomerResponse> searchListCustomer(CustomerSearchRequest request){

        return customerRepository.findAllByCustomerCodeContainingAndIsDeletedFalse(request.getCustomerCode()).stream().map(this::mapToResponse).toList();
    }

}
