# Hotel Manager - Aplicacion Completa

Sistema de gestion de habitaciones y reservas de hotel con backend en Spring Boot y frontend en Angular.

## Tecnologias utilizadas

Backend:
- Java 17
- Spring Boot 3.2
- Spring Data JPA
- PostgreSQL
- Lombok
- Maven

Frontend:
- Angular 20
- Angular Material
- TypeScript
- RxJS

## Requisitos previos

- Java 17 o superior
- PostgreSQL 14 o superior
- Node.js 18 o superior
- Angular CLI (instalar con npm install -g @angular/cli)
- Git

## Clonar el repositorio

git clone https://github.com/GuilmarCJ/ProyectoHotel.git


## Configuracion del Backend (Spring Boot)

### 1. Crear la base de datos en PostgreSQL

Accede a psql o usa pgAdmin:

CREATE DATABASE hotel_db;

### 2. Configurar credenciales

en application.properties cambia tu clave

### 3. Ejecutar el backend

El servidor quedara escuchando en http://localhost:8080

### 4. Endpoints disponibles

Metodo GET /api/rooms -> Listar habitaciones
Metodo POST /api/rooms -> Crear habitacion
Metodo PUT /api/rooms/{id}?available=... -> Cambiar disponibilidad
Metodo GET /api/reservations -> Listar reservas
Metodo POST /api/reservations -> Crear reserva
Metodo DELETE /api/reservations/{id} -> Cancelar reserva

## Configuracion del Frontend (Angular)

### 1. Instalar dependencias

cd frontend
npm install

### 2. Configurar URL del backend (si es necesario)

Por defecto el frontend apunta a http://localhost:8080/api. Si cambias el puerto, edita los archivos room.service.ts y reservation.service.ts.

### 3. Ejecutar la aplicacion

ng serve

Abrir http://localhost:4200 en el navegador.

## Uso de la aplicacion

Pestana "Gestion de Habitaciones"
- Lista de habitaciones: tabla con numero, tipo, precio y disponibilidad.
- Filtrar: escribe en el campo de busqueda para filtrar por numero o tipo.
- Crear habitacion: completa el formulario (numero, tipo, precio) y haz clic en "Registrar".
- Cambiar disponibilidad: boton que alterna entre "disponible" y "no disponible" (pide confirmacion).
- Paginacion: navega entre paginas de resultados.

Pestana "Gestion de Reservas"
- Lista de reservas: muestra cliente, fechas, habitacion, precio total y boton para cancelar.
- Filtrar: busqueda por nombre de cliente o numero de habitacion.
- Crear reserva: selecciona una habitacion disponible, ingresa fechas (validacion: check-out > check-in, check-in no anterior a hoy). El backend verifica que no haya solapamiento con otras reservas.
- Cancelar reserva: elimina la reserva y libera la habitacion si no hay reservas futuras.

Mensajes de error y confirmacion
- Los errores del backend se muestran en notificaciones rojas.
- Las acciones importantes (cambiar disponibilidad, cancelar reserva) piden confirmacion con confirm().
- Las operaciones exitosas muestran mensajes de exito.

## Solucion de problemas comunes

Problema: Error Connection refused
Solucion: Verifica que PostgreSQL este corriendo y que las credenciales en application.properties sean correctas.

Problema: CORS bloquea peticiones
Solucion: Asegurate de que el backend tenga @CrossOrigin(origins = "http://localhost:4200") en los controladores (ya incluido).

Problema: Angular no carga estilos de Material
Solucion: Ejecuta ng add @angular/material y elige un tema.

Problema: Error No provider for HttpClient
Solucion: Verifica que app.config.ts incluya provideHttpClient(withFetch()).

Problema: Fechas no se guardan correctamente
Solucion: En application.properties agrega spring.jackson.serialization.WRITE_DATES_AS_TIMESTAMPS=false.

