package com.example.leiohmapp.service

import com.example.leiohmapp.model.LeiOhm

class LeiOhmService {

    fun calcV(dados: LeiOhm): String{
        return (dados.correnteI * dados.resistR).toString()
    }

    //fun calcI(dados: LeiOhm): String{
    //    return (dados.tensaoV / dados.resistR).toString()
    //}

    //fun calcR(dados: LeiOhm): String{
    //    return (dados.tensaoV / dados.correnteI).toString()
    //}
}