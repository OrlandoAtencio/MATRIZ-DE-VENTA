public class CalculoMes 
{
    static final int NUM_VENDEDORES = 8; 
    static final int NUM_MESES = 6;
    
    public double[] calcularTotalesMes() 
    {
        double[] totMes;
        int F, C;
        double suma;

        totMes = new double[NUM_MESES];

        for (C = 0; C < NUM_MESES; C++) 
        {

            suma = 0;

            for (F = 0; F < NUM_VENDEDORES; F++) 
            {
                suma += IngresoDatos.ventas[F][C];
            }

            totMes[C] = suma;
        }

        return totMes;
    }

    public double[] calcularPromediosMes(double[] totales) 
    {
        double[] prom;
        int i;

        prom = new double[NUM_MESES];

        for (i = 0; i < NUM_MESES; i++) 
        {
            prom[i] = totales[i] / NUM_VENDEDORES;
        }

        return prom;
    }
}
