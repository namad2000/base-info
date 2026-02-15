package ir.online.info.base.application.port.in.model.result;

import io.qoop.domain.model.UpdateModel;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CountryResult extends UpdateModel<Long> {
    private String name;
    private String isoCode;
}
