package com.c6bank.clinicavet.model

import jakarta.persistence.*

@Entity
@Table(name = "tutor")
data class TutorModel(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,

    @Column
    var name: String,

    @Column(unique = true)
    var email: String,

    @Column
    var password: String,

    @Column
    var phone: String,

    @Column
    var active: Boolean = true,

    @OneToMany(mappedBy = "tutor", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    var pets: MutableList<PetModel> = mutableListOf()
)
