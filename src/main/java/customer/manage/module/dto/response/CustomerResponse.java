package customer.manage.module.dto.response;

import customer.manage.module.enums.CustomerType;
import lombok.Data;

@Data

public class CustomerResponse {
    private Long customerId;
    private String customerCode;
    private String customerName;
    private CustomerType customerType;
    private String phoneNumber;
    private String email;
    private String address;
    private Integer status;
}
