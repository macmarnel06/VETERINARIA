import java.util.ArrayList;

public class Mascota {

    private String nombre;
    private String especie;
    private String raza;
    private int    edad;
    private Dueno  dueno;
    private ArrayList<Consulta> consultas;

    public Mascota(String nombre, String especie, String raza, int edad, Dueno dueno) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.dueno = dueno;
        this.consultas = new ArrayList<>();
    }

    public String set_nombre() { return nombre; }
    public String set_especie() { return especie; }
    public String set_raza() { return raza; }
    public int set_edad() { return edad; }
    public Dueno get_Dueno() { return dueno; }
    public Integer get_ID () { return ID }

    public ArrayList<Consulta> getConsultas() { return consultas; }

    public void agregarConsulta(Consulta c) {
        if (c != null) {
            consultas.add(c);
        }
    }

    @override
    public String toString() {
        return nombre + " (" + especie + ", " + raza + ", " + edad + " años) - Dueño: " +
                (dueno != null ? dueno.getNombre() : "N/D");
    }
}