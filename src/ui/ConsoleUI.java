package ui;

import managers.EventManager;
import managers.UserManager;
import models.Event;
import models.EventCategory;
import models.User;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private Scanner scanner;
    private UserManager userManager;
    private EventManager eventManager;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public ConsoleUI(UserManager userManager, EventManager eventManager) {
        this.scanner = new Scanner(System.in);
        this.userManager = userManager;
        this.eventManager = eventManager;
    }

    public void start() {
        System.out.println("=".repeat(60));
        System.out.println("    SISTEMA DE GERENCIAMENTO DE EVENTOS URBANOS");
        System.out.println("=".repeat(60));
        
        if (!userManager.hasCurrentUser()) {
            cadastrarUsuario();
        }

        boolean running = true;
        while (running) {
            running = showMainMenu();
        }

        scanner.close();
    }

    private void cadastrarUsuario() {
        System.out.println("\n--- CADASTRO DE USUÁRIO ---");
        System.out.print("Nome completo: ");
        String nome = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        
        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();
        
        System.out.print("Preferências (categorias de eventos favoritos): ");
        String preferencias = scanner.nextLine();

        User user = userManager.createUser(nome, email, telefone, cidade, preferencias);
        userManager.setCurrentUser(user);
        
        System.out.println("\nUsuário cadastrado com sucesso!");
        System.out.println("Bem-vindo(a), " + nome + "!");
    }

    private boolean showMainMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("MENU PRINCIPAL - Usuário: " + userManager.getCurrentUser().getNome());
        System.out.println("=".repeat(60));
        System.out.println("1. Cadastrar Evento");
        System.out.println("2. Consultar Eventos Disponíveis");
        System.out.println("3. Meus Eventos Confirmados");
        System.out.println("4. Eventos Acontecendo Agora");
        System.out.println("5. Eventos Já Realizados");
        System.out.println("6. Meu Perfil");
        System.out.println("0. Sair");
        System.out.print("\nEscolha uma opção: ");

        try {
            int opcao = Integer.parseInt(scanner.nextLine());
            
            switch (opcao) {
                case 1:
                    cadastrarEvento();
                    break;
                case 2:
                    consultarEventos();
                    break;
                case 3:
                    meusEventos();
                    break;
                case 4:
                    eventosAgora();
                    break;
                case 5:
                    eventosPassados();
                    break;
                case 6:
                    mostrarPerfil();
                    break;
                case 0:
                    System.out.println("\nObrigado por usar o sistema. Até logo!");
                    return false;
                default:
                    System.out.println("\nOpção inválida!");
            }
        } catch (NumberFormatException e) {
            System.out.println("\nPor favor, digite um número válido!");
        }

        return true;
    }

    private void cadastrarEvento() {
        System.out.println("\n--- CADASTRAR NOVO EVENTO ---");
        
        System.out.print("Nome do evento: ");
        String nome = scanner.nextLine();
        
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        
        System.out.println("\nCategorias disponíveis:");
        EventCategory.displayAll();
        
        EventCategory categoria = null;
        while (categoria == null) {
            System.out.print("Escolha a categoria (número): ");
            try {
                int catIndex = Integer.parseInt(scanner.nextLine()) - 1;
                categoria = EventCategory.fromInt(catIndex);
                
                if (categoria == null) {
                    System.out.println("Categoria inválida! Escolha um número entre 1 e " + EventCategory.values().length);
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido!");
            }
        }
        
        LocalDateTime horario = null;
        while (horario == null) {
            System.out.print("Data e hora (formato: dd/MM/yyyy HH:mm): ");
            String dataHora = scanner.nextLine();
            try {
                horario = LocalDateTime.parse(dataHora, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido! Use: dd/MM/yyyy HH:mm");
            }
        }
        
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        Event event = eventManager.createEvent(nome, endereco, categoria, horario, descricao);
        System.out.println("\n✓ Evento cadastrado com sucesso! ID: " + event.getId());
    }

    private void consultarEventos() {
        System.out.println("\n--- EVENTOS DISPONÍVEIS (PRÓXIMOS) ---");
        List<Event> futureEvents = eventManager.getFutureEvents();
        
        if (futureEvents.isEmpty()) {
            System.out.println("Nenhum evento futuro cadastrado.");
            return;
        }

        for (int i = 0; i < futureEvents.size(); i++) {
            Event event = futureEvents.get(i);
            System.out.println("\n" + (i + 1) + ". " + event.getNome());
            System.out.println("   Categoria: " + event.getCategoria().getDisplayName());
            System.out.println("   Data/Hora: " + event.getFormattedDate());
            System.out.println("   Local: " + event.getEndereco());
            System.out.println("   Descrição: " + event.getDescricao());
            System.out.println("   Participantes: " + event.getParticipantes().size());
            
            String userId = userManager.getCurrentUser().getId();
            if (event.isParticipating(userId)) {
                System.out.println("   Status: ✓ Você confirmou presença");
            }
        }

        System.out.print("\nDeseja confirmar presença em algum evento? (S/N): ");
        String resposta = scanner.nextLine();
        
        if (resposta.equalsIgnoreCase("S")) {
            System.out.print("Digite o número do evento: ");
            try {
                int index = Integer.parseInt(scanner.nextLine()) - 1;
                if (index >= 0 && index < futureEvents.size()) {
                    Event event = futureEvents.get(index);
                    String userId = userManager.getCurrentUser().getId();
                    
                    if (event.isParticipating(userId)) {
                        System.out.println("Você já confirmou presença neste evento!");
                    } else {
                        eventManager.confirmParticipation(event.getId(), userId);
                        userManager.getCurrentUser().confirmarEvento(event.getId());
                        System.out.println("✓ Presença confirmada com sucesso!");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Número inválido!");
            }
        }
    }

    private void meusEventos() {
        System.out.println("\n--- MEUS EVENTOS CONFIRMADOS ---");
        String userId = userManager.getCurrentUser().getId();
        List<Event> userEvents = eventManager.getUserFutureEvents(userId);
        
        if (userEvents.isEmpty()) {
            System.out.println("Você não tem eventos confirmados.");
            return;
        }

        for (int i = 0; i < userEvents.size(); i++) {
            Event event = userEvents.get(i);
            System.out.println("\n" + (i + 1) + ". " + event.getNome());
            System.out.println("   Categoria: " + event.getCategoria().getDisplayName());
            System.out.println("   Data/Hora: " + event.getFormattedDate());
            System.out.println("   Local: " + event.getEndereco());
            System.out.println("   Descrição: " + event.getDescricao());
        }

        System.out.print("\nDeseja cancelar presença em algum evento? (S/N): ");
        String resposta = scanner.nextLine();
        
        if (resposta.equalsIgnoreCase("S")) {
            System.out.print("Digite o número do evento: ");
            try {
                int index = Integer.parseInt(scanner.nextLine()) - 1;
                if (index >= 0 && index < userEvents.size()) {
                    Event event = userEvents.get(index);
                    eventManager.cancelParticipation(event.getId(), userId);
                    userManager.getCurrentUser().cancelarEvento(event.getId());
                    System.out.println("✓ Presença cancelada com sucesso!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Número inválido!");
            }
        }
    }

    private void eventosAgora() {
        System.out.println("\n--- EVENTOS ACONTECENDO AGORA ---");
        List<Event> nowEvents = eventManager.getHappeningNowEvents();
        
        if (nowEvents.isEmpty()) {
            System.out.println("Nenhum evento acontecendo no momento.");
            return;
        }

        for (Event event : nowEvents) {
            System.out.println("\n🔴 " + event.getNome() + " - EM ANDAMENTO");
            System.out.println("   Categoria: " + event.getCategoria().getDisplayName());
            System.out.println("   Local: " + event.getEndereco());
            System.out.println("   Início: " + event.getFormattedDate());
            System.out.println("   Descrição: " + event.getDescricao());
            System.out.println("   Participantes: " + event.getParticipantes().size());
        }
    }

    private void eventosPassados() {
        System.out.println("\n--- EVENTOS JÁ REALIZADOS ---");
        List<Event> pastEvents = eventManager.getPastEvents();
        
        if (pastEvents.isEmpty()) {
            System.out.println("Nenhum evento passado registrado.");
            return;
        }

        for (Event event : pastEvents) {
            System.out.println("\n• " + event.getNome());
            System.out.println("  Categoria: " + event.getCategoria().getDisplayName());
            System.out.println("  Data: " + event.getFormattedDate());
            System.out.println("  Local: " + event.getEndereco());
            System.out.println("  Total de participantes: " + event.getParticipantes().size());
        }
    }

    private void mostrarPerfil() {
        System.out.println("\n--- MEU PERFIL ---");
        User user = userManager.getCurrentUser();
        System.out.println(user);
    }
}
