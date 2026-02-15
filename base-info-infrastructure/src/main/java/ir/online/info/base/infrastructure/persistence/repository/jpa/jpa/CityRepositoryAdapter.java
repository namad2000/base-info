package ir.online.info.base.infrastructure.persistence.repository.jpa.jpa;


import io.qoop.domain.model.PageData;
import ir.online.info.base.domain.model.City;
import ir.online.info.base.domain.model.Province;
import ir.online.info.base.domain.repository.jpa.CityRepository;
import ir.online.info.base.infrastructure.persistence.repository.jpa.entity.CityEntity;
import ir.online.info.base.infrastructure.persistence.repository.jpa.mapper.CityMapper;
import ir.online.info.base.infrastructure.persistence.repository.jpa.mapper.ProvinceMapper;
import ir.online.info.base.infrastructure.persistence.repository.jpa.jpa.spring.CityJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class CityRepositoryAdapter implements CityRepository {

    private final CityJpaRepository cityJpaRepository;
    private final CityMapper cityMapper;
    private final ProvinceMapper provinceMapper;

    @Override
    public City save(City city) {
        CityEntity countryEntity = cityMapper.toEntity(city);
        countryEntity = cityJpaRepository.save(countryEntity);
        return cityMapper.toDomain(countryEntity);
    }

    @Override
    public Optional<City> findById(UUID id) {
        return cityJpaRepository.findById(id)
                .map(cityMapper::toDomain);
    }

    @Override
    public Boolean existById(UUID id) {
        return cityJpaRepository.existsById(id);
    }

    @Override
    public PageData<City> findAll(Integer pageNumber, Integer pageSize) {
        Page<CityEntity> all = cityJpaRepository.findAll(PageRequest.of(pageNumber, pageSize));
        return PageData.of(
                all.getTotalElements(),
                all.getTotalPages(),
                all.getContent()
                        .stream()
                        .map(cityMapper::toDomain)
                        .toList());
    }

    @Override
    public void delete(City city, boolean logical) {
        UUID id = city.getId();
        cityJpaRepository.findById(id).ifPresent(cityJpaRepository::delete);
    }

    @Override
    public Optional<City> findByName(String cityName) {
        return cityJpaRepository.findByNameEqualsIgnoreCase(cityName)
                .map(cityMapper::toDomain);
    }

    @Override
    public boolean existsByProvinceAndNameAndCode(Province province, String name, String code) {
        return false;
    }

    @Override
    public PageData<City> findAllByProvince(Province province, Integer pageNumber, Integer pageSize) {
        Page<CityEntity> all = cityJpaRepository.findAllByProvince(provinceMapper.toEntity(province), PageRequest.of(pageNumber, pageSize));
        return PageData.of(
                all.getTotalElements(),
                all.getTotalPages(),
                all.getContent()
                        .stream()
                        .map(cityMapper::toDomain)
                        .toList());
    }
}
