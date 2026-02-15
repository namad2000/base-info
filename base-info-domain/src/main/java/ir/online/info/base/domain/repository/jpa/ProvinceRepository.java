package ir.online.info.base.domain.repository.jpa;

import io.qoop.domain.model.PageData;
import io.qoop.domain.repository.DomainRepository;
import ir.online.info.base.domain.model.Country;
import ir.online.info.base.domain.model.Province;

public interface ProvinceRepository extends DomainRepository<Province, Long> {
    Boolean existById(Long id);

    boolean existsByCountryAndNameAndCode(Country country, String name, String code);

    PageData<Province> findAllByCountry(Country country, Integer pageNumber, Integer pageSize);
}
