# Sistema Web de Gestión de Citas para una Barbería

Proyecto del curso **SC-403 Desarrollo de Aplicaciones Web y Patrones** – Universidad Fidélitas, III Cuatrimestre 2026.
Profesor: Andrés Aiello Rodríguez. Grupo **G7**.

**Integrantes**

- Pérez León Brenda
- Ramírez Venegas Isaac Gerardo
- Robles Vargas Dereck Darío
- Villarreal Sánchez Dennis Alfredo

## Descripción

Aplicación web que centraliza la información de servicios, barberos, horarios y citas de una barbería pequeña o mediana.
La página de inicio muestra los servicios disponibles; para reservar, el visitante debe registrarse e iniciar sesión.
Los clientes se registran, activan su cuenta con el enlace que reciben por correo, inician sesión, consultan los servicios, eligen un barbero y un horario disponible y reservan su cita.
El administrador gestiona servicios, barberos, horarios, clientes y el estado de las citas.

## Tecnologías

- Java 21 y Spring Boot 4.1.1 (Spring MVC, Spring Data JPA / Hibernate, Bean Validation)
- Spring Security con roles y rutas almacenadas en la base de datos, contraseñas con BCrypt
- Thymeleaf con Thymeleaf Extras Spring Security
- Spring Mail para el correo de activación de cuenta
- Internacionalización en español, inglés, francés y portugués
- Bootstrap 5.3.8, Font Awesome 7 y jQuery (WebJars)
- MySQL 8
- Lombok y Maven

## Requisitos de ejecución

1. JDK 21 y Maven (o NetBeans / IntelliJ con Maven integrado).
2. MySQL 8 ejecutándose en `localhost:3306`.
3. Ejecutar como usuario `root` el script `BarberiaG7/src/main/resources/creaTablas.sql`.
   Crea la base de datos `barberia`, el usuario `usuario_barberia` y los datos de ejemplo.
4. En `application.properties`, poner en `spring.mail.username` la cuenta de Gmail que envía los correos
   y en `spring.mail.password` una contraseña de aplicación de esa cuenta.
5. Ejecutar la aplicación desde la carpeta `BarberiaG7` con `mvn spring-boot:run` o con **Run Project** en NetBeans.
6. Abrir `http://localhost`. Si el puerto 80 está ocupado, cambiar `server.port` en `application.properties`.

### Usuarios de prueba

| Rol | Correo | Contraseña |
|-----|--------|------------|
| Administrador | administracion@barberia.com | cortesencillo2003 |
| Cliente | juanperez6572@gmail.com | 9942347 |

### Registro y activación

1. El cliente llena el registro y el sistema guarda la cuenta inactiva con una clave temporal.
2. El sistema le envía un correo con el enlace de activación.
3. En el enlace, el cliente revisa sus datos y define su contraseña; la cuenta queda activa.
4. Hasta activar la cuenta no puede iniciar sesión.

## Estructura del proyecto (capas)

```
BarberiaG7/src/main/java/com/barberia
├── domain        Entidades JPA: Rol, Usuario, Servicio, Barbero, Horario, EstadoCita, Cita, Ruta
├── repository    Interfaces JpaRepository con consultas derivadas
├── service       Lógica de negocio y seguridad (UsuarioDetailsService, RutaService)
├── controller    Controladores Spring MVC
├── ProjectConfig.java     Vistas, idioma y mensajes
├── SecurityConfig.java    Seguridad: rutas por rol, login, logout y BCrypt
└── BarberiaApplication.java
BarberiaG7/src/main/resources
├── templates     Vistas Thymeleaf + Bootstrap
├── static        CSS y JavaScript
├── messages*.properties   Textos en es, en, fr y pt
├── application.properties
└── creaTablas.sql
```

## Base de datos

9 tablas: `rol`, `usuario`, `ruta`, `servicio`, `barbero`, `barbero_servicio`, `horario`, `estado_cita` y `cita`.

Datos de ejemplo: tres servicios (corte, lavado y teñido de cabello) ofrecidos por el barbero Carlos Rodriguez, de lunes a viernes de 10:00 a 17:00.
La tabla `cita` registra las transacciones del sistema (reservaciones y sus cambios de estado).
La tabla `ruta` define qué rol puede entrar a cada ruta; `SecurityConfig` la lee al iniciar.

## Estado del proyecto

Las 20 historias de usuario están implementadas.

| HU | Historia | Prioridad | Estado |
|----|----------|-----------|--------|
| HU-01 | Registro de cliente | Alta | Implementada |
| HU-02 | Inicio de sesión | Alta | Implementada |
| HU-03 | Consulta de servicios | Alta | Implementada |
| HU-04 | Información del servicio | Media | Implementada |
| HU-05 | Consulta de barberos | Alta | Implementada |
| HU-06 | Consulta de horarios | Alta | Implementada |
| HU-07 | Reservación de cita | Alta | Implementada |
| HU-08 | Consulta de citas | Alta | Implementada |
| HU-09 | Cancelación de cita | Media | Implementada |
| HU-10 | Gestión de servicios | Alta | Implementada |
| HU-11 | Registro de barbero | Alta | Implementada |
| HU-12 | Modificación de barbero | Media | Implementada |
| HU-13 | Gestión de horarios | Alta | Implementada |
| HU-14 | Consulta de citas registradas | Alta | Implementada |
| HU-15 | Actualización del estado de una cita | Alta | Implementada |
| HU-16 | Consulta de información de clientes | Media | Implementada |
| HU-17 | Historial de citas | Baja | Implementada |
| HU-18 | Modificación de datos personales | Media | Implementada |
| HU-19 | Consulta de citas por fecha | Media | Implementada |
| HU-20 | Desactivación de barbero | Media | Implementada |

## Navegación

| Ruta | Pantalla | Acceso |
|------|----------|--------|
| `/` | Página de inicio con los servicios disponibles | Público |
| `/login` | Inicio de sesión | Público |
| `/registro/nuevo` | Registro de cliente | Público |
| `/registro/activacion/{correo}/{clave}` | Activación de la cuenta desde el correo | Público |
| `/cliente/servicios` | Servicios disponibles | Cliente |
| `/cliente/servicio/{id}` | Información del servicio y barberos | Cliente |
| `/cliente/reservar/{servicio}/{barbero}` | Fecha, horario y confirmación | Cliente |
| `/cliente/citas` | Mis próximas citas y cancelación | Cliente |
| `/cliente/historial` | Historial de citas | Cliente |
| `/cliente/perfil` | Modificar datos personales | Cliente |
| `/admin/dashboard` | Citas del día y próximas citas | Administrador |
| `/cita/listado` | Gestión de citas, filtro por fecha y estado | Administrador |
| `/barbero/listado` | Gestión de barberos | Administrador |
| `/horario/listado` | Gestión de horarios | Administrador |
| `/servicio/listado` | Gestión de servicios | Administrador |
| `/usuario/listado` | Consulta de clientes | Administrador |

## Flujo de trabajo en GitHub

- `main`: rama principal, solo recibe cambios por pull request revisado.
- Una rama por integrante o por funcionalidad.
- Cada pull request es revisado y aprobado por otro integrante antes del merge.
