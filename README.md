# Camping Bosque Nativo · DSY1102 Bootcamp TAV

Caso transversal de **Desarrollo Orientado a Objetos (DSY1102)** en formato bootcamp: 18 clases, cada una equivalente a una semana del semestre regular.

Un solo proyecto acompaña todo el bootcamp: cada clase agrega una pieza y queda guardada en una **rama** (`dia01`, `dia02`, …). La rama `main` siempre tiene la versión más reciente.
Este repositorio es tu fuente de consulta para todo el semestre.

## Cómo usar este repositorio

1. Clónalo una vez:
   ```bash
   git clone https://github.com/donkiwicl/poo_bootcamp_tav.git
   cd poo_bootcamp_tav
   ```
2. Para ver el proyecto tal como quedó al cierre de una clase, cámbiate a la rama de ese día:
   ```bash
   git fetch origin
   git checkout dia03
   ```
   Vuelve a la última versión con `git checkout main`. Para traer las ramas de días nuevos, repite `git fetch origin`.
3. Sin Git: en GitHub abre el selector de ramas (botón que dice `main`), elige el día y descarga con **Code → Download ZIP**.

> Este repositorio es de consulta: no hagas commits en las ramas de los días. Tu código va en tu propio repositorio.
4. Ejecuta el proyecto:
   - Días 1 a 7 (consola): clase `Main` desde el IDE, o `mvn compile exec:java`.
   - Desde el día 7 (JavaFX): `mvn javafx:run`, o la clase `app.Launcher` desde el IDE.

Requisitos: JDK 21, Maven (o el que trae el IDE), IntelliJ IDEA Community o el IDE que uses en clases. JavaFX 21.0.6 se agrega el día 7.

## Material complementario

Presentaciones de cada clase en GitHub Pages: **https://donkiwicl.github.io/poo_bootcamp_tav/**

Cada día tiene presentación (`docs/slides/md/diaNN.md`) y guía (`docs/diaNN.md`). Para repasar, el [mapa del caso](docs/mapa-del-caso.md) indica dónde está cada concepto.

## El caso

El **Camping Bosque Nativo** arrienda sitios para carpa y cabañas durante la temporada de verano y necesita un sistema para administrar sitios, clientes y reservas.

- `Cliente`: rut, nombre, email, teléfono.
- `Sitio` (abstracta) → `SitioCarpa`, `Cabana`.
- Interfaz `ConServicioElectrico`.
- `Reserva`: cliente + sitio + fechas.

## Índice de clases

| Día | Semana equivalente | Tema | Rama | Guía |
|---|---|---|---|---|
| 1 | S1 | Entorno, Git y repaso de sintaxis Java | `dia01` | [docs/dia01.md](docs/dia01.md) |
| 2 | S2 | Clases, objetos y encapsulamiento | `dia02` | [docs/dia02.md](docs/dia02.md) |
| 3 | S3 | Composición, ArrayList y clase gestora | `dia03` | [docs/dia03.md](docs/dia03.md) |
| 4 | S4 | Herencia y clases abstractas | `dia04` | [docs/dia04.md](docs/dia04.md) |
| 5 | S5 | Polimorfismo, interfaces y excepciones | `dia05` | [docs/dia05.md](docs/dia05.md) |
| 6 | S6 | **EP1** + retro | `dia06` | [docs/dia06.md](docs/dia06.md) |
| 7 | S7 | JavaFX: Stage, Scene y FXML | `dia07` | [docs/dia07.md](docs/dia07.md) |
| 8 | S8 | MVC: controlador y validaciones | `dia08` | [docs/dia08.md](docs/dia08.md) |
| 9 | S9 | TableView y ObservableList | `dia09` | [docs/dia09.md](docs/dia09.md) |
| 10 | S10 | Navegación entre vistas | `dia10` | [docs/dia10.md](docs/dia10.md) |
| 11 | S11 | **EP2** + retro | `dia11` | [docs/dia11.md](docs/dia11.md) |
| 12 | S12 | Persistencia JSON · lanzamiento EFT | `dia12` | [docs/dia12.md](docs/dia12.md) |
| 13 | S13 | SQL: MySQL y Oracle | `dia13` | [docs/dia13.md](docs/dia13.md) |
| 14 | S14 | JDBC y patrón DAO | `dia14` | [docs/dia14.md](docs/dia14.md) |
| 15 | S15 | Integración JavaFX + DAO | `dia15` | [docs/dia15.md](docs/dia15.md) |
| 16 | S16 | **EP3** + retro y avance EFT | `dia16` | [docs/dia16.md](docs/dia16.md) |
| 17 | S17 | Repaso y recuperativo | `dia17` | [docs/dia17.md](docs/dia17.md) |
| 18 | S18 | **Defensa EFT** | `dia18` | [docs/dia18.md](docs/dia18.md) |

En días de prueba la rama tiene el mismo código del día anterior; solo cambia la guía, que trae la retro.

## Entregas

Todas las entregas vencen el **sábado de la semana respectiva a las 11:59 AM**.

- Registro del caso EFT: sábado de la semana del día 12.
- Entrega EFT (caso y código): sábado de la semana del día 17.

## Contacto

Profesor Roberto Moreno · rob.morenop@profesor.duoc.cl
