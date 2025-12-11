# Notes App - Flutter + Spring Boot

A mini Notes App with real-time sync, offline support, and beautiful animations built with Flutter and Spring Boot.

## Features

✅ **Authentication**
- Email login & signup with Spring Boot backend
- Secure user session management
- Logout functionality

✅ **Notes CRUD Operations**
- Create, read, update, and delete notes
- Each note supports: title, description, color tags, and image attachments
- Real-time synchronization across devices

✅ **Offline Support**
- Work offline with Hive local storage
- Automatic sync when back online
- Seamless user experience

✅ **Search & Filter**
- Full-text search across notes
- Filter notes by color tags
- Quick access to organized notes

✅ **Beautiful UI & Animations**
- Smooth transitions between screens
- Animated note cards with color highlights
- Responsive design for mobile and tablet
- Material Design 3 components

✅ **Modern Architecture**
- Clean separation of concerns
- Provider for state management (setState as base)
- Repository, Service, and Controller layers in backend
- Modular folder structure

✅ **Testing**
- Unit tests for Note model
- Widget tests for Login screen
- Integration ready

## Project Structure

### Backend (Spring Boot)

```
notes-app-backend/
├── src/main/java/com/notesapp/
│   ├── entity/
│   │   ├── User.java
│   │   └── Note.java
│   ├── dto/
│   │   ├── AuthRequest.java
│   │   ├── AuthResponse.java
│   │   ├── NoteRequest.java
│   │   └── NoteResponse.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   └── NoteRepository.java
│   ├── service/
│   │   ├── AuthService.java
│   │   └── NoteService.java
│   ├── controller/
│   │   ├── AuthController.java
│   │   └── NoteController.java
│   └── NotesAppApplication.java
└── pom.xml
```

### Frontend (Flutter)

```
notes-app-frontend/
├── lib/
│   ├── api/
│   │   ├── auth_api_client.dart
│   │   └── note_api_client.dart
│   ├── constants/
│   │   └── api_constants.dart
│   ├── models/
│   │   ├── note.dart
│   │   └── user.dart
│   ├── providers/
│   │   ├── auth_provider.dart
│   │   └── note_provider.dart
│   ├── services/
│   │   └── offline_storage_service.dart
│   ├── screens/
│   │   ├── auth/
│   │   │   ├── login_screen.dart
│   │   │   └── signup_screen.dart
│   │   └── notes/
│   │       ├── home_screen.dart
│   │       └── add_note_screen.dart
│   ├── theme/
│   │   └── app_theme.dart
│   └── main.dart
└── pubspec.yaml
```

## Setup Instructions

### Backend Setup (Spring Boot)

#### Prerequisites
- Java 17 or higher
- Maven 3.6+

#### Steps

1. Navigate to backend directory
```bash
cd notes-app-backend
```

2. Build the project
```bash
mvn clean install
```

3. Run the application
```bash
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

#### Database
- Uses embedded H2 database (no configuration needed)
- Database console available at: `http://localhost:8080/h2-console`

### Frontend Setup (Flutter)

#### Prerequisites
- Flutter SDK (3.0+)
- Dart SDK (included with Flutter)
- Android Studio or VS Code with Flutter extension

#### Steps

1. Navigate to frontend directory
```bash
cd notes-app-frontend
```

2. Install dependencies
```bash
flutter pub get
```

3. Update Android Emulator URL (if using Android)
   - In `lib/constants/api_constants.dart`, the baseUrl uses `10.0.2.2:8080` for Android emulator
   - For physical device, replace with your machine's IP address

4. Run the app
```bash
flutter run
```

## API Endpoints

### Authentication

```
POST /api/auth/signup
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "password123",
  "fullName": "John Doe"
}
```

```
POST /api/auth/login
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "password123"
}
```

```
POST /api/auth/logout
```

### Notes Management

