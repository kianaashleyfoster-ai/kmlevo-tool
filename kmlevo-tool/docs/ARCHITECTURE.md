# Orbital Architecture

## 🏗️ Project Structure

```
Orbital/
├── app/
│   ├── src/main/java/com/orbital/app/
│   │   ├── MainActivity.kt          # App entry point
│   │   ├── ui/                       # UI Layer (Jetpack Compose)
│   │   ├── data/                     # Data Layer (Room, Retrofit)
│   │   ├── domain/                   # Domain Layer (Use Cases)
│   │   ├── di/                       # Dependency Injection (Hilt)
│   │   └── utils/                    # Helper utilities
│   ├── src/main/res/                 # Resources (layouts, values)
│   └── AndroidManifest.xml           # App configuration
├── build.gradle                      # Project-level config
├── settings.gradle                   # Project settings
└── README.md                         # Project documentation
```

## 🎯 Architecture Pattern: MVVM

### Presentation Layer (UI)
- **MainActivity.kt** - Composable UI
- **ViewModel** - State management
- **Compose UI** - Modern Material Design 3

### Domain Layer
- **Use Cases** - Business logic
- **Entities** - Domain models
- **Repositories Interface** - Data abstraction

### Data Layer
- **Room Database** - Local storage
- **Retrofit** - API calls
- **Repositories** - Data sources implementation

## 🔄 Data Flow

```
UI Event → ViewModel → Use Case → Repository → Data Source
                    ↑            ↓
              State Flow ← Result ← Data Mapper
```

## 📦 Key Components

### 1. Navigation
- **Navigation Component** with NavHost
- **Safe Args** for type-safe arguments
- Single Top-level navigation (main feature)

### 2. State Management
- **StateFlow** for reactive state
- **SharedFlow** for events
- **ViewModel** for UI-related data

### 3. Dependency Injection
- **Hilt** for DI
- **Singleton** scope for repositories
- **ViewModel** injection

## 🎨 Design System

### Color Palette
- **Primary**: #3B82F6 (Blue-500)
- **Secondary**: #6366F1 (Indigo-500)
- **Tertiary**: #8B5CF6 (Violet-500)
- **Background**: Space dark theme
- **Surface**: Dark slate

### Typography
- **Body**: 16sp, 24sp line height
- **Buttons**: 14sp medium
- **Headings**: 24sp bold

### Spacing (dp)
- **xs**: 4
- **sm**: 8
- **md**: 16
- **lg**: 24
- **xl**: 32
- **xxl**: 48

## 📱 UI Components

### Core Screens
1. **SplashScreen** - App branding
2. **Onboarding** - Welcome flows
3. **MainScreen** - Primary interface
4. **Settings** - User preferences

### Reusable Components
- **OrbitalButton** - Primary action button
- **OrbitalCard** - Content container
- **OrbitalAppBar** - Top navigation bar
- **OrbitalFAB** - Floating action button

## ⚙️ Configuration

### Build Variants
- **debug**: Debuggable, no minification
- **release**: Minified, ProGuard enabled

### Feature Flags
- Enable/disable features via BuildConfig

## 🔧 Development Guidelines

### Code Style
- Kotlin conventions
- Android Studio default formatting
- Hilt annotation processing

### Testing
- **Unit Tests**: JUnit, Truth, Turbine
- **Instrumentation Tests**: Espresso, JUnit4
- **Compose Tests**: AndroidX Compose Testing

### Build Commands
```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Run tests
./gradlew test

# Run instrumentation tests
./gradlew connectedAndroidTest
```

## 🚀 Getting Started

1. Open in Android Studio Hedgehog+
2. Sync Gradle
3. Run on emulator/device
4. Enjoy Orbital! 🚀