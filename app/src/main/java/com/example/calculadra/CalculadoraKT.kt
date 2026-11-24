package com.example.calculadra

class CalculadoraKT {

    var num1: String =  ""
    var num2: String = ""
    var operacion: Char = 0.toChar()

    fun meterNumero(num: Int){
        num2 += num
    }

    fun operacion(op: Char){
        if(num2.isEmpty()){
            if (num1.isNotEmpty()){
                operacion = op
            }
            return
        }

        if(num2.isNotEmpty() && operacion != 0.toChar()){
            igual()
        }
        num1 = num2
        num2 = ""
        operacion = op
    }

    fun meterComa(){
        if (!num2.contains(".")){
            num2 += "."
        }
    }

    fun clear(){
        num1 = ""
        num2 = ""
        operacion = 0.toChar()
    }

    fun borrarUltimo(){
        if(num2.isNotEmpty()){
            num2 = num2.dropLast(1)
        }
    }

    fun porcentaje(){
        val numero = num2.toDoubleOrNull()

        if(numero != null){
            num2 = (numero / 100).toString()
        }
    }

    fun cambioSigno(){
        if(num2.isNotEmpty()){
            if(num2.startsWith("-")){
                num2 = num2.substring(1)
            } else {
                num2 = "-$num2"
            }
        }
    }


    fun igual(){
        val mensaje1: String = "error"
        val primero = num1.toDoubleOrNull() ?: return
        val segundo = num2.toDoubleOrNull() ?: return
        val resultado = when (operacion) {
            '+' -> primero + segundo
            '-' -> primero - segundo
            '*' -> primero * segundo
            '/' -> {
                if (segundo == 0.0) return
                primero / segundo
                
            }
            else -> return
        }

        num2 = resultado.toString()
        num1 = ""
        operacion = 0.toChar()
    }







}