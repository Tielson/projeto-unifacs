package models;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String nome;
    private String email;
    private String telefone;
    private String cidade;
    private String preferencias;
    private Set<String> eventosConfirmados;

    public User(String id, String nome, String email, String telefone, String cidade, String preferencias) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cidade = cidade;
        this.preferencias = preferencias;
        this.eventosConfirmados = new HashSet<>();
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getCidade() {
        return cidade;
    }

    public String getPreferencias() {
        return preferencias;
    }

    public Set<String> getEventosConfirmados() {
        return eventosConfirmados;
    }

    public void confirmarEvento(String eventId) {
        eventosConfirmados.add(eventId);
    }

    public void cancelarEvento(String eventId) {
        eventosConfirmados.remove(eventId);
    }

    public boolean isConfirmed(String eventId) {
        return eventosConfirmados.contains(eventId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(id).append("\n");
        sb.append("Nome: ").append(nome).append("\n");
        sb.append("Email: ").append(email).append("\n");
        sb.append("Telefone: ").append(telefone).append("\n");
        sb.append("Cidade: ").append(cidade).append("\n");
        sb.append("Preferências: ").append(preferencias).append("\n");
        sb.append("Eventos confirmados: ").append(eventosConfirmados.size());
        return sb.toString();
    }
}
