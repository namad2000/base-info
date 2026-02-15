package ir.online.info.base.domain.model;

import io.qoop.domain.model.ActiveModel;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class City extends ActiveModel<Long> {

    private Province province;
    private String name;
    private String code;
}
