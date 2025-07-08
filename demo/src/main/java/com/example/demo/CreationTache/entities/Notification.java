package com.example.demo.CreationTache.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
@Table(name="notification")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="notification_id")
    private Long notification_id;

    private String content;

    private Date date;
/*
    @ManyToOne
    private User recipient;*/
}
