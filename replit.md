# Overview

This is a complete Java-based event management and notification system designed for console interaction. The application allows users to register, create events, RSVP to events, and manage their event participations. The system persists event data to a text file (`events.data`) and loads it on startup, implementing a simple file-based storage solution. The project follows Object-Oriented Programming principles with a well-structured codebase organized in packages (models, managers, utils, ui).

**Current Status**: Fully implemented and functional (October 06, 2025)

# User Preferences

Preferred communication style: Simple, everyday language.

# System Architecture

## Object-Oriented Design

The system is built following OOP paradigms with clear separation of concerns:

**Core Domain Models:**
- **User Model** (src/models/User.java): Represents system users with 6 attributes:
  - ID (String) - Auto-generated unique identifier
  - Nome (String) - Full name
  - Email (String) - Email address
  - Telefone (String) - Phone number
  - Cidade (String) - City of residence
  - Preferencias (String) - Event category preferences
  - eventosConfirmados (Set<String>) - Set of confirmed event IDs
  
- **Event Model** (src/models/Event.java): Represents events with all mandatory attributes:
  - ID (String) - Auto-generated unique identifier
  - Nome (String) - Event name
  - Endereco (String) - Event address
  - Categoria (EventCategory enum) - Event category
  - Horario (LocalDateTime) - Event date and time
  - Descricao (String) - Event description
  - participantes (Set<String>) - Set of participant user IDs
  
- **EventCategory Enum** (src/models/EventCategory.java): 7 predefined categories:
  - FESTA (Festa)
  - EVENTO_ESPORTIVO (Evento Esportivo)
  - SHOW (Show)
  - CULTURAL (Cultural)
  - GASTRONOMICO (Gastronômico)
  - EDUCACIONAL (Educacional)
  - CORPORATIVO (Corporativo)

**Architecture Pattern:**
- **Models** (src/models/): Domain entities (User, Event, EventCategory)
- **Managers** (src/managers/): Business logic layer
  - EventManager: Event CRUD operations, filtering, sorting
  - UserManager: User management and current session handling
- **Utils** (src/utils/): Utility classes
  - FileHandler: File I/O operations for persistence
- **UI** (src/ui/): Console interface layer
  - ConsoleUI: User interaction and menu navigation
- **Main** (src/Main.java): Application entry point

## Data Management

**File-Based Persistence:**
- Events stored in `events.data` text file
- Custom text format using pipe (|) delimiter: ID|Name|Address|Category|DateTime|Description|Participants
- Load on startup: EventManager reads events.data on initialization via FileHandler
- Save on changes: Events automatically persisted after create/update/delete operations
- Participants stored as comma-separated user IDs in the same line

**In-Memory Data Structures:**
- Collections to manage users and events during runtime
- RSVP relationships tracked between users and events
- Sorting mechanisms for chronological event ordering

## Core Functionalities

**User Management:**
- User registration with customizable attributes
- User profile storage and retrieval
- Association between users and their event participations

**Event Management:**
- Event creation with validation of mandatory fields
- Event listing and search capabilities
- Chronological sorting by DateTime
- Event status tracking (upcoming, ongoing, completed)

**RSVP System:**
- Users can confirm attendance to events
- View confirmed events per user
- Cancel participation functionality
- Track event participants

**Time-Based Features:**
- DateTime structure for precise event scheduling
- Detection of currently occurring events
- Identification of past events
- Sorting events by proximity (nearest first)

## Console Interface

**User Interaction Flow:**
1. Main menu with options for registration, event browsing, and management
2. User registration workflow
3. Event creation workflow with guided input
4. Event browsing with filtering options
5. RSVP management interface
6. Event status displays (upcoming, current, past)

# External Dependencies

**Java Standard Library:**
- `java.time` package: DateTime, LocalDateTime for time management and event scheduling
- `java.io` package: File I/O operations for events.data persistence (FileReader, FileWriter, BufferedReader, BufferedWriter)
- `java.util` package: Collections (ArrayList, HashMap) for data management, sorting utilities

**Development Environment:**
- Java GraalVM 22.3 (installed via Replit modules)
- Console-based execution (no GUI framework)
- Compilation: javac with organized src/ and bin/ directories
- Execution: java -cp bin Main
- Git for version control (configured with .gitignore)

**No External Libraries:**
- The project appears to use only Java standard library
- No database dependencies (file-based storage)
- No external frameworks or third-party services