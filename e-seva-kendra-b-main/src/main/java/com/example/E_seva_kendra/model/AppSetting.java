package com.example.E_seva_kendra.model;

import jakarta.persistence.*;

@Entity
@Table(name = "app_settings")
public class AppSetting {

    @Id
    @Column(nullable = false, unique = true)
    private String key;

    @Column(columnDefinition = "TEXT")
    private String value;

    public String getKey() { return key; }
    public String getValue() { return value; }
    public void setKey(String key) { this.key = key; }
    public void setValue(String value) { this.value = value; }
}
