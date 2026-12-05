# FaltaUno! ⚽🏀

Aplicación móvil desarrollada para la comunidad de la **Universidad Politécnica de Victoria** que permite organizar, descubrir y unirse a "retas" de fútbol y básquetbol, gestionando horarios de disponibilidad y un sistema de reputación por asistencia.

## 🛠️ Tecnologías Utilizadas

* **Frontend (Android):** Kotlin, Jetpack Compose, Material 3.

* **Arquitectura:** MVVM (Model-View-ViewModel) y Navigation Compose.

* **Backend (API):** PHP (PDO) sobre servidor Apache (XAMPP).

* **Base de Datos:** MariaDB/MySql.

## 📁 Estructura del Repositorio

```
FaltaUno/
├── app/                         # Código fuente de la aplicación Android (Kotlin + Compose)
│   └── src/main/java/com/example/faltauno/
│       ├── ApiClient.kt         # Configuración de la URL base del servidor
│       ├── FaltaUnoApi.kt       # Definición de peticiones a la API
│       ├── FUViewModel.kt       # Lógica de negocio y estados reactivos
│       ├── MainActivity.kt      # Controlador de navegación (NavHost)
│       ├── Modelos.kt           # Data classes del proyecto
│       └── P*.kt                # Vistas de la interfaz de usuario
├── backend/
│   ├── faltauno_api/            # Scripts PHP que conectan la app con la base de datos
│   └── faltauno_db.sql          # Script SQL con la estructura de la base de datos
└── README.md                    # Guía de instalación y ejecución

```

## 📋 Requisitos Previos

* **Android Studio** instalado.

* **XAMPP** (con módulos Apache y MySQL/MariaDB).

* Un emulador de Android o un teléfono físico conectado **exactamente a la misma red Wi-Fi** que la computadora donde corre XAMPP.

## 🚀 Guía de Instalación y Ejecución

Sigue estos pasos en orden para levantar el servidor local y probar la aplicación:

### 1. Instalar y encender XAMPP

1. Descarga e instala **XAMPP**.

2. Abre el panel de control de XAMPP y haz clic en **Start** en los módulos **Apache** y **MySQL** hasta que ambos aparezcan en verde.

### 2. Importar la base de datos

1. Abre tu navegador y entra a `http://localhost/phpmyadmin`.

2. Crea una base de datos nueva llamada exactamente **`faltauno_db`**.

3. Selecciona la base de datos recién creada, ve a la pestaña **Importar** y sube el archivo ubicado en `backend/faltauno_db.sql` dentro de este repositorio.

4. **Verificación:** En el panel izquierdo de phpMyAdmin deben aparecer las 3 tablas: `usuarios`, `retas_canchas` e `invitaciones_asistencias`.

### 3. Colocar los archivos PHP (API)

1. Copia la carpeta `backend/faltauno_api` de este repositorio y pégala directamente dentro de `C:\xampp\htdocs\`.

2. **Verificación:** Abre `http://localhost/faltauno_api/conexion.php` en tu navegador. No debe mostrar error 404 ni mensajes de error de conexión (una pantalla en blanco confirma que la conexión fue exitosa).

### 4. Actualizar la IP en Android Studio

1. Abre este proyecto en **Android Studio**.

2. Abre la consola de Windows (`cmd`) y ejecuta el comando:

   ```
   ipconfig
   
   ```

3. Copia tu **Dirección IPv4** (por ejemplo, `192.168.1.15`).

4. Abre el archivo `app/src/main/java/com/example/faltauno/ApiClient.kt` y actualiza la constante `BASE_URL` con tu IP:

   ```
   private const val BASE_URL = "http://TU_IPV4/faltauno_api/"
   
   ```

### 5. Ejecutar la aplicación

* **En emulador:** Haz clic en el botón **Run (▶)** en la barra superior de Android Studio.

* **En celular físico:** Ve a **Build > Generate App Bundles or APKs > Generate APKs** (o *Build > Build Bundle(s) / APK(s) > Build APK(s)* según tu versión de Android Studio), instala el archivo `.apk` generado en tu teléfono y asegúrate de estar conectado a la misma red Wi-Fi que tu computadora.

> **Nota sobre el registro:** El sistema valida que los correos electrónicos pertenezcan al dominio institucional (`@upv.edu.mx`).
