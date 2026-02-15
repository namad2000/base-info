package ir.online.location.infrastructure.persistence.repository.jpa.spring;

import ir.online.location.infrastructure.persistence.entity.CountryEntity;
import ir.online.location.infrastructure.persistence.entity.ProvinceEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CountryJpaRepository extends JpaRepository<CountryEntity, Long> {

    Optional<CountryEntity> findByNameEqualsIgnoreCase(String name);
    boolean existsByNameEqualsIgnoreCase(String name);
    boolean existsByIsoCodeEqualsIgnoreCase(String isoCode);

    Page<CountryEntity> findAllByOrderByNameAsc(PageRequest page);
}
