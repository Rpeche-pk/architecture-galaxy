package com.lrpa.app.persistance.entity.audit;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * @author ROMULO
 * @package com.lrpa.app.persistance.entity.audit
 * @license Lrpa, zephyr cygnus
 * @since 28/1/2024
 */
@Getter
@Setter
@AllArgsConstructor
@MappedSuperclass
@NoArgsConstructor
@EnableJpaAuditing
@EntityListeners(AuditingEntityListener.class)
public abstract class Auditable<T> {

    protected T createdDate;
    protected T lastModifiedDate;

}
