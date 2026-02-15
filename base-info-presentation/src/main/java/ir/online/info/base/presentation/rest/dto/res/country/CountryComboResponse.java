package ir.online.info.base.presentation.rest.dto.res.country;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CountryComboResponse {

    private UUID id;
    private String name;
}
