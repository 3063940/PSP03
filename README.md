# Tarea 03: Programación de Servicios y Procesos

## Tarea RA3: Servidor y Cliente con comandos básicos en Java (Sockets TCP)

### 1. Objetivo de la práctica
El objetivo de esta práctica es desarrollar una aplicación en Java que permita la comunicación entre un cliente y un servidor utilizando sockets TCP. El servidor responderá a comandos específicos enviados por el cliente.

### 2. Descripción general
La aplicación constará de dos programas:

- **Servidor.java**: atenderá las conexiones de los clientes y responderá a ciertos comandos.  
- **Cliente.java**: permitirá al usuario enviar comandos y recibir las respuestas del servidor.

### 3. Comportamiento del servidor
El servidor deberá escuchar conexiones en el **puerto 5000** y atender cada cliente de forma individual.  
Deberá reconocer y responder a los siguientes comandos:

| Comando  | Respuesta del servidor |
|----------|----------------------|
| salir    | Finaliza la conexión con el cliente enviando un mensaje de despedida. |
| fecha    | Devuelve la fecha actual del sistema del servidor. |
| hora     | Devuelve la hora actual del sistema del servidor. |
| sistema  | Devuelve información sobre el sistema operativo del servidor (nombre y versión). |
