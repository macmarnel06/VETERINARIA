import java.time.LocalDate;

public class Consulta {
    private Integer num_consulta;
    private Fecha fecha;
    private String motivo;
    private String tratamiento;
    private Mascota mascota;
    private String Veterinario;

    public Consulta(Fecha fecha, String motivo, String tratamiento, Mascota mascota) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.tratamiento = tratamiento;
        this.mascota = mascota;
    }

    public Fecha set_fecha() { return fecha; }
    public Integer get_ID() {return ID;}
    public String set_motivo() { return motivo; }
    public String set_veterinario() { return veterinario; }
    public Mascota set_mascota() { return mascota; }
}