package Paqueteria;

import java.io.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
public class Main {

    public static void main(String[] args) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader("Paquetes.txt"));
            String linea;
            List<Paquete> listaPaquetes = new ArrayList<>();

            while ((linea = br.readLine()) != null) {


                String[] campos = linea.split(";");

                Paquete paquete = new Paquete(campos[0], campos[1],
                        parsearFecha(campos[2]), parsearFecha(campos[3]),
                        parsearFecha(campos[4]));

                listaPaquetes.add(paquete);


            }
            for (Paquete paquete : listaPaquetes) {
                exportarDetallePaquete(paquete);
            }

            generarResumenDiario(listaPaquetes);

        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " +
                    e.getMessage());

        } finally {
            try {
                if (br != null) {
                    br.close();
                }
            } catch (IOException e) {
                System.out.println("Error al cerrar el flujo.");
            }
        }
    }




    private static void exportarDetallePaquete(Paquete p) {
        String ruta = "src/Paqueteria/";
        File myObj = new File(ruta + p.getCodigo() + ".txt");
        try {
            if (myObj.createNewFile()) {
                System.out.println("Fichero creado " + myObj.getName());
            } else {
                System.out.println("El fichero ya existe.");
            }
            BufferedWriter bw = new BufferedWriter(new

                    FileWriter(myObj.getAbsoluteFile()));
            bw.write(p+p.getEstado());
            if (p.getEstado().equals("\nEstado --> Entregado")) {
                bw.write("\nEntregado: si");
            } else {
                bw.write("\nEntregado: no");
            }

            bw.newLine();
            bw.write("Dias en ruta: " + p.getDiasEnRuta());
            bw.newLine();
            if (p.getDesviacionEntrega() > 0) {
                bw.write("Días de retraso: " + p.getDesviacionEntrega());

            } else {
                //Maths.abs()   hace que me devuelva el valor absoluto
                //ya que el numero, si es de adelanto saldrá negativo,
                //y yo lo quiero positivo
                bw.write("Días de adelanto: " + Math.abs(p.getDesviacionEntrega()));
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Error al crear el fichero: " +

                    e.getMessage());
        }
    }

    private static void generarResumenDiario(List<Paquete> listaPaquetes) {
        String ruta = "src/Paqueteria/";
        File myObj = new File(ruta + "resumen_" + LocalDate.now() + ".txt");
        try {
            if (myObj.createNewFile()) {
                System.out.println("Fichero creado " + myObj.getName());
            } else {
                System.out.println("El fichero ya existe.");
            }
            BufferedWriter bw = new BufferedWriter(new

                    FileWriter(myObj.getAbsoluteFile()));
            bw.write("===RESUMEN===\n");
            int contadorEntregados = 0;
            int contadorPendientes = 0;
            int contadorManana = 0;
            for (Paquete paquete : listaPaquetes) {

                if (paquete.getEstado().equals("\nEstado --> Entregado")) {
                    contadorEntregados++;


                }


                if (paquete.getFechaReal() == null) {
                    contadorPendientes++;

                }


                if (paquete.getFechaPrevista() == LocalDate.now().plusDays(1)) {
                    contadorManana++;

                }

            }

            bw.write("Total de paquetes entregados hasta la fecha actual: " + contadorEntregados);
            bw.newLine();
            bw.write("Total de paquetes pendientes: " + contadorPendientes);
            bw.newLine();
            bw.write("Total de paquetes cuya fecha prevista de entrega" +
                    " es mañana: " + contadorManana);

            bw.close();
        } catch (IOException e) {
            System.out.println("Error al crear el fichero: " +

                    e.getMessage());
        }



    }

    private static LocalDate parsearFecha(String fecha) {
        if (fecha== null || fecha.trim().isEmpty() || fecha.equalsIgnoreCase("null")) {
            return null;
        }
        return LocalDate.parse(fecha);
    }
}