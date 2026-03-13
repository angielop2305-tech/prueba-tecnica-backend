# Pruebas Unitarias - JUnit 5 y Mockito

## 📋 Resumen de Cobertura

### ✅ Clases Testeadas
1. **UsuarioControllerTest** - 10 pruebas
2. **UsuarioServiceTest** - 6 pruebas
3. **ProcesadorPersonasTest** - 10 pruebas

**Total: 26 pruebas unitarias**

---

## 🧪 UsuarioControllerTest

### Tecnologías Utilizadas
- `@WebMvcTest` - Para pruebas de controladores
- `MockMvc` - Para simular peticiones HTTP
- `@MockBean` - Para mockear el servicio
- `ObjectMapper` - Para serializar/deserializar JSON

### Casos de Prueba

| # | Test | Descripción | Status Esperado |
|---|------|-------------|-----------------|
| 1 | `procesarUsuario_ConDatosValidos_DebeRetornar200YMapaDeEdadesImpares` | Usuario válido retorna mapa con edades impares | 200 OK |
| 2 | `procesarUsuario_ConNombreVacio_DebeRetornar400` | Nombre vacío lanza error de validación | 400 Bad Request |
| 3 | `procesarUsuario_ConNombreNull_DebeRetornar400` | Nombre null lanza error de validación | 400 Bad Request |
| 4 | `procesarUsuario_ConEdadCero_DebeRetornar400` | Edad 0 lanza error de validación | 400 Bad Request |
| 5 | `procesarUsuario_ConEdadNegativa_DebeRetornar400` | Edad negativa lanza error de validación | 400 Bad Request |
| 6 | `procesarUsuario_ConEdadNull_DebeRetornar400` | Edad null lanza error de validación | 400 Bad Request |
| 7 | `procesarUsuario_CuandoServiceLanzaExcepcion_DebeRetornar400ConMensaje` | Excepción del service retorna mensaje | 400 Bad Request |
| 8 | `procesarUsuario_ConMultiplesErroresDeValidacion_DebeRetornar400ConTodosLosErrores` | Múltiples errores retornan todos los mensajes | 400 Bad Request |
| 9 | `procesarUsuario_ConEdadImpar_DebeInvocarServiceCorrectamente` | Edad impar invoca service correctamente | 200 OK |
| 10 | `procesarUsuario_ConEdadPar_DebeInvocarServiceCorrectamente` | Edad par invoca service (no aparece en resultado) | 200 OK |

---

## 🔧 UsuarioServiceTest

### Tecnologías Utilizadas
- `@ExtendWith(MockitoExtension.class)` - Para integración con Mockito
- `@Mock` - Para mockear ProcesadorPersonas
- `@InjectMocks` - Para inyectar mocks en el servicio
- `ArgumentMatchers` - Para verificar argumentos

### Casos de Prueba

| # | Test | Descripción | Resultado Esperado |
|---|------|-------------|-------------------|
| 1 | `procesarUsuario_ConUsuarioValido_DebeRetornarMapaConEdadesImpares` | Procesa usuario válido | Retorna mapa con 5 personas |
| 2 | `procesarUsuario_DebeAgregarUsuarioAlHashMap` | Verifica que el usuario se agrega al HashMap | Usuario presente en HashMap |
| 3 | `procesarUsuario_ConEdadPar_NoDebeAparecerEnResultado` | Usuario con edad par no aparece | Usuario ausente en resultado |
| 4 | `procesarUsuario_CuandoProcesadorLanzaExcepcion_DebePropagarlaa` | Propaga excepciones del procesador | Lanza IllegalArgumentException |
| 5 | `procesarUsuario_DebeIncluirTodasLasPersonasDelHashMap` | Verifica que todas las personas están en el HashMap | 8 personas en total |

---

## ⚙️ ProcesadorPersonasTest

### Tecnologías Utilizadas
- JUnit 5 puro (sin mocks)
- Pruebas de integración de la lógica de negocio

### Casos de Prueba

| # | Test | Descripción | Resultado Esperado |
|---|------|-------------|-------------------|
| 1 | `procesarPersonas_ConHashMapValido_DebeRetornarSoloEdadesImpares` | Filtra correctamente edades impares | Solo 3 personas con edades impares |
| 2 | `procesarPersonas_ConHashMapNull_DebeLanzarIllegalArgumentException` | HashMap null lanza excepción | IllegalArgumentException |
| 3 | `procesarPersonas_ConHashMapVacio_DebeLanzarIllegalArgumentException` | HashMap vacío lanza excepción | IllegalArgumentException |
| 4 | `procesarPersonas_ConEdadNegativa_DebeLanzarIllegalArgumentExceptionConNumero` | Edad negativa lanza excepción con detalles | Mensaje incluye nombre y número |
| 5 | `procesarPersonas_ConVariasEdadesNegativas_DebeLanzarExcepcionEnLaPrimera` | Múltiples negativos lanzan excepción | IllegalArgumentException |
| 6 | `procesarPersonas_ConSoloEdadesPares_DebeRetornarHashMapVacio` | Solo edades pares retorna vacío | HashMap vacío |
| 7 | `procesarPersonas_ConSoloEdadesImpares_DebeRetornarTodasLasPersonas` | Solo edades impares retorna todas | 4 personas |
| 8 | `procesarPersonas_ConEdadUno_DebeIncluirla` | Edad 1 (impar) se incluye | 1 persona |
| 9 | `procesarPersonas_ConEdadesMuyGrandes_DebeFuncionarCorrectamente` | Edades grandes funcionan | Filtra correctamente |
| 10 | `procesarPersonas_ConMuchasPersonas_DebeFiltrarCorrectamente` | Muchas personas se filtran bien | 5 personas con edades impares |

