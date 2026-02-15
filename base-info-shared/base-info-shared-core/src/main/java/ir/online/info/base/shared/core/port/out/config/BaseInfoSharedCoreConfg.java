package ir.online.info.base.shared.core.port.out.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

/**
 * Author: davood akbari
 * Email: daak1365@gmail.com
 * Created: 2/15/2026 8:33 PM
 * Package: ir.online.info.base.shared.core.port.out.config
 */


@Configuration
@EnableFeignClients("ir.online.info.base.shared.core.port.out.client")
public class BaseInfoSharedCoreConfg {
}
