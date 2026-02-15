package ir.online.info.base.shared.api.port.in.model.out;

import java.util.UUID;

/**
 * Author: davood akbari
 * Email: daak1365@gmail.com
 * Created: 2/15/2026 8:15 PM
 * Package: ir.online.info.base.shared.api.port.out
 */

public interface CountryPort {
    boolean existById(UUID countryId);
}