---

## 🚀 Ejecutar las Pruebas

### Ejecutar todas las pruebas
```bash
mvn test
```

### Ejecutar una clase específica
```bash
mvn test -Dtest=UsuarioControllerTest
mvn test -Dtest=UsuarioServiceTest
mvn test -Dtest=ProcesadorPersonasTest
```

### Ejecutar un test específico
```bash
mvn test -Dtest=UsuarioControllerTest#procesarUsuario_ConDatosValidos_DebeRetornar200YMapaDeEdadesImpares
```

### Ver reporte de cobertura (con JaCoCo)
```bash
mvn clean test jacoco:report
```

---

## 📊 Estructura de las Pruebas

```
src/test/java/com/angie/backend/
├── controller/
│   └── UsuarioControllerTest.java      (10 tests)
├── service/
│   └── UsuarioServiceTest.java         (6 tests)
├── ejercicio/
│   └── ProcesadorPersonasTest.java     (10 tests)
└── AngieBackendApplicationTests.java
```

---

## 🎯 Patrones de Prueba Utilizados

### AAA Pattern (Arrange-Act-Assert)
Todas las pruebas siguen el patrón:
```java
@Test
void nombreDelTest() {
    // Arrange - Preparar datos
    UsuarioDto usuario = new UsuarioDto("Roberto", 35);
    
    // Act - Ejecutar acción
    Map<String, Integer> resultado = service.procesarUsuario(usuario);
    
    // Assert - Verificar resultado
    assertNotNull(resultado);
    assertEquals(5, resultado.size());
}
```

### Given-When-Then (BDD Style)
Los nombres de los tests siguen el formato:
- **Given**: `procesarUsuario_Con...`
- **When**: (implícito en la acción)
- **Then**: `_Debe...`

---

## ✅ Validaciones Cubiertas

### Validaciones de Entrada (Controller)
- ✅ Nombre no vacío
- ✅ Nombre no null
- ✅ Edad mayor que 0
- ✅ Edad no null
- ✅ Múltiples errores simultáneos

### Validaciones de Negocio (ProcesadorPersonas)
- ✅ HashMap no null
- ✅ HashMap no vacío
- ✅ Sin números negativos
- ✅ Filtrado de edades impares
- ✅ Exclusión de edades pares

### Integración (Service)
- ✅ Usuario se agrega al HashMap
- ✅ Se invoca ProcesadorPersonas
- ✅ Se propagan excepciones
- ✅ Resultado correcto

---

## 🔍 Verificaciones con Mockito

### Verify - Verificar invocaciones
```java
verify(procesadorPersonas, times(1)).procesarPersonas(any(HashMap.class));
verify(usuarioService, never()).procesarUsuario(any(UsuarioDto.class));
```

### ArgumentMatchers - Verificar argumentos
```java
verify(procesadorPersonas).procesarPersonas(argThat(mapa -> 
    mapa.containsKey("Roberto") && mapa.get("Roberto").equals(35)
));
```

### When-ThenReturn - Simular respuestas
```java
when(usuarioService.procesarUsuario(any(UsuarioDto.class)))
    .thenReturn(resultadoEsperado);
```

### When-ThenThrow - Simular excepciones
```java
when(procesadorPersonas.procesarPersonas(any(HashMap.class)))
    .thenThrow(new IllegalArgumentException("Error"));
```

---

## 📈 Buenas Prácticas Implementadas

1. ✅ **Nombres descriptivos**: Los tests explican qué hacen
2. ✅ **Independencia**: Cada test es independiente
3. ✅ **Setup con @BeforeEach**: Inicialización común
4. ✅ **Assertions claras**: Verificaciones específicas
5. ✅ **Cobertura completa**: Casos positivos y negativos
6. ✅ **Mocks apropiados**: Solo se mockea lo necesario
7. ✅ **Verificaciones de Mockito**: Se verifica el comportamiento
8. ✅ **Tests rápidos**: No hay dependencias externas

---

## 🎓 Conceptos Clave

### @WebMvcTest
- Carga solo el contexto web (controllers)
- Más rápido que @SpringBootTest
- Ideal para probar controllers

### @ExtendWith(MockitoExtension.class)
- Habilita anotaciones de Mockito
- @Mock, @InjectMocks, @Spy

### MockMvc
- Simula peticiones HTTP sin levantar servidor
- Permite probar endpoints completos

### @MockBean
- Crea un mock y lo registra en el contexto de Spring
- Reemplaza el bean real

---

## 📝 Ejemplo de Salida

```
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.angie.backend.controller.UsuarioControllerTest
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
[INFO] Running com.angie.backend.service.UsuarioServiceTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
[INFO] Running com.angie.backend.ejercicio.ProcesadorPersonasTest
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 26, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[SUCCESS] BUILD SUCCESS
```
