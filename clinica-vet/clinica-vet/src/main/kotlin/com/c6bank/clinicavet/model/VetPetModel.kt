package com.c6bank.clinicavet.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "vet_pet")
data class VetPetModel(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,

    @ManyToOne
    @JoinColumn(name = "id_vet")
    var vet: VetModel,

    @ManyToOne
    @JoinColumn(name = "id_pet")
    var pet: PetModel,

    @Column
    var consultDate: LocalDateTime = LocalDateTime.now(),

    @Column
    var notes: String? = null
)
