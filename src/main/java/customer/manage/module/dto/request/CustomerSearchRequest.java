package customer.manage.module.dto.request;

import customer.manage.module.enums.CustomerType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerSearchRequest {
    private String customerCode;
    private String customerName;
    private Integer status;
    private CustomerType customerType;
}
