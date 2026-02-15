package ir.online.info.base.application.port.in.model.model.result;

import io.qoop.application.model.cmd.UpdateCmd;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CountryResult extends UpdateCmd<Long> {
    private String name;
    private String isoCode;
}
