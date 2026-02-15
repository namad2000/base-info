package ir.online.info.base.application.port.in.model.model.cmd;

import io.qoop.validation.api.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterCountryCmd {
    @NotEmpty
    private String name;

    @NotEmpty
    private String isoCode;
}
