package com.example.sira.entity;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "ctc_zone")
@Data
public class Zone extends BaseEntity{

    @Column
    private String zoneName;

    @Column
    private String zoneDescription;
}
