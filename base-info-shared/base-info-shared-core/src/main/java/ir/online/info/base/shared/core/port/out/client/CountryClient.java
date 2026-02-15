package ir.online.info.base.shared.core.port.out.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "base-info")
public interface CountryClient {
    @GetMapping(value = "/api/info/base/country/exist/{id}")
    Boolean existById(@PathVariable UUID id);
}