```
GET /api/notes/{userId}
- Get all notes for a user

POST /api/notes/create/{userId}
- Create a new note

GET /api/notes/{userId}/note/{noteId}
- Get specific note

PUT /api/notes/update/{userId}/{noteId}
- Update a note

DELETE /api/notes/delete/{userId}/{noteId}
- Delete a note

GET /api/notes/search/{userId}?query=searchTerm
- Search notes

GET /api/notes/filter/{userId}/{colorTag}
- Filter notes by color
```

## State Management

The app uses **Provider** package with **setState** for state management:

- **AuthProvider**: Manages user authentication state
- **NoteProvider**: Manages notes list and operations
- **OfflineStorageService**: Manages local storage with Hive

## Color Tags

Available colors for notes:
- Yellow
- Blue
- Green
- Red
- Purple
- Orange
- Pink
- Cyan

## Testing

### Run Unit Tests
```bash
flutter test test/models/note_test.dart
```

### Run Widget Tests
```bash
flutter test test/screens/login_screen_test.dart
```

### Run All Tests
```bash
flutter test
```

## Features Implemented

### ✅ Authentication
- Email/password signup and login
- Session persistence
- Logout functionality

### ✅ Notes CRUD
- Create notes with title, description, color, and image
- Edit existing notes
- Delete notes
- View all notes in grid layout

### ✅ Real-Time Sync
- Sync notes with backend
- Automatic updates on all operations
- Base64 encoding for images

### ✅ Offline Mode
- Hive local database
- Automatic fallback to offline data
- Sync when connection restored

### ✅ Search & Filter
- Full-text search implementation
- Color tag filtering
- Quick filter chips

### ✅ UI & Animations
- Smooth page transitions
- Animated note cards
- Responsive grid layout
- Material Design 3 theme
- Loading indicators

### ✅ Architecture
- Clean folder structure
- Separation of concerns (API, Models, Providers, Screens)
- Backend: Controller → Service → Repository pattern
- Reusable components

### ✅ Testing
- Unit tests for Note model
- Widget tests for Login screen
- Test coverage for key functionality

## Architecture

### Backend Architecture
```
Controller Layer
    ↓
Service Layer (Business Logic)
    ↓
Repository Layer (Data Access)
    ↓
Database (H2)
```

### Frontend Architecture
```
Screens (UI)
    ↓
Providers (State Management)
    ↓
API Clients & Services
    ↓
Local Storage (Hive) & Remote Server
```

## Responsive Design

The app is fully responsive:
- **Mobile**: 2-column grid for notes
- **Tablet**: 3-column grid for notes
- Adaptive padding and spacing
- Touch-friendly buttons and inputs

## Security Notes

⚠️ This is a demo application for educational purposes:
- Passwords are stored in plain text (not recommended for production)
- No authentication tokens/JWT implemented
- Add proper encryption for production use

## Tech Stack

### Backend
- Spring Boot 3.1.5
- Spring Data JPA
- H2 Database
- Maven
- Java 17

### Frontend
- Flutter 3.0+
- Dart
- Provider (State Management)
- Hive (Local Storage)
- HTTP (Networking)
- Image Picker
- Material Design 3

## Future Enhancements

- [ ] Dark mode support
- [ ] Cloud backup
- [ ] Share notes with others
- [ ] Rich text editor
- [ ] Tags and categories
- [ ] Voice notes
- [ ] Reminder notifications
- [ ] Multiple images per note
- [ ] Collaborative editing
- [ ] SQLite database for backend

## Troubleshooting

### Connection Issues
- Ensure backend is running on port 8080
- For Android emulator, use `10.0.2.2` instead of `localhost`
- For physical device, use your machine's IP address

### Build Issues
- Run `flutter clean` and `flutter pub get`
- For backend: `mvn clean install`

### Database Issues
- H2 database auto-creates on startup
- Check `http://localhost:8080/h2-console` if needed
- Default credentials: username `sa`, password empty

## Contributing

Feel free to fork and submit pull requests for improvements.

## License

This project is open source and available under the MIT License.

---

**Happy Note Taking! 📝**
