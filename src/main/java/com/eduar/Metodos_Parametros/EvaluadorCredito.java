package com.eduar.Metodos_Parametros;

public class EvaluadorCredito {
String nombreCliente;
double sueldo;

public EvaluadorCredito(String nombreCliente, double sueldo){
  this.nombreCliente = nombreCliente;
  this.sueldo = sueldo;
}

public void verificarCredito(double montoPrestamo, int meses){
  double calcularcouta = (montoPrestamo/meses);
  if(calcularcouta<sueldo*0.30){
    System.out.println("Prestamo Aprobado");
  }else{
    System.out.println("Prestamo rechazado por capacidad de pago");
  }
}

public static void main(String[] args) {
    EvaluadorCredito credito = new EvaluadorCredito("Eduar", 30000);
    credito.verificarCredito(300000, 24);
}
}
