# 🚀 Proyecto de Automatización - Demo Testim

## 🧩 Descripción del Proyecto
El presente proyecto de automatización tiene como objetivo validar las principales funcionalidades del sitio web [https://demo.testim.io/](https://demo.testim.io/), asegurando el correcto funcionamiento de los flujos relacionados con la búsqueda y reserva de viajes.

## 🔍 Funcionalidades Automatizadas
El proyecto cubre la automatización de las siguientes características:

- **Filtros por fecha de partida y regreso.**
- **Selección de cantidad de adultos y niños.**
- **Filtros por destino y valor máximo del vuelo.**
- **Validación del proceso de pago exitoso.**
- **Reserva correcta del viaje.**

## 🛠️ Tecnologías y Herramientas Utilizadas
- **Lenguaje:** Java
- **Gestor de dependencias:** [Gradle 8.7](https://gradle.org/releases/)
- **Framework de automatización:** [Serenity BDD](https://serenity-bdd.info/) con el patrón de diseño **Screenplay**
- **IDE recomendado:** [IntelliJ IDEA](https://www.jetbrains.com/idea/)
- **Ejecución en paralelo:** Configurada mediante Serenity

## 📊 Reportes

Serenity genera automáticamente reportes detallados de cada ejecución.
Puedes consultarlos en la siguiente ruta:
target/site/serenity/index.html

## ⚙️ Ejecución del Proyecto
Antes de ejecutar las pruebas, asegúrate de tener Gradle instalado y configurado correctamente en tu entorno.

### 🔧 Comando de ejecución
Para ejecutar las pruebas en paralelo, utiliza el siguiente comando en la terminal:

```bash
./gradlew clean test --no-daemon -Dserenity.parallel.threads=4