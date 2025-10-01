package com.example.sira.entity;

import com.example.sira.enums.Status;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;

import javax.persistence.*;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "user_login")
@Data
public class CtcUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "SFC_CODE",unique=true)
    private String sfcCode;

    @Column(name = "USERNAME")
    private String userName;

    @Column(name = "FULL_NAME")
    private String fullName;

    @Column(name = "PASSWORD")
    @JsonIgnore
    private String password;

    @Column(name = "SFC_BRN_CODE")
    private String sfcBrnCode;

    @Column(name = "SFC_LEVEL")
    private String sfcLevel;

    @Column(name = "SLC_BRN_DESC")
    private String slcBrnDesc;

    @Column(name = "DIVISION")
    private String division;

    @Column(nullable = false)
    @ColumnDefault("1")
    private Status userActive;

    @Column(name = "PASSWORD_CHG_ATTP")
    private String passwordChgAttp;

    @CreatedBy
    @Column(name = "CREATED_BY", updatable = false)
    private String createdBy;

    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATED_DATE", updatable = false)
    private Date createdDate;

    @LastModifiedBy
    @Column(name = "MODIFIED_BY")
    private String modifiedBy;

    @UpdateTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "MODIFIED_DATE")
    private Date modifiedDate;

    // User entity

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles = new HashSet<>();

    // Role entity
    @ManyToMany(mappedBy = "roles")
    private Set<CtcUser> users = new HashSet<>();
}
