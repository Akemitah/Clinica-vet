package com.c6bank.clinicavet.model

import com.c6bank.clinicavet.enums.VetSpecialty
import jakarta.persistence.*

@Entity
@Table(name = "vet")
data class VetModel(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,

    @Column
    var name: String,

    @Column(unique = true)
    var crmv: String,

    @Column
    @Enumerated(EnumType.STRING)
    var specialty: VetSpecialty,

    @Column
    var active: Boolean = true,

    @OneToMany(mappedBy = "vet", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    var vetPets: MutableList<VetPetModel> = mutableListOf()
)
