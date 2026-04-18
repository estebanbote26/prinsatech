/* package com.prinsatech.production.entity;
import jakarta.persistence.*;


@Entity
@Table(name = "units_of_measure", uniqueConstraints = @UniqueConstraint(columnNames = {"code", "company_id"}))
public class UnitOfMeasure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 5)
    private String code;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(length = 150)
    private String description;

    @Column(name = "company_id", nullable = false)
    private Long companyId;

    @Column(nullable = false)
    private boolean active = true;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }



}
 */