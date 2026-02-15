package ir.online.info.base.infrastructure.persistence.repository.jpa;

import io.qoop.domain.model.PageData;
import ir.online.info.base.domain.model.Country;
import ir.online.info.base.domain.model.Province;
import ir.online.info.base.domain.repository.jpa.ProvinceRepository;
import ir.online.info.base.infrastructure.persistence.entity.CountryEntity;
import ir.online.info.base.infrastructure.persistence.entity.ProvinceEntity;
import ir.online.info.base.infrastructure.persistence.mapper.CountryMapper;
import ir.online.info.base.infrastructure.persistence.mapper.ProvinceMapper;
import ir.online.info.base.infrastructure.persistence.repository.jpa.spring.ProvinceJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProvinceRepositoryAdapter implements ProvinceRepository {

    private final ProvinceJpaRepository provinceJpaRepository;
    private final ProvinceMapper provinceMapper;
    private final CountryMapper countryMapper;


    @Override
    public Province save(Province domain) {
        ProvinceEntity entity = provinceMapper.toEntity(domain);
        entity = provinceJpaRepository.save(entity);
        return provinceMapper.toDomain(entity);
    }

    @Override
    public Optional<Province> findById(Long id) {
        return provinceJpaRepository.findById(id)
                .map(provinceMapper::toDomain);
    }

    @Override
    public Boolean existById(Long id) {
        return provinceJpaRepository.existsById(id);
    }

    @Override
    public boolean existsByCountryAndNameAndCode(Country country, String name, String code) {
        CountryEntity countryEntity = countryMapper.toEntity(country);
        return provinceJpaRepository.existsByCountryAndNameAndCode(countryEntity, name, code);
    }

    @Override
    public PageData<Province> findAllByCountry(Country country, Integer pageNumber, Integer pageSize) {
        Page<ProvinceEntity> all = provinceJpaRepository.findAllByCountry(countryMapper.toEntity(country), PageRequest.of(pageNumber, pageSize));
        return PageData.of(
                all.getTotalElements(),
                all.getTotalPages(),
                all.getContent().stream()
                        .map(provinceMapper::toDomain)
                        .toList());
    }

    @Override
    public PageData<Province> findAll(Integer pageNumber, Integer pageSize) {
        Page<ProvinceEntity> all = provinceJpaRepository.findAll(PageRequest.of(pageNumber, pageSize));
        return PageData.of(
                all.getTotalElements(),
                all.getTotalPages(),
                all.getContent().stream()
                        .map(provinceMapper::toDomain)
                        .toList());
    }

    @Override
    public void delete(Province domain, boolean logical) {
        Long id = domain.getId();
        provinceJpaRepository.findById(id).ifPresent(provinceJpaRepository::delete);
    }
}
