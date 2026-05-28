package hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.dto;

import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.enums.MovementType;
import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.model.enums.WatchStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class WatchUpdateDTO {
    @NotBlank(message = "Tên dòng máy không được để trống")
    private String model_name;

    @NotBlank(message = "Thương hiệu không được để trống")
    private String brand;

    @NotNull(message = "Giá tiền không được để trống")
    @Min(value = 0, message = "Vui lòng nhập giá tiền > 0")
    private Double price;

    private MovementType movement_type;

    private WatchStatus status;
}
