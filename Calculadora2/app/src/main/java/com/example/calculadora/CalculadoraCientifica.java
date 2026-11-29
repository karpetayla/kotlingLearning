package com.example.calculadora;

public class CalculadoraCientifica {

    //Variables
    private String num1 = "";
    private String operador = "";
    private String num2 = "";
    private String textoPrevio = "";

    private boolean resultadoMostrado = false;

    //Getters

    public String getTextoPrevio(){
        return textoPrevio;
    }
    public String getTextoResultado(){
        if(operador.isEmpty() || num2.isEmpty()){
            return num1.isEmpty() ? "0" : num1;
            // if(condicion) ? verdadero : false ;
        }
        return num2;
    }

    //Entrada de numeros, punto decimal y signo

    public void agregarNumero(String digito){
        if(resultadoMostrado){
           limpiar();
        }

        // Si no hay operador,
        if(operador.isEmpty()){
            // Si num1 = 0 al inciar y el operador no existe
            // se cumple al condicion 1 (que puedo meter dgitos)
            // si num1 = cualquier digito y el operador no existe
            // se cumple al condicion 2 (que ya tienes el digito y le agregas mas digitos)
            num1 = num1.equals("0") ? digito : num1 + digito;
        }else{
            num2 = num2.equals("0") ? digito : num2 + digito;
        }
        // num1.equals("0");
        // num1 == 0;
    }

    public void agregarPunto(){
        // Si venimos de un resultado, arrancamos directamente de cero
        if(resultadoMostrado){
            limpiar();
            num1= "0.";
            return;
        }


        if(operador.isEmpty()){
            if(num1.isEmpty()){
                num1 = "0.";
                //Se usa para que si contiene "," que siga agregando digitos y no se puede agregar
                 //agregar un punto extra ni romper la variable
            }else if(!num1.contains(".")){
                num1 +=".";
            }
        } else{
            if(num2.isEmpty()){
                num2 = "0.";
            }else if(!num2.contains(".")){
                num2 +=".";
            }
        }
    }

    public void cambiarSigno(){
        if(num1.equals("Error")){
            limpiar();
            return;
        }

        if(operador.isEmpty()){
            if(num1.isEmpty()|| num1.equals("0")){
                return;
            }
            // 3, si num1 en su primer caracter = "-" entonces no hago nada, pero si no lo esta, entonces
            // concateno "-" + numero
            num1 = num1.startsWith("-") ? num1.substring(1) : "-" + num1;
            // si el numero ya existe 2 seria posicon 0, entonces cumple la condicion 2 - "-" + "1"
            // si numero ya existe con la condicon "-9" solo lee  desde la posicon 1 - "9"
        } else{
            if(num2.isEmpty()|| num2.equals("0")){
                return;
            }
            num2 = num2.startsWith("-") ? num2.substring(1) : "-" + num2;
        }
    }

    //Operadores, porcentaje y borrado
    public void selecionarOperador(String nuevoOperador){
        if(num1.equals("Error")){
           limpiar();
           return;
        }
        if(num1.isEmpty()){
            num1 = "0";
        }
    if(!operador.isEmpty() && !num2.isEmpty()){
        calcular();
        if(num1.equals("Error")){
            return;
            }
        }
        operador = nuevoOperador;
        textoPrevio = num1 + " " + operador;
        resultadoMostrado = false;
    }

    public void aplicarPorcentaje(){
        if(num1.equals("Error")){
            limpiar();
            return;
        }

        try {
            if(operador.isEmpty()){
                // El porcentaje simple num / 100
                // 20% = 0.2
                if(num1.isEmpty()){
                    return;
                }
                double valor = Double.parseDouble(num1) / 100.0;
                num1 = formatearNumero(valor);
            }else {
                //El porcentaje aplicado a operaciones
                // 200 + 10% -> 200 + 20; 200 x 10% -> 200 x 0.1
                // num * 100 / porcentaje
                if(num2.isEmpty()){
                    return;
                }
                double n1 = Double.parseDouble(num1);
                double n2 = Double.parseDouble(num2);

                double valor = (operador.equals("+")) || operador.equals("-") ? (n1 * n2) / 100 : n2 /100;
                num2 = formatearNumero(valor);
            }
        }catch (NumberFormatException e){
            mostrarError();
        }
    }


    //Metodos auxiliares

    public void limpiar(){
        num1 = "";
        operador = "";
        num2 = "";
        textoPrevio = "";
        resultadoMostrado = false;
    }
    public void borrarUltimo(){
        if(resultadoMostrado || num1.equals("Error")){
            return;
        }
        // Tienes una bolsa de compras
        // papitas, bebida, arroz, pasta, carne,shampo
        // compras = 6 // tu lista de compras 5 productos
        // .length que agarra la cadena de texto y te dice cuantos caracteres tienes (y en array te dice cuantos objetos tienes)
        //
        if(!num2.isEmpty()){
            num2 = num2.substring(0, num2.length()-1);
            if(num2.equals("-")){
                num2 = "";
            }
        }else if (!operador.isEmpty()){
            operador="";
            textoPrevio="";
        } else if(!num1.isEmpty()){
            num1 = num1.substring(0, num1.length()-1);
            if(num1.equals("-")){
                num1 = "";
            }
        }
    }

    public void calcular() {
        // Solo calculamos si estan las 3 fracciones completas
        if (num1.isEmpty() || operador.isEmpty() || num2.isEmpty()) {
            return;
        }

        try {
            double n1 = Double.parseDouble(num1);
            double n2 = Double.parseDouble(num2);
            double resultado;

            switch (operador) {
                case "+":
                    resultado = n1 + n2;
                    break;
                case "-":
                    resultado = n1 - n2;
                    break;
                case "×":
                    resultado = n1 * n2;
                    break;
                case "÷":
                    // Evita dividir entre cero (en Java Double devolveria Infinity o NaN)
                    if (n2 == 0) {
                        textoPrevio = num1 + " " + operador + " " + num2;
                        mostrarError();
                        return;
                    }
                    resultado = n1 / n2;
                    break;
                default:
                    return;
            }

            // Dejamos la cuenta arriba en viewPrevio y el resultado pasa a ser el nuevo num1
            textoPrevio = num1 + " " + operador + " " + num2;
            num1 = formatearNumero(resultado);
            operador = "";
            num2 = "";
            resultadoMostrado = true;

        } catch (NumberFormatException e) {
            mostrarError();
        }
    }

    private void mostrarError(){
        num1 = "Error";
        operador = "";
        num2 = "";
        resultadoMostrado = false;
    }

    private String formatearNumero(double valor){
        if(Double.isNaN(valor) || Double.isInfinite(valor)){
            return "Error";
        }
        if(valor == (long) valor){
            // int num1 = 2 -------------- 2
            // String textoNum1 = String.valueOf(num1) ----------------- "2"
            return String.valueOf((long) valor);
        }

        return String.valueOf(valor);
    }

    //Permitir guardar y restaurar las 3 fracciones cuando el usaurio gira el movil

    // num1 + operador + num2 + textoPrevio + resultadoMostrado
    public String[] exportarEstado(){
        return  new String[]{num1,operador,num2,textoPrevio, String.valueOf(resultadoMostrado)};
    }

    public void restaurarEstado(String[] estado){
        if(estado == null || estado.length < 5){
            return;
        }
        num1 = estado[0];
        operador = estado[1];
        num2 = estado[2];
        textoPrevio = estado[3];
        resultadoMostrado = Boolean.parseBoolean(estado[4]);
    }


}
