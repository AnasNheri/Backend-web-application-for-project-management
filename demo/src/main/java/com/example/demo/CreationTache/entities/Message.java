package com.example.demo.CreationTache.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int message_id;

    private String content;

    private Date date;

    @ManyToOne
    private User sender;

    @ManyToOne
    private User recipient;
}

