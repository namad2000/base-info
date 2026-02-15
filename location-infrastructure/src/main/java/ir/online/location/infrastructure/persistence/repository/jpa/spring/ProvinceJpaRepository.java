package ir.online.location.infrastructure.persistence.repository.jpa.spring;

import ir.online.identity.domain.model.Country;
import ir.online.location.infrastructure.persistence.entity.CountryEntity;
import ir.online.location.infrastructure.persistence.entity.ProvinceEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProvinceJpaRepository extends JpaRepository<ProvinceEntity, Long> {

    Optional<ProvinceEntity> findByName(String name);
    boolean existsByCountryAndNameAndCode(CountryEntity country, String name, String code);

    Page<ProvinceEntity> findAllByCountry(CountryEntity countryEntity, PageRequest page);
}
