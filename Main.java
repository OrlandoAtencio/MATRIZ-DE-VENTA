/*
  @(#)ProyectoFinal_Semestral.java

  ProyectoFinal_Semestral application

  @authors:
  - Orlando Atencio
  - Mariam Mendoza
  - Mario Barsallo
  - Luis Rivas

  @version  1.00  2025/12/10
  Programa de Control de Ventas de la empresa TECNOLOGÍAS S.A.
*/

public class Main 
{
    public static void main(String[] args) throws Exception 
    {
      IngresoDatos ingreso = new IngresoDatos();
      CalculosVendedor cv = new CalculosVendedor();
      CalculoMes cm = new CalculoMes();
      Reporte rpt = new Reporte();

      ingreso.ingresarDatos();

      double[] totV;
      double[] promV;
      double[] comi;
      double[] totMes;
      double[] promMes; 

      totV = cv.calcularTotalesVendedor();
      promV = cv.calcularPromediosVendedor(totV);
      comi = cv.calcularComisiones(totV);
      totMes = cm.calcularTotalesMes();
      promMes = cm.calcularPromediosMes(totMes);

      rpt.mostrarReporte(totV, promV, comi, totMes, promMes);

    }
}