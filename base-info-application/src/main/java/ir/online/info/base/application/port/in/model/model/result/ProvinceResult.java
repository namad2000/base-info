package ir.online.info.base.application.port.in.model.model.result;

import io.qoop.domain.model.UpdateModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ProvinceResult extends UpdateModel<UUID> {
    private String country;
    private String name;
    private String code;
}
