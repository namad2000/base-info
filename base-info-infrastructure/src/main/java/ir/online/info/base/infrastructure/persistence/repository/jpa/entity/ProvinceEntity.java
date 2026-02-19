package ir.online.info.base.infrastructure.persistence.repository.jpa.entity;

import io.qoop.jpa.persistence.entity.ActiveDeleteAuditingEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.SQLDelete;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "PROVINCES", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"GROUP_NAME", "IS_DELETED"})
})
@FilterDef(name = "deletedFilter")
@Filter(name = "deletedFilter", condition = "IS_DELETED = false")
@SQLDelete(sql = "UPDATE PROVINCES SET IS_DELETED = true, DELETED_AT = NOW() WHERE ID = ?")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ProvinceEntity extends ActiveDeleteAuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ID")
    private UUID id;

    @Column(name = "NAME", nullable = false)
    private String name;

    private String code;

    @ManyToOne
    private CountryEntity country;

    @OneToMany(mappedBy = "province", fetch = FetchType.LAZY)
    @Builder.Default
    private Set<CityEntity> cities = new HashSet<>();
}
