package ir.online.info.base.domain.repository.jpa;

import io.qoop.domain.model.PageData;
import io.qoop.domain.repository.DomainRepository;
import ir.online.info.base.domain.model.Country;

import java.util.Optional;


public interface CountryRepository extends DomainRepository<Country, Long> {

    Optional<Country> findByName(String name);

    boolean existsByName(String name);

    boolean existsByIsoCode(String isoCode);

    PageData<Country> findAllSortedByName(Integer pageNumber, Integer pageSize);
}
