import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class IngresoDatos 
{
    private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    static final int NUM_VENDEDORES = 8; 
    static final int NUM_MESES = 6;

    static String[] meses = {"ENE", "FEB", "MAR", "ABR", "MAY", "JUN"};
    static String[] vendedores = new String[NUM_VENDEDORES];
    static double[][] ventas = new double[NUM_VENDEDORES][NUM_MESES];

    public void ingresarDatos() throws IOException 
    {
        int i, F, C;
        boolean valido;
        String entrada;
        double valor;

        System.out.println("---- INGRESO DE VENDEDORES ----");

        for (i = 0; i < NUM_VENDEDORES; i++) 
        {
            System.out.print("Nombre vendedor " + (i + 1) + ": ");
            vendedores[i] = br.readLine();
        }

        System.out.println("\n---- INGRESO DE VENTAS ----");

        for (F = 0; F < NUM_VENDEDORES; F++) 
        {
            System.out.println("\nVentas de: " + vendedores[F]);

            for (C = 0; C < NUM_MESES; C++) 
            {
                valido = false;

                while (!valido) 
                {
                    try 
                    {
                        System.out.print("  " + meses[C] + ": ");
                        entrada = br.readLine();
                        valor = Double.parseDouble(entrada);

                        if (valor < 0) 
                        {
                            System.out.println("  X No se aceptan negativos.");
                        } 
                        else 
                        {
                            ventas[F][C] = valor;
                            valido = true;
                        }

                    } 
                    catch (NumberFormatException e) 
                    {
                        System.out.println("  X Ingrese un número válido.");
                    }
                }
            }
        }
    }

}