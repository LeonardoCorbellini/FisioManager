package fisioManager.modelo;

import fisioManager.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class Agendamento {

    private int id;
    private LocalDate data;
    private LocalTime hora;
    private String status; // 'Agendado', 'Cancelado', 'Concluido'
    private String observacoes;
    private Paciente paciente; // objeto completo, não só o ID

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
}