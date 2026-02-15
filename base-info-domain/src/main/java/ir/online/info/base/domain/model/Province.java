package ir.online.info.base.domain.model;

import io.qoop.domain.model.UpdateModel;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Province extends UpdateModel<Long> {

    private Country country;
    private String name;
    private String code;

    @Builder.Default
    private Set<City> cities = new HashSet<>();
}
