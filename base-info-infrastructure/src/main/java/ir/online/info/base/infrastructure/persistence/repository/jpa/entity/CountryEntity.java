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
@Table(name = "COUNTRIES", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"ISO_CODE", "NAME"})
})
@FilterDef(name = "deletedFilter")
@Filter(name = "deletedFilter", condition = "IS_DELETED = false")
@SQLDelete(sql = "UPDATE COUNTRIES SET IS_DELETED = true, DELETED_AT = NOW() WHERE ID = ?")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CountryEntity extends ActiveDeleteAuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ID")
    private UUID id;

    @Column(name = "NAME", nullable = false, length = 64)
    private String name;

    @Column(name = "ISO_CODE", nullable = false)
    private String isoCode;

    @OneToMany(mappedBy = "country", fetch = FetchType.LAZY)
    @Builder.Default
    private Set<ProvinceEntity> provinces = new HashSet<>();
}
