# Historias de Usuario

## HU-01: Captura de datos de vehículo
**Como** usuario  
**Quiero** ingresar marca, modelo, cilindrada, combustible y capacidad de pasajeros  
**Para** visualizar mis datos confirmados en pantalla  

**Prioridad:** Alta  
**Supuestos:**  
- El usuario tiene acceso a un computador con Java instalado.  
- El programa se ejecuta en consola sin necesidad de interfaz gráfica.  

**Criterios de aceptación**  
- El sistema solicita cada dato de forma separada.  
- Los datos ingresados se muestran con el formato:  
  - "La marca que ha ingresado es: XXXX"  
  - "El modelo que ha ingresado es: XXXX"  
  - etc.  

---

## HU-02: Cálculo de costo de despacho
**Como** cliente de la distribuidora  
**Quiero** ingresar el total de mi compra y la distancia en kilómetros  
**Para** conocer el costo de despacho según reglas de negocio  

**Prioridad:** Alta  
**Supuestos:**  
- El usuario conoce el monto total de la compra y la distancia aproximada de despacho.  
- La compra se realiza dentro de un radio máximo permitido por la empresa.  

**Criterios de aceptación**  
- Si el total es > $50.000 y distancia ≤ 20 km → costo = $0.  
- Si el total está entre $25.000 y $49.999 → costo = $150 * km.  
- Si el total < $25.000 → costo = $300 * km.  
- El programa muestra total, distancia y costo calculado en consola.  

---

## HU-03: Documentación y repositorio
**Como** estudiante  
**Quiero** mantener el código, documentación y evidencias en un repositorio GitHub  
**Para** cumplir con la pauta de trabajo y asegurar trazabilidad  

**Prioridad:** Media  
**Supuestos:**  
- El estudiante tiene una cuenta activa en GitHub.  
- El repositorio es público y accesible para el docente.  

**Criterios de aceptación**  
- El repositorio contiene código comentado.  
- Incluye README con requerimientos, pasos y evidencias.  
- Incluye cronograma y capturas de compilación/ejecución.  
