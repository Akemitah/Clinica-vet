package com.c6bank.clinicavet.enums

enum class Errors(val code: String, val message: String) {

    // Tutor
    CV1001("CV-1001", "Não é permitido cadastrar mais de 5 pets por tutor"),
    CV1002("CV-1002", "Esse tutor já é cadastrado"),
    CV1003("CV-1003", "O tutor com id [%s] não foi encontrado"),

    // Pet
    CV2001("CV-2001", "Pet [%s] não encontrado"),
    CV2002("CV-2002", "Status do pet inválido"),

    // Report
    CV5001("CV-5001", "A chave [%s] já existe, por isso não é possível criar esse relatório"),

    // Vet
    CV6001("CV-6001", "Veterinário [%s] não encontrado"),
    CV6002("CV-6002", "Já existe um veterinário ativo com a especialidade para esse pet"),
    CV6003("CV-6003", "Já existe um veterinário ativo com esse CRMV"),

    // VetPet
    CV7001("CV-7001", "Esse vínculo veterinário-pet já existe"),
    CV7002("CV-7002", "Vínculo veterinário-pet [%s] não encontrado")
}
