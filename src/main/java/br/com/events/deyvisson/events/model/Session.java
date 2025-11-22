package br.com.events.deyvisson.events.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "tbl_session")
public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "session_id")
    private Integer sessionId;

    @Column(length = 255)
    private String title;

    private LocalDate startDate;
    
    private LocalDate startTime;
}
