package ir.online.info.base.application.port.in.model.cmd;

import io.qoop.validation.api.NotEmpty;
import io.qoop.validation.api.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterProvinceCmd {

    @NotNull
    private Long countryId;

    @NotEmpty
    private String name;

    @NotEmpty
    private String code;
}
