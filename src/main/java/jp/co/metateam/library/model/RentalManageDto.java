package jp.co.metateam.library.model;

import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RentalManageDto {

    private Long id;

    @NotEmpty(message = "社員番号を選択してください")
    private String employeeId;

    @NotEmpty(message = "在庫管理番号を選択してください")
    private String stockId;

    @NotNull(message = "貸出ステータスを選択してください")
    private Integer status;

    @NotNull(message = "貸出予定日を入力してください")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date expectedRentalOn;

    @NotNull(message = "返却予定日を入力してください")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date expectedReturnOn;
}