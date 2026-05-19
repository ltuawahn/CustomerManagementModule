package customer.manage.module.dto.request;

import customer.manage.module.enums.CustomerType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateCustomerRequest {
        @NotBlank
        @Size(max = 255)
        private String customerName;

        @NotNull
        @Enumerated
        private CustomerType customerType;

        private String phoneNumber;
        private String email;

        private String address;
        @Min(0)
        @Max(1)
        private Integer status;
}

