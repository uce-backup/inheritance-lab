# Laboratorio: herencia y compatibilidad de tipos

En este laboratorio completas una jerarquía de vehículos: la superclase `Vehiculo` y sus subclases `Auto` y
`Motocicleta`; métodos que reciben cualquier vehículo con una referencia `Vehiculo` y deciden según el tipo
real del objeto; y un alquiler que **tiene un** vehículo.

## Objetivos

- Escribir subclases con `extends`, que llaman a `super(...)` y agregan atributos y métodos propios.
- Redefinir un método con `@Override` y reutilizar la versión de la superclase con `super.describir()`.
- Usar referencias de la superclase (upcasting) y convertir hacia abajo (downcasting) sin provocar
  `ClassCastException`, comprobando antes con `instanceof`.
- Combinar herencia y composición: una clase que tiene un objeto de la jerarquía.

## Qué contiene el proyecto

```text
inheritance-lab/
├── README.md     este enunciado
├── pom.xml       configuración de Maven
└── src/
    ├── main/java/programming/inheritancelab/Vehiculo.java              superclase (parte A)
    ├── main/java/programming/inheritancelab/Auto.java                  subclase (parte A)
    ├── main/java/programming/inheritancelab/Motocicleta.java           subclase (parte A)
    ├── main/java/programming/inheritancelab/HerramientasVehiculo.java  métodos con referencias Vehiculo (parte B)
    ├── main/java/programming/inheritancelab/Alquiler.java              alquiler que tiene un Vehiculo (parte C)
    ├── main/java/programming/inheritancelab/VehiculosApp.java          programa que usa todo (ya está hecho)
    └── test/java/programming/inheritancelab/LaboratorioHerenciaTest.java  pruebas visibles
```

Completas `Vehiculo`, `Auto`, `Motocicleta`, `HerramientasVehiculo` y `Alquiler`: declaras sus atributos
privados y escribes el cuerpo de los constructores y los métodos marcados con `// TODO`. No cambies las
pruebas, ni `VehiculosApp`, ni los nombres, los parámetros o el tipo de retorno de los métodos: el docente
califica con estas pruebas y con otras adicionales.

## Cómo trabajar

1. Abre el proyecto desde el `pom.xml` y ejecuta las pruebas: al inicio fallan todas.
2. Dibuja primero el diagrama de clases UML de la jerarquía (las tres clases, sus atributos y métodos, y la
   flecha de generalización hacia `Vehiculo`) con las tablas de abajo, y compáralo con el que muestra el docente.
3. Completa las partes en orden: A, B y C. Después de cada método, ejecuta las pruebas.
4. Al final, ejecuta `VehiculosApp` y comprueba su salida (al final de este enunciado).

## Parte A ★: la jerarquía

### `Vehiculo`

| Atributo privado | Tipo | Regla |
|---|---|---|
| `placa` | `String` | placa |
| `marca` | `String` | marca |
| `anio` | `int` | año del modelo; si es menor que `ANIO_MINIMO` (1900), se guarda 1900 |

| Método | Devuelve | Ejemplo |
|---|---|---|
| `Vehiculo(placa, marca, anio)` | (constructor) | `new Vehiculo("GTR-0099", "Hino", 2015)` |
| `getPlaca()`, `getMarca()`, `getAnio()` | el atributo | `"GTR-0099"`, `"Hino"`, `2015` |
| `describir()` | placa, marca y año entre paréntesis | `"GTR-0099 Hino (2015)"` |

### `Auto extends Vehiculo`

| Atributo privado | Tipo | Regla |
|---|---|---|
| `puertas` | `int` | de `PUERTAS_MINIMAS` (2) a `PUERTAS_MAXIMAS` (5); fuera de ese rango se guarda `PUERTAS_POR_DEFECTO` (4) |

| Método | Devuelve | Ejemplo |
|---|---|---|
| `Auto(placa, marca, anio, puertas)` | (constructor: primero `super(placa, marca, anio)`) | `new Auto("PBA-1234", "Kia", 2022, 4)` |
| `getPuertas()` | las puertas | `4` |
| `describir()` | lo de `Vehiculo` y las puertas | `"PBA-1234 Kia (2022), 4 puertas"` |

### `Motocicleta extends Vehiculo`

| Atributo privado | Tipo | Regla |
|---|---|---|
| `cilindradaCc` | `int` | cilindrada en cc; si es menor que `CILINDRADA_MINIMA_CC` (50), se guarda 50 |

| Método | Devuelve | Ejemplo |
|---|---|---|
| `Motocicleta(placa, marca, anio, cilindradaCc)` | (constructor: primero `super(placa, marca, anio)`) | `new Motocicleta("IB-567A", "Suzuki", 2019, 650)` |
| `getCilindradaCc()` | la cilindrada | `650` |
| `esAltaCilindrada()` | `true` si la cilindrada es mayor que `ALTA_CILINDRADA_CC` (250) | 650 → `true`; 250 → `false` |
| `describir()` | lo de `Vehiculo` y la cilindrada | `"IB-567A Suzuki (2019), 650 cc"` |

