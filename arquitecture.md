Separar la lógica de negocio (Domain), la implementación técnica (Data/Infrastructure) y la interfaz de usuario (Presentation/UI).
Esto facilita la escalabilidad, testeo y mantenimiento del proyecto.

Separar la lógica de negocio (Domain), la implementación técnica (Data/Infrastructure) y la interfaz de usuario (Presentation/UI).
Esto facilita la escalabilidad, testeo y mantenimiento del proyecto.

🧱 Estructura base DDD para proyecto Kotlin Android

📁 Ruta: app/src/main/java/com/upc/frostlink

com/
└── upc/
    └── frostlink/
        ├── App.kt                               # Clase Application (inicialización global)
        │
        ├── di/                                  # Inyección de dependencias globales (Hilt)
        │   ├── NetworkModule.kt
        │   ├── DatabaseModule.kt
        │   ├── RepositoryModule.kt
        │   └── UseCaseModule.kt
        │
        ├── core/                                # Núcleo del dominio
        │   ├── domain/
        │   │   ├── model/                       # Entidades del dominio
        │   │   │   ├── User.kt
        │   │   │   ├── CoffeeRecipe.kt
        │   │   │   └── Cafe.kt
        │   │   ├── repository/                  # Interfaces de repositorio
        │   │   │   ├── CoffeeRepository.kt
        │   │   │   └── AuthRepository.kt
        │   │   └── usecase/                     # Casos de uso del dominio
        │   │       ├── GetCoffeesUseCase.kt
        │   │       ├── SaveRecipeUseCase.kt
        │   │       └── LoginUserUseCase.kt
        │   │
        │   ├── data/                            # Implementaciones concretas
        │   │   ├── datasource/                  # Data sources (local / remoto)
        │   │   │   ├── LocalCoffeeDataSource.kt
        │   │   │   └── RemoteCoffeeDataSource.kt
        │   │   ├── repositoryimpl/              # Implementaciones de repositorios
        │   │   │   ├── CoffeeRepositoryImpl.kt
        │   │   │   └── AuthRepositoryImpl.kt
        │   │   ├── network/                     # Retrofit / Ktor API
        │   │   │   ├── ApiService.kt
        │   │   │   └── NetworkClient.kt
        │   │   ├── database/                    # Persistencia local (Room)
        │   │   │   ├── AppDatabase.kt
        │   │   │   └── CoffeeDao.kt
        │   │   └── mapper/                      # Conversión entre capas (DTO ↔ Entidad)
        │   │       ├── CoffeeMapper.kt
        │   │       └── UserMapper.kt
        │   │
        │   ├── utils/                           # Helpers generales
        │   │   ├── DateExtensions.kt
        │   │   ├── Result.kt
        │   │   └── NetworkUtils.kt
        │   │
        │   └── common/                          # Constantes, enums, tipados
        │       ├── Constants.kt
        │       └── AppError.kt
        │
        ├── features/                            # Módulos funcionales (UI + lógica)
        │   ├── home/
        │   │   ├── domain/
        │   │   │   └── GetHomeDataUseCase.kt
        │   │   ├── data/
        │   │   │   └── HomeRepositoryImpl.kt
        │   │   ├── ui/
        │   │   │   ├── HomeScreen.kt
        │   │   │   ├── HomeViewModel.kt
        │   │   │   └── components/
        │   │   │       ├── CoffeeCard.kt
        │   │   │       └── RecipeList.kt
        │   │   └── di/
        │   │       └── HomeModule.kt
        │   │
        │   ├── auth/
        │   │   ├── domain/
        │   │   │   └── ValidateLoginUseCase.kt
        │   │   ├── data/
        │   │   │   └── AuthRepositoryImpl.kt
        │   │   ├── ui/
        │   │   │   ├── LoginScreen.kt
        │   │   │   ├── RegisterScreen.kt
        │   │   │   └── components/
        │   │   │       ├── LoginForm.kt
        │   │   │       └── RegisterForm.kt
        │   │   └── di/
        │   │       └── AuthModule.kt
        │   │
        │   └── recipes/
        │       ├── domain/
        │       ├── data/
        │       └── ui/
        │
        └── shared/                              # Módulo compartido entre features
            ├── models/
            │   ├── ApiResponse.kt
            │   ├── ErrorResponse.kt
            │   └── UiState.kt
            │
            ├── ui/
            │   ├── components/
            │   │   ├── PrimaryButton.kt
            │   │   ├── LoadingSpinner.kt
            │   │   └── CustomTextField.kt
            │   ├── theme/
            │   │   ├── Color.kt
            │   │   ├── Shape.kt
            │   │   ├── Theme.kt
            │   │   └── Type.kt
            │   └── navigation/
            │       ├── NavGraph.kt
            │       ├── Destinations.kt
            │       └── NavigationManager.kt
            │
            └── utils/
                ├── Logger.kt
                ├── Validators.kt
                └── Resource.kt


                Módulos Gradle (recomendado)

Cada capa o feature puede ser un módulo independiente:


Módulo
Descripción
:app
Punto de entrada, setup de Hilt, navigation y DI global.
:core:domain
Reglas del negocio, entidades y casos de uso.
:core:data
Implementaciones concretas de repositorios, base de datos, API.
:core:common
Utilidades, tipos comunes, extensiones.
:features:home
Pantallas, ViewModels y casos de uso específicos del módulo Home.
:features:auth
Módulo de autenticación.
:shared:ui
Componentes UI reutilizables.
:shared:models
Modelos genéricos compartidos.


🧩 Ejemplo de flujo (Home Feature)

features/home/
 ├── domain/
 │   ├── model/
 │   │   └── User.kt
 │   ├── repository/
 │   │   └── UserRepository.kt
 │   └── usecase/
 │       └── GetUserProfileUseCase.kt
 │
 ├── data/
 │   ├── datasource/
 │   │   └── RemoteUserDataSource.kt
 │   ├── repositoryimpl/
 │   │   └── UserRepositoryImpl.kt
 │   └── mapper/
 │       └── UserMapper.kt
 │
 ├── ui/
 │   ├── HomeScreen.kt
 │   ├── HomeViewModel.kt
 │   └── components/
 │       └── ProfileCard.kt
 └── di/
     └── HomeModule.kt

     


PUNTO IPORTANTE SOLO CREAR CARPETA EN DONDE VAS TENR ARCHIVOS QUE VAS A PONER NO CREAR CARPETAS VACIAS

NO TOCAR versiones de liberias solo agregar


Guía de Estilo Web – Color Sky Blue


Color
Código
#0884C4
#5C9BD0
#8AB3DC
#B3CCE8
#D9E5F3

Dado que los botones y fondos pueden variar según el contexto, la plataforma emplea diferentes tonalidades de celeste para mantener coherencia visual.

color_section

*Figura 1:* Guías de Estilo Web – Color Sky Blue
De manera complementaria, se utiliza una paleta de rojo claro para resaltar ventanas, fondos o íconos que indiquen errores del sistema, alertas o estados críticos, facilitando su identificación por parte del usuario.

color_section

Figura 2: Guías de Estilo Web - Color Rojo.

🔴 Guía de Estilo Web – Color Rojo
Color
Código
#0884C4
#5C9BD0
#8AB3DC
#B3CCE8
#D9E5F3

