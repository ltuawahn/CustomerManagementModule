package customer.manage.module.entity;

import customer.manage.module.enums.CustomerType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;


@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long customerId;

    @Column(nullable = false, unique = true, length = 50)
     String customerCode;

    @Column(nullable = false, length = 255)
     String customerName;

    @Enumerated(EnumType.STRING)
    @NotNull
   CustomerType customerType;

    String phoneNumber;
    @Email
    String email;
    String address;
    Integer status; // status nhận 0 hoặc 1

   Boolean isDeleted = false;

}
