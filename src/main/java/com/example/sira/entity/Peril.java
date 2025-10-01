package com.example.sira.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "ctc_peril")
@Data
public class Peril extends BaseEntity{

    @Column
    private String perilName;

    @Column
    private String perilCode;

    @Column
    private String perilDescription;

    @Column
    private String perilDesOne;

    @Column
    private String perilDesTwo;
}
