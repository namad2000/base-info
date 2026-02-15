package ir.online.info.base.domain.repository.jpa;

import io.qoop.domain.model.PageData;
import io.qoop.domain.repository.DomainRepository;
import ir.online.info.base.domain.model.City;
import ir.online.info.base.domain.model.Province;

import java.util.Optional;


public interface CityRepository extends DomainRepository<City, Long> {

    Optional<City> findByName(String name);

    boolean existsByProvinceAndNameAndCode(Province province, String name, String code);

    PageData<City> findAllByProvince(Province province, Integer pageNumber, Integer pageSize);
}
