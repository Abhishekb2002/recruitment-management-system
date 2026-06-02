package com.RMS.JobApplication.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "interviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Interview {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private LocalDateTime interviewDate;

        private String interviewMode; // ONLINE, OFFLINE

        private String meetingLink;

        private String interviewerName;

        @ManyToOne
        @JoinColumn(name = "application_id")
        private Application application;

}
