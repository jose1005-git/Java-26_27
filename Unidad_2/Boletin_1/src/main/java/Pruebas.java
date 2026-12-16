public class Pruebas {
    public static void main(String[] args) {
        int resultado = 4;
        int contador = 10;
        //contador++;
        contador += resultado;
        //System.out.println("Primer resultado" + " " + contador);
        System.out.println("Segundo resultado" + " " + contador);


        //Definir FLOAT
        float nota = 8.78F;
        long nota2 = 1000000L;
        short enteroCorto = 1000;
        long enteroLargo = 10L;

        //Si pones un int muy largo, peta, pide long
        //int enteroMuLargo = 10000000000;


        //IF EJEMPLO:
        boolean esMayorEdad = false;

        if (esMayorEdad) {
            System.out.println("Puede votar");
        } else {
            System.out.println("No puede votar");
        }
    }
}
