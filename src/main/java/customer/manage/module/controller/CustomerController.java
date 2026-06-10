package customer.manage.module.controller;

import customer.manage.module.common.MethodResult;
import customer.manage.module.dto.request.CreateCustomerRequest;
import customer.manage.module.dto.request.CustomerSearchRequest;
import customer.manage.module.dto.request.UpdateCustomerRequest;
import customer.manage.module.dto.response.CustomerResponse;
import customer.manage.module.entity.Customer;
import customer.manage.module.service.CustomerService;
import customer.manage.module.service.impl.CustomerServiceImpl;
import jakarta.validation.Valid;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService; // chắc chắn là biến cố định thì dùng final để không thay đổi

    @PostMapping
    public MethodResult<CustomerResponse> createCustomer(@Valid @RequestBody CreateCustomerRequest request){
        CustomerResponse response = customerService.createCustomer(request);
        return new MethodResult<CustomerResponse>(response, "Create customer successfully", true, true, 1);
    }

    @PutMapping("/{customerId}")
    public MethodResult<CustomerResponse> updateCustomer(@PathVariable Long customerId, @RequestBody UpdateCustomerRequest request){
        CustomerResponse response = customerService.updateCustomer(customerId, request);
        return new MethodResult<CustomerResponse>(response, "Update customer successfully", true, true, 1);
    }
    // ** @PathVariable là 1 anotation lấy thông tin dựa trên id

    @GetMapping("/{customerId}")
    public MethodResult<CustomerResponse> getCustomer(@PathVariable Long customerId){
        CustomerResponse response = customerService.getCustomer(customerId);
        return new MethodResult<CustomerResponse>(response, "Get customer successfully", true, true, 1);
    }

    @GetMapping
    public MethodResult<List<CustomerResponse>> getListCustomer(){
        List<CustomerResponse> response = customerService.getListCustomer();
        return new MethodResult<List<CustomerResponse>>(response, "Get list customer successfully", true, true,response.size());
    }

    @DeleteMapping("/{customerId}")
    public MethodResult<CustomerResponse> deleteCustomer(@PathVariable Long customerId){
        customerService.deleteCustomer(customerId);
        return new MethodResult( "Deleted successfully", "Delete customer successfully", true, true, 0);
    }

    @PostMapping("/{search}")
    public MethodResult<List<CustomerResponse>> searchListCustomer(@RequestBody CustomerSearchRequest request){
        List<CustomerResponse> response = customerService.searchListCustomer(request);
        return new MethodResult<List<CustomerResponse>>( response, "Search customer successfully", true, true, 0);
    }

}
