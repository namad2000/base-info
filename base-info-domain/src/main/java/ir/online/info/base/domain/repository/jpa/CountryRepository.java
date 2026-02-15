package ir.online.info.base.domain.repository.jpa;

import io.qoop.domain.model.PageData;
import io.qoop.domain.repository.DomainRepository;
import ir.online.info.base.domain.model.Country;

import java.util.Optional;
import java.util.UUID;


public interface CountryRepository extends DomainRepository<Country, UUID> {

    Optional<Country> findByName(String name);

    boolean existsByName(String name);

    boolean existsByIsoCode(String isoCode);

    PageData<Country> findAllSortedByName(Integer pageNumber, Integer pageSize);
}
