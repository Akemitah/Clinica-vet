package com.c6bank.clinicavet.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "report")
data class ReportModel(

    @Id
    @Column(unique = true)
    var key: String,

    @ManyToOne
    @JoinColumn(name = "id_pet")
    var pet: PetModel,

    @ManyToOne
    @JoinColumn(name = "id_vet")
    var vet: VetModel,

    @Column
    var description: String,

    @Column
    var createdAt: LocalDateTime = LocalDateTime.now()
)
