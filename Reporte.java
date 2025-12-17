public class Reporte 
{
    static final int NUM_VENDEDORES = 8; 
    static final int NUM_MESES = 6;

    static String[] meses = {"ENE", "FEB", "MAR", "ABR", "MAY", "JUN"};

    public void mostrarReporte(
        double[] totV,
        double[] promV,
        double[] comi,
        double[] totMes,
        double[] promMes) 
    {
        int i, F, C;
        double totalGeneral, totalComi, promedioGeneral;

        System.out.println("\n===============================================");
        System.out.println("                  MATRIZ DE VENTAS");
        System.out.println("===============================================\n");

        System.out.printf("%-15s", "VENDEDOR");

        for (i = 0; i < NUM_MESES; i++) 
        {
            System.out.printf("%10s", meses[i]);
        }

        System.out.printf("%12s%12s%12s\n", "TOTAL", "PROM", "COMI");

        System.out.println("-----------------------------------------------------------------------------------------");

        for (F = 0; F < NUM_VENDEDORES; F++) 
        {

            System.out.printf("%-15s", IngresoDatos.vendedores[F]);

            for (C = 0; C < NUM_MESES; C++) 
            {
                System.out.printf("%10.2f", IngresoDatos.ventas[F][C]);
            }

            System.out.printf("%12.2f%12.2f%12.2f\n", totV[F], promV[F], comi[F]);
        }

        System.out.println("-----------------------------------------------------------------------------------------");

        System.out.printf("%-15s", "TOT/MES");
        for (i = 0; i < NUM_MESES; i++) 
            System.out.printf("%10.2f", totMes[i]);
        System.out.println();

        System.out.printf("%-15s", "PROM/MES");
        for (i = 0; i < NUM_MESES; i++)
            System.out.printf("%10.2f", promMes[i]);
        System.out.println();

        totalGeneral = 0;
        totalComi = 0;

        for (i = 0; i < NUM_VENDEDORES; i++) 
        {
            totalGeneral += totV[i];
            totalComi += comi[i];
        }

        promedioGeneral = totalGeneral / (NUM_VENDEDORES * NUM_MESES);

        System.out.println("\n====== RESUMEN FINAL ======");
        System.out.printf("Total General:      %.2f\n", totalGeneral);
        System.out.printf("Promedio General:   %.2f\n", promedioGeneral);
        System.out.printf("Total Comisiones:   %.2f\n", totalComi);
        System.out.println("============================\n");
    }
}
