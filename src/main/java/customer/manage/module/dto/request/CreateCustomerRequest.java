package customer.manage.module.dto.request;

import customer.manage.module.enums.CustomerType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateCustomerRequest {
    @NotBlank // field dữ liệu không được rỗng và khoảng trống
    @Size(max = 50)
    private String customerCode;

    @NotBlank
    @Size(max =255 )
    private String customerName;

    @NotNull
    @Enumerated(EnumType.STRING)
    private CustomerType customerType;

    private String phoneNumber;
    @Email
    private String email;
    private String address;

    @Min(0)
    @Max(1)
    private Integer status;
}
