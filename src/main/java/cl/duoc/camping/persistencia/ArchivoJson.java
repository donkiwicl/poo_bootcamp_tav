package cl.duoc.camping.persistencia;

import cl.duoc.camping.modelo.Cabana;
import cl.duoc.camping.modelo.Cliente;
import cl.duoc.camping.modelo.Reserva;
import cl.duoc.camping.modelo.Sitio;
import cl.duoc.camping.modelo.SitioCarpa;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Lectura y escritura de los datos del camping en archivos JSON.
 *
 * DÍA 12: persistencia en archivos con Gson.
 *  - Un archivo por subclase de Sitio: carpas.json y cabanas.json
 *    (Gson no sabe crear una clase abstracta: necesita saber la clase concreta).
 *  - clientes.json directo.
 *  - reservas.json guarda REFERENCIAS (rut y código), no copias del cliente y del sitio.
 */
public class ArchivoJson {

    private final Path carpeta;
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /** Formato de una reserva en el archivo: solo referencias y fechas como texto. */
    private record ReservaJson(int id, String rut, String codigoSitio,
                               String fechaEntrada, String fechaSalida, int personas) {
    }

    public ArchivoJson(String carpeta) {
        this.carpeta = Path.of(carpeta);
    }

    public boolean existenDatos() {
        return Files.exists(carpeta.resolve("clientes.json"));
    }

    // ==================== GUARDAR ====================

    public void guardar(List<Sitio> sitios, List<Cliente> clientes, List<Reserva> reservas) throws IOException {
        Files.createDirectories(carpeta);

        List<SitioCarpa> carpas = new ArrayList<>();
        List<Cabana> cabanas = new ArrayList<>();
        for (Sitio s : sitios) {
            if (s instanceof SitioCarpa c) {
                carpas.add(c);
            } else if (s instanceof Cabana k) {
                cabanas.add(k);
            }
        }

        List<ReservaJson> reservasJson = new ArrayList<>();
        for (Reserva r : reservas) {
            reservasJson.add(new ReservaJson(r.getId(), r.getCliente().getRut(), r.getSitio().getCodigo(),
                    r.getFechaEntrada().toString(), r.getFechaSalida().toString(), r.getPersonas()));
        }

        escribir("carpas.json", carpas);
        escribir("cabanas.json", cabanas);
        escribir("clientes.json", clientes);
        escribir("reservas.json", reservasJson);
    }

    private void escribir(String archivo, Object datos) throws IOException {
        try (Writer w = Files.newBufferedWriter(carpeta.resolve(archivo), StandardCharsets.UTF_8)) {
            gson.toJson(datos, w);
        }
    }

    // ==================== CARGAR ====================

    public List<Sitio> cargarSitios() throws IOException {
        List<Sitio> sitios = new ArrayList<>();
        sitios.addAll(leer("carpas.json", new TypeToken<List<SitioCarpa>>() { }.getType()));
        sitios.addAll(leer("cabanas.json", new TypeToken<List<Cabana>>() { }.getType()));
        return sitios;
    }

    public List<Cliente> cargarClientes() throws IOException {
        return leer("clientes.json", new TypeToken<List<Cliente>>() { }.getType());
    }

    /** Necesita los sitios y clientes ya cargados para reconstruir las referencias. */
    public List<Reserva> cargarReservas(List<Sitio> sitios, List<Cliente> clientes) throws IOException {
        List<ReservaJson> datos = leer("reservas.json", new TypeToken<List<ReservaJson>>() { }.getType());
        List<Reserva> reservas = new ArrayList<>();
        for (ReservaJson rj : datos) {
            Cliente c = buscarCliente(clientes, rj.rut());
            Sitio s = buscarSitio(sitios, rj.codigoSitio());
            if (c == null || s == null) {
                continue;   // referencia rota: se omite
            }
            reservas.add(new Reserva(rj.id(), c, s,
                    LocalDate.parse(rj.fechaEntrada()), LocalDate.parse(rj.fechaSalida()), rj.personas()));
        }
        return reservas;
    }

    private <T> List<T> leer(String archivo, Type tipo) throws IOException {
        Path ruta = carpeta.resolve(archivo);
        if (!Files.exists(ruta)) {
            return new ArrayList<>();
        }
        try (Reader r = Files.newBufferedReader(ruta, StandardCharsets.UTF_8)) {
            List<T> lista = gson.fromJson(r, tipo);
            return lista != null ? lista : new ArrayList<>();
        }
    }

    private Cliente buscarCliente(List<Cliente> clientes, String rut) {
        for (Cliente c : clientes) {
            if (c.getRut().equals(rut)) {
                return c;
            }
        }
        return null;
    }

    private Sitio buscarSitio(List<Sitio> sitios, String codigo) {
        for (Sitio s : sitios) {
            if (s.getCodigo().equals(codigo)) {
                return s;
            }
        }
        return null;
    }
}
