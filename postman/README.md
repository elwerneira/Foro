# Pruebas con Postman

Importar `foro.postman_collection.json` (17 solicitudes) y ejecutarla en su orden. La variable `baseUrl` apunta a `http://localhost:8082`.

Primero iniciar Usuarios (8081) y después Foro (8082). Oracle debe estar disponible.

Basic Auth y los cuerpos JSON están preparados con cuentas académicas. No usar credenciales de Oracle en Postman.

Los POST guardan sus IDs en variables y las solicitudes finales eliminan solamente los registros creados en esa ejecución. No cambiar los IDs a mano.
