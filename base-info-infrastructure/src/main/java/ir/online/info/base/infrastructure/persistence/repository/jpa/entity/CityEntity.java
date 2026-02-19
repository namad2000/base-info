package ir.online.info.base.infrastructure.persistence.repository.jpa.entity;

import io.qoop.jpa.persistence.entity.ActiveDeleteAuditingEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.SQLDelete;

import java.util.UUID;

@Entity
@Table(name = "CITIES", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"NAME", "PROVINCE_ID"})
})
// Define the filter
@FilterDef(name = "deletedFilter")
// Apply the filter condition
@Filter(name = "deletedFilter", condition = "IS_DELETED = false")
@SQLDelete(sql = "UPDATE CITIES SET IS_DELETED = true, DELETED_AT = NOW() WHERE ID = ?")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class CityEntity extends ActiveDeleteAuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ID", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "NAME", nullable = false, length = 64)
    private String name;

    @Column(name = "CODE", nullable = false, length = 64)
    private String code;

    @ManyToOne
    private ProvinceEntity province;
}
