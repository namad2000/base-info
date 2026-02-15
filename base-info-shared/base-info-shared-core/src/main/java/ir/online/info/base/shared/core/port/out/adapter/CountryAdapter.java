package ir.online.info.base.shared.core.port.out.adapter;

import ir.online.info.base.shared.api.port.in.model.out.CountryPort;
import ir.online.info.base.shared.core.port.out.client.CountryClient;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

/**
 * Author: davood akbari
 * Email: daak1365@gmail.com
 * Created: 2/15/2026 8:15 PM
 * Package: ir.online.info.base.shared.core.port.out
 */

@RequiredArgsConstructor
public class CountryAdapter implements CountryPort {

    private final CountryClient client;

    @Override
    public boolean existById(UUID countryId) {
        return client.existById(countryId);
    }
}
