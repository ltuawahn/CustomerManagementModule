package customer.manage.module.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
// formart dữ liệu trả về chung
public class MethodResult<T> {// <T> nghĩa là data có thể chứa bất kỳ kiểu nào

    private T data;

    private String message;

    private boolean status;

    private boolean success;

    private Integer totalRecord;
}