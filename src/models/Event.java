package models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;

public class Event implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    
    private String id;
    private String nome;
    private String endereco;
    private EventCategory categoria;
    private LocalDateTime horario;
    private String descricao;
    private Set<String> participantes;

    public Event(String id, String nome, String endereco, EventCategory categoria, LocalDateTime horario, String descricao) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
        this.participantes = new HashSet<>();
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public EventCategory getCategoria() {
        return categoria;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public String getDescricao() {
        return descricao;
    }

    public Set<String> getParticipantes() {
        return participantes;
    }

    public void addParticipante(String userId) {
        participantes.add(userId);
    }

    public void removeParticipante(String userId) {
        participantes.remove(userId);
    }

    public boolean isParticipating(String userId) {
        return participantes.contains(userId);
    }

    public boolean isHappeningNow() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime eventEnd = horario.plusHours(3);
        return now.isAfter(horario) && now.isBefore(eventEnd);
    }

    public boolean hasOccurred() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime eventEnd = horario.plusHours(3);
        return now.isAfter(eventEnd);
    }

    public boolean isFuture() {
        return LocalDateTime.now().isBefore(horario);
    }

    public String getFormattedDate() {
        return horario.format(FORMATTER);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(id).append("\n");
        sb.append("Nome: ").append(nome).append("\n");
        sb.append("Endereço: ").append(endereco).append("\n");
        sb.append("Categoria: ").append(categoria.getDisplayName()).append("\n");
        sb.append("Horário: ").append(getFormattedDate()).append("\n");
        sb.append("Descrição: ").append(descricao).append("\n");
        sb.append("Participantes confirmados: ").append(participantes.size());
        return sb.toString();
    }

    public String toFileFormat() {
        StringBuilder sb = new StringBuilder();
        sb.append(id).append("|");
        sb.append(nome).append("|");
        sb.append(endereco).append("|");
        sb.append(categoria.name()).append("|");
        sb.append(horario.toString()).append("|");
        sb.append(descricao).append("|");
        sb.append(String.join(",", participantes));
        return sb.toString();
    }

    public static Event fromFileFormat(String line) {
        String[] parts = line.split("\\|");
        if (parts.length >= 6) {
            String id = parts[0];
            String nome = parts[1];
            String endereco = parts[2];
            EventCategory categoria = EventCategory.valueOf(parts[3]);
            LocalDateTime horario = LocalDateTime.parse(parts[4]);
            String descricao = parts[5];
            
            Event event = new Event(id, nome, endereco, categoria, horario, descricao);
            
            if (parts.length > 6 && !parts[6].isEmpty()) {
                String[] participantes = parts[6].split(",");
                for (String participante : participantes) {
                    event.addParticipante(participante);
                }
            }
            
            return event;
        }
        return null;
    }
}
