package com.example.sira.entity;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "ctc_agent")
@Data
public class Agent extends BaseEntity{

    @Column
    private String agentName;

    @Column
    private String agentCode;
}
