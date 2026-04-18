package com.prinsatech.production.dto;

import com.prinsatech.production.enums.TaxIdType;

public class CompanyResponseDTO {
    private Long id;
    private String name;
    private TaxIdType taxIdType;
    private String taxId;
    private String email;
    private String phone;
    private String address;
    private Boolean active;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getTaxId() {
        return taxId;
    }
    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }
    public TaxIdType getTaxIdType() {
        return taxIdType;
    }
    public void setTaxIdType(TaxIdType taxIdType) {
        this.taxIdType = taxIdType;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public Boolean getActive() {
        return active;
    }
    public void setActive(Boolean active) {
        this.active = active;
    }

}
