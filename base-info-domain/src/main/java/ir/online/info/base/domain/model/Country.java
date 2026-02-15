package ir.online.info.base.domain.model;

import io.qoop.domain.model.UpdateModel;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Country extends UpdateModel<UUID> {

    private String name;
    private String isoCode;

    @Builder.Default
    private Set<Province> provinces = new HashSet<>();
}
