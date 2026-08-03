package fisioManager.modelo;

import fisioManager.*;

public class Atendimento {

    private int id;
    private String descricao;
    private Agendamento agendamento; // objeto completo

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Agendamento getAgendamento() { return agendamento; }
    public void setAgendamento(Agendamento agendamento) { this.agendamento = agendamento; }
}