# 🧪 Android Testing Workshop

![Android Testing Workshop Banner](assets/banner.png)

Bienvenido al repositorio oficial del **Android Testing Workshop**, un taller práctico diseñado especialmente para desarrolladores de Android con **cero conocimiento previo en pruebas (unit testing)** que desean aprender a probar sus aplicaciones de manera profesional, mantenible y escalable.

---

## 🎯 Objetivo del Workshop

El objetivo de este taller es desmitificar el testing en Android. Aprenderás a diseñar tu arquitectura para que sea **fácil de probar (Testable Architecture)**, aplicando las mejores prácticas de la industria como **Test Doubles (Fakes)**, el patrón **Test Harness**, **ViewStateMappers** y **Compose UI Testing**, sin depender de librerías de mocking pesadas (como Mockito).

---

## 🚀 Aplicación del Workshop: Onboarding Flow

Para aprender testing práctico, trabajaremos con una aplicación sencilla pero muy real:

### 📱 Flujo de Navegación:
1. **Pantalla de Onboarding**: Consta de 3 pantallas consecutivas con imagen, título y subtítulo.
2. **Persistencia en DataStore**: Al finalizar el onboarding, se guarda un flag de confirmación en `DataStore`.
3. **Redirección Automática**: Al volver a abrir la aplicación:
   - Si el onboarding **no se ha completado** ➔ Muestra el `OnboardingScreen`.
   - Si el onboarding **ya se completó** ➔ Se salta el onboarding e inicia directamente en el `HomeScreen`.

```mermaid
graph TD
    A[Inicio de la App] --> B{¿Onboarding Completado en DataStore?}
    B -- No --> C[OnboardingScreen - 3 Pasos]
    C --> D[Click en Finalizar]
    D --> E[Guardar flag en DataStore]
    E --> F[Navegar a HomeScreen]
    B -- Sí --> F
```

---

## 🧠 Arquitectura y Patrón ViewStateMapper

En este workshop promovemos la separación clara de responsabilidades mediante el patrón **ViewStateMapper**:

### ¿Por qué usamos ViewStateMapper?
Si colocamos información como títulos, descripciones o recursos de imágenes directamente dentro del `@Composable`, tendríamos que escribir pruebas de UI (Compose Tests) para verificar que la información es correcta. 

Las pruebas de UI son más lentas y costosas de mantener. Al extraer esta lógica hacia un **ViewStateMapper** (clase pura de Kotlin), podemos realizar **Unit Tests ultrarrápidos y económicos** a la información sin tocar la interfaz gráfica.

---

## 🧪 Estructura de Pruebas del Proyecto

El repositorio incluye 3 niveles de pruebas fundamentales:

| Clase de Test | Tipo de Test | Responsabilidad / ¿Qué probamos? |
| :--- | :--- | :--- |
| **`OnboardingViewStateMapperTest`** | Unit Test | **¿La información mostrada es correcta?** Verifica títulos, subtítulos e IDs de imágenes para cada página sin levantar la UI. |
| **`OnboardingViewModelTest`** | Unit Test | **¿El comportamiento es correcto?** Verifica el estado, que el valor se guarde correctamente en `DataStore` y la navegación entre pasos al presionar el botón. |
| **`OnboardingScreenTest`** | Compose UI Test | **¿Los elementos visuales existen?** Verifica que los botones y componentes gráficos estén presentes e interactivos en pantalla. |

---

## 📚 Lo que Aprenderás en el Workshop

- 🎭 **Test Doubles sin Mocks**: Uso exclusivo de **Fakes** en lugar de Mocks o Mockito para pruebas más deterministas y mantenibles.
- 🧰 **Test Harness Pattern**: Creación de entornos de prueba reutilizables para evitar duplicar código de configuración (`setUp`).
- 🕵️ **Spies**: Cómo y cuándo utilizar un Spy para verificar interacciones específicas.
- 🧩 **Testing en Jetpack Compose**: Fundamentos de pruebas en interfaces declarativas.
- 📐 **Pirámide y Costo del Testing**: Entender la diferencia de costo y velocidad entre Unit Tests vs UI Tests.

---

## 📅 Estructura del Workshop (5 Sesiones)

El taller está dividido en **5 sesiones secuenciales de 1 hora cada una**. Es muy importante no perderse ninguna sesión, ya que cada una construye sobre el código y los conceptos de la sesión anterior:

1. **Sesión 1: Introducción e Importancia del Testing**
2. **Sesión 2: Test Doubles y ViewStateMapperTest**
3. **Sesión 3: Test Factory y ViewModelTest**
4. **Sesión 4: Spies & Test Harness**
5. **Sesión 5: Pruebas de UI con Jetpack Compose y Cierre**

---

## ⚙️ Requisitos Técnicos e Instalación

- **Android Studio**: Jellyfish / Ladybug (o superior).
- **JDK**: Java 17 o superior.
- **Gradle**: 8.9 (incluido mediante `./gradlew`).

### Ejecutar las Pruebas Unitarias desde la Terminal:
```bash
./gradlew test
```

---

## 🤝 Repositorio Práctico

Este repositorio contiene todo el código inicial y de referencia para acompañarte paso a paso durante las 5 sesiones del taller. ¡Siéntete libre de clonarlo y experimentar! 🚀
