package com.nutritionhub.user.entity;

import com.nutritionhub.common.entity.BaseEntity;
import com.nutritionhub.common.validation.ValidationUtils;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import org.springframework.data.jpa.repository.JpaRepository;

@Entity
@Table(name="role", uniqueConstraints = {
        @UniqueConstraint(name = "uk_role_code", columnNames = "code")
})
@Getter
public class Role extends BaseEntity {

    @Column(nullable = false, length = 50)
    private String code;

    @Column(name = "display_name", nullable = false, length = 100)
    private String displayName;

    @Column(length = 255)
    private String description;

    @Column(nullable = false)
    private boolean active;

    protected Role() {

        //Required by JPA
    }

    public Role(String code, String displayName, String description, boolean active) {

        this.code = ValidationUtils.requireText(code, "Role Code");
        this.displayName = ValidationUtils.requireText(displayName, "Display Name");
        this.description = description;
        this.active = active;

    }

    public void activate() {
        if (this.active) {
            return;
        }
        this.active = true;
    }

    public void deactivate() {
        if (!this.active) {
            return;
        }
        this.active = false;
    }


    public boolean isCode(String code) {
        return code != null && this.code.equals(code);
    }
}
