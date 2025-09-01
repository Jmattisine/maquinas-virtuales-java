# Proyecto Java Básico – Máquinas Virtuales

## Descripción
Este proyecto corresponde a la Actividad Formativa – Semana 03, cuyo objetivo es relacionar máquinas virtuales con la ejecución de software en Java, sin utilizar un IDE.  
El estudiante debe compilar y ejecutar programas mediante **javac** y **java**, utilizando la **JVM (Java Virtual Machine)**.

El proyecto incluye dos programas:
1. **Main.java**: Solicita datos de un vehículo (marca, modelo, cilindrada, tipo de combustible y capacidad de pasajeros) y los muestra en pantalla.
2. **DeliveryApp.java**: Caso de estudio de una distribuidora de alimentos. Calcula el costo de despacho según reglas de negocio, dependiendo del total de compra y la distancia recorrida.

---

## Requerimientos Funcionales
- Capturar datos de usuario por consola con `Scanner`.
- Mostrar la información ingresada en un formato claro y estructurado.
- Calcular costo de despacho según reglas de negocio:
  - Compra > $50.000 y distancia ≤ 20 km → Despacho gratis.
  - Compra entre $25.000 y $49.999 → $150 por km.
  - Compra < $25.000 → $300 por km.
- Compilar y ejecutar desde línea de comandos (`javac`, `java`).
- Documentar el proceso en GitHub (código comentado, capturas, cronograma, historias de usuario).

## Requerimientos No Funcionales
- Uso de **JDK 8 o superior** (OpenJDK/Temurin/Oracle).
- Ejecución en **JVM**, garantizando portabilidad.
- Código comentado línea por línea con explicaciones claras.
- Organización del repositorio para mantener trazabilidad.
- Documentación clara y precisa en archivos Markdown.

---

## Instalación
1. Instalar JDK (8+).
2. Verificar instalación:
   ```bash
   java -version
   javac -version
