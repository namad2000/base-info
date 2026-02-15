package ir.online.info.base.infrastructure.persistence.repository.jpa.jpa.spring;

import ir.online.info.base.infrastructure.persistence.repository.jpa.entity.CountryEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CountryJpaRepository extends JpaRepository<CountryEntity, UUID> {

    Optional<CountryEntity> findByNameEqualsIgnoreCase(String name);
    boolean existsByNameEqualsIgnoreCase(String name);
    boolean existsByIsoCodeEqualsIgnoreCase(String isoCode);

    Page<CountryEntity> findAllByOrderByNameAsc(PageRequest page);
}