## Parte B ★★: compatibilidad de tipos (`HerramientasVehiculo`)

Cada método recibe un `Vehiculo`, que puede ser un `Auto`, una `Motocicleta`, otro `Vehiculo` o `null`.
`obtenerTipo` ya está resuelto como ejemplo. Ninguno debe provocar `ClassCastException`.

| Método | Devuelve | Ejemplo |
|---|---|---|
| `esAuto(vehiculo)` | `true` si el objeto es un `Auto` | moto → `false`; `null` → `false` |
| `obtenerPuertas(vehiculo)` | las puertas si es un `Auto`; 0 si no lo es o si es `null` | auto de 2 puertas → `2`; moto → `0` |
| `calcularPeaje(vehiculo)` | el peaje según el tipo real (tabla de abajo) | auto → `1.00` |

| Vehículo | Peaje |
|---|---|
| `Auto` | `PEAJE_AUTO` ($1.00) |
| `Motocicleta` | `PEAJE_MOTO` ($0.50), o `PEAJE_ALTA_CILINDRADA` ($0.75) si es de alta cilindrada |
| otro `Vehiculo` | `PEAJE_OTRO_VEHICULO` ($2.00) |
| `null` | 0 |

## Parte C ★★★: composición y herencia (`Alquiler`)

Un alquiler **tiene un** vehículo (un `Vehiculo`, que puede ser cualquier subclase) y cobra según su tipo real.

| Atributo privado | Tipo | Regla |
|---|---|---|
| `vehiculo` | `Vehiculo` | el vehículo alquilado (puede ser `null`) |
| `dias` | `int` | días de alquiler; si es menor que `DIAS_MINIMOS` (1), se guarda 1 |

| Método | Devuelve | Ejemplo |
|---|---|---|
| `Alquiler(vehiculo, dias)` | (constructor) | `new Alquiler(auto, 3)` |
| `getVehiculo()`, `getDias()` | el atributo (el mismo objeto `Vehiculo` que recibió) | `auto`, `3` |
| `calcularTarifaDiaria()` | la tarifa por día según el tipo real (tabla de abajo) | auto → `40.00` |
| `calcularCosto()` | tarifa por día × días; desde `DIAS_ALQUILER_SEMANAL` (7) días, con `DESCUENTO_SEMANAL` (10 %) de descuento | auto 3 días → `120.00`; 7 días → `252.00` |

| Vehículo | Tarifa por día |
|---|---|
| `Auto` | `TARIFA_DIARIA_AUTO` ($40.00) |
| `Motocicleta` | `TARIFA_DIARIA_MOTO` ($25.00), o `TARIFA_DIARIA_ALTA_CILINDRADA` ($35.00) si es de alta cilindrada |
| otro `Vehiculo` | `TARIFA_DIARIA_OTRO` ($50.00) |
| `null` | 0 |

## Pistas

- Usa las constantes que ya están al inicio de cada clase en lugar de escribir los números sueltos.
- Los atributos de `Vehiculo` son `private`: en `Auto` y `Motocicleta` no se ven. Usa `super(...)` en el
  constructor, `super.describir()` en `describir()` y los getters heredados en lo demás.
- En el constructor de una subclase, `super(...)` va primero: reemplaza el `super("", "", 0)` provisional por
  la llamada con los datos reales.
- Downcasting seguro: primero `if (vehiculo instanceof Auto)` y, dentro, `Auto auto = (Auto) vehiculo;`.
- `instanceof` con `null` da `false`: no hace falta otro `if` para eso, salvo para distinguir `null` de
  "otro `Vehiculo`".
- En una cadena de `instanceof`, pregunta primero por las subclases (`Auto`, `Motocicleta`) y al final por el
  resto: todo `Auto` también es un `Vehiculo`.

## Salida esperada de `VehiculosApp`

```text
PBA-1234 Kia (2022), 4 puertas
  Tipo: auto · peaje: $1.00 · puertas: 4
IB-567A Suzuki (2019), 650 cc
  Tipo: moto · peaje: $0.75 · puertas: 0
GTR-0099 Hino (2015)
  Tipo: vehículo · peaje: $2.00 · puertas: 0
Cilindrada de la moto: 650 cc
Alquiler de PBA-1234 por 3 días: $120.00
```

Con la configuración regional en español, los decimales pueden salir con coma ($1,00).

## Entrega

Entrega el proyecto completo, sin la carpeta `target/`, según indique tu docente. Antes de entregar,
comprueba que el proyecto compila y ejecuta `mvn test`.
