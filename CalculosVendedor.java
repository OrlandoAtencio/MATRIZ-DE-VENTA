public class CalculosVendedor 
{
    static final int NUM_VENDEDORES = 8; 
    static final int NUM_MESES = 6;

    public double [] calcularTotalesVendedor()  
    {
        double[] totales;
        int F, C;
        double suma;

        totales = new double[NUM_VENDEDORES];

        for (F = 0; F < NUM_VENDEDORES; F++) 
        {

            suma = 0;

            for (C = 0; C < NUM_MESES; C++) 
            {
                suma += IngresoDatos.ventas[F][C];
            }

            totales[F] = suma;
        }

        return totales;
    }

    public double[] calcularPromediosVendedor(double[] totales) 
    {
        double[] prom;
        int i;

        prom = new double[NUM_VENDEDORES];

        for (i = 0; i < NUM_VENDEDORES; i++) 
        {
            prom[i] = totales[i] / NUM_MESES;
        }

        return prom;
    }

    public double[] calcularComisiones(double[] totales) 
    {
        double[] comi;
        int i;
        double t, porc;

        comi = new double[NUM_VENDEDORES];

        for (i = 0; i < NUM_VENDEDORES; i++) 
        {

            t = totales[i];
            
            if (t <= 10000) 
            {
                porc = 0.05;
            } 
            else if (t <= 15000) 
            {
                porc = 0.10;
            } 
            else if (t <= 20000) 
            {
                porc = 0.15;
            } 
            else if (t <= 25000) 
            {
                porc = 0.20;
            } 
            else 
            {
                porc = 0.25;
            }

            comi[i] = t * porc;
        }

        return comi;
    }
}
