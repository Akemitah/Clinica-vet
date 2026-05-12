package com.c6bank.clinicavet.model

import com.c6bank.clinicavet.enums.PetStatus
import jakarta.persistence.*
import java.time.LocalDate

@Entity
@Table(name = "pet")
data class PetModel(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,

    @Column
    var name: String,

    @Column
    var breed: String,

    @Column
    var sex: String,

    @Column
    var birthDate: LocalDate,

    @Column
    var weight: Double,

    @Column
    var microchip: Boolean = false,

    @Column
    @Enumerated(EnumType.STRING)
    var status: PetStatus = PetStatus.ACTIVE,

    @Column
    var observations: String? = null,

    @ManyToOne
    @JoinColumn(name = "id_tutor")
    var tutor: TutorModel,

    @OneToMany(mappedBy = "pet", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    var vetPets: MutableList<VetPetModel> = mutableListOf()
)
