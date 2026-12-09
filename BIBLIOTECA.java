import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class BIBLIOTECA {

    static final String USUARIO = "admin";
    static final String CONTRASENA = "1234";
    static final int MAX_LIBROS = 100;
    static final int MAX_PRESTAMOS = 500;
    static final int MAX_ESPERA = 3;
    static final int MAX_EJEMPLARES = 20;
    static final int DIAS_PRESTAMO = 14;
    static final double MULTA_DIARIA = 5.00;
    static Scanner sc = new Scanner(System.in);

    static long siguienteFolio = 1000000000;

    static int prestamosSesion = 0;
    static int devolucionesSesion = 0;
    static int multasSesion = 0;
    static double dineroMultasSesion = 0;

    public static void main(String[] args) {
        cargarLibrosEjemplo();

        if (iniciarSesion()) {
            menuPrincipal(); }

        System.out.println("Sistema cerrado.");}
    static boolean iniciarSesion() {
        int intentos = 0;

        while (intentos < 3) {
            System.out.println("INICIO DE SESION ");
            System.out.print("usuario: ");
            String usuario = sc.nextLine();

            System.out.print("Contraseña: ");
            String contrasena = sc.nextLine();

            if (usuario.equals(USUARIO) && contrasena.equals(CONTRASENA)) {
                System.out.println("Acceso permitido Bienvenido.");
                return true;
            } else {
                intentos++;
                System.out.println("Datos incorrectos Intento " + intentos + " de 3.");
            }
        }
        System.out.println("Se alcanzaron 3 intentos incorrectos EL PROGRAMA SE CERRARA");
        return false;
    }

    static void menuPrincipal() {
        int opcion;

        do {
            System.out.println(" BIBLIOTECA ");
            System.out.println("1. Registrar un libro");
            System.out.println("2. Ver catálogo");
            System.out.println("3. Buscar un libro");
            System.out.println("4. Agregar ejemplares");
            System.out.println("5. Dar de baja ejemplares dañados");
            System.out.println("6. Registrar préstamo");
            System.out.println("7. Registrar devolución");
            System.out.println("8. Ver préstamos activos");
            System.out.println("9. Consultar lista de espera");
            System.out.println("10. Cerrar sesión y ver resumen");
            opcion = leerEntero("Selecciona una opción: ");

            switch (opcion) {
                case 1:
                    registrarLibro();
                    break;
                case 2:
                    mostrarCatalogo();
                    break;
                case 3:
                    buscarLibro();
                    break;
                case 4:
                    agregarEjemplares();
                    break;
                case 5:
                    darBajaEjemplares();
                    break;
                case 6:
                    registrarPrestamo();
                    break;
                case 7:
                    registrarDevolucion();
                    break;
                case 8:
                    mostrarPrestamosActivos();
                    break;
                case 9:
                    consultarListaEspera();
                    break;
                case 10:
                    mostrarResumenSesion();
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 10);
    }


    static String[] claves = new String[MAX_LIBROS];
    static String[] titulos = new String[MAX_LIBROS];
    static String[] autores = new String[MAX_LIBROS];
    static int[] ejemplares = new int[MAX_LIBROS];
    static int[] disponibles = new int[MAX_LIBROS];
    static int totalLibros = 0;


    static void cargarLibrosEjemplo() {
        agregarLibroInicial("L001", "El Principito", "Antoine de Saint-ExupEry", 3);
        agregarLibroInicial("L002", "Don Quijote de la Mancha", "Miguel de Cervantes", 2);
        agregarLibroInicial("L003", "Gravity Falls. Diario 3", "Alex Hirsch, Rob Renzetti", 4);
        agregarLibroInicial("L004", "Alicia en el paIs de las maravillas", "Lewis Carroll", 2);
        agregarLibroInicial("L005", "Into the pit (Five Nights at Freddy's: Fazbear Frights #1)", "Scott Cawthon", 3);
    }

    static void agregarLibroInicial(String clave, String titulo, String autor, int cantidad) {
        claves[totalLibros] = clave;
        titulos[totalLibros] = titulo;
        autores[totalLibros] = autor;
        ejemplares[totalLibros] = cantidad;
        disponibles[totalLibros] = cantidad;
        totalLibros++;}

    static void registrarLibro() {
        if (totalLibros == MAX_LIBROS) {
            System.out.println("El catálogo alcanzó su capacidad máxima.");
            return;}

        System.out.println("REGISTRAR LIBR0");
        System.out.print("clave del libro: ");
        String clave = sc.nextLine();

        if (buscarIndicePorClave(clave) != -1) {
            System.out.println("Esa clave ya esta registrada.");
            return;}

        System.out.print("titulo: ");
        String titulo = sc.nextLine();

        System.out.print("autor: ");
        String autor = sc.nextLine();

        if (titulo.isEmpty() || autor.isE
        mpty() || clave.isEmpty()) {
            System.out.println("La clave, el título y el autor son obligatorios.");
            return;  }

        if (buscarIndicePorTituloAutor(titulo, autor) != -1) {
            System.out.println("Ese título y autor ya existen en el catálogo.");
            return; }

        int cantidad = leerEntero("Cantidad de ejemplares (1 a 20): ");

        if (cantidad < 1 || cantidad > MAX_EJEMPLARES) {
            System.out.println("La cantidad debe estar entre 1 y 20.");
            return;}

        claves[totalLibros] = clave;
        titulos[totalLibros] = titulo;
        autores[totalLibros] = autor;
        ejemplares[totalLibros] = cantidad;
        disponibles[totalLibros] = cantidad;
        totalLibros++;

        System.out.println("Libro registrado");
    }

    static void mostrarCatalogo() {
        System.out.println(" CATÁLOGO ");

        if (totalLibros == 0) {
            System.out.println("No hay libros.");
            return;
        }

        for (int i = 0; i < totalLibros; i++) {
            System.out.println("Clave: " + claves[i]);
            System.out.println("Titulo: " + titulos[i]);
            System.out.println("Autor: " + autores[i]);
            System.out.println("Ejemplares: " + ejemplares[i]);
            System.out.println("Disponibles: " + disponibles[i]);
        }
    }

    static void buscarLibro() {
        System.out.println("BUSCAR LIBRO ");
        System.out.print("Escribe la clave o el tItulo: ");
        String dato = sc.nextLine();

        int indice = buscarIndicePorClave(dato);

        if (indice == -1) {
            for (int i = 0; i < totalLibros; i++) {
                if (titulos[i].equalsIgnoreCase(dato)) {
                    indice = i;
                    break;}
            }
        }

        if (indice == -1) {
            System.out.println("No existe el libro");
        } else {
            mostrarDatosLibro(indice);
        }
    }

    static void mostrarDatosLibro(int indice) {
        System.out.println("Clave: " + claves[indice]);
        System.out.println("Título: " + titulos[indice]);
        System.out.println("Autor: " + autores[indice]);
        System.out.println("Ejemplares: " + ejemplares[indice]);
        System.out.println("Disponibles: " + disponibles[indice]);
    }

    static void agregarEjemplares() {
        System.out.println("AGREGAR EJEMPLARES ");
        System.out.print("Clave del libro: ");
        String clave = sc.nextLine();

        int indice = buscarIndicePorClave(clave);

        if (indice == -1) {
            System.out.println("No existe un libro con esa clave.");
            return;}

        int cantidad = leerEntero("¿Cuántos ejemplares deseas agregar?: ");

        if (cantidad <= 0 || ejemplares[indice] + cantidad > MAX_EJEMPLARES) {
            System.out.println("Cantidad no válida. El máximo es 20 ejemplares por título.");
            return; }

        ejemplares[indice] += cantidad;
        disponibles[indice] += cantidad;

        System.out.println("Ejemplares agregados correctamente.");
    }

    static void darBajaEjemplares() {
        System.out.println(" BORRAR DE EJEMPLARES DAÑADOS");
        System.out.print("Clave del libro: ");
        String clave = sc.nextLine();

        int indice = buscarIndicePorClave(clave);

        if (indice == -1) {
            System.out.println("No existe un libro con esa clave.");
            return; }

        System.out.println("Ejemplares disponibles para borrar" + disponibles[indice]);
        int cantidad = leerEntero("¿Cuántos ejemplares dañados retirarás?: ");

        if (cantidad <= 0 || cantidad > disponibles[indice]) {
            System.out.println("No puedes retirar esa cantidad. Solo se pueden dar de baja ejemplares disponibles.");
            return; }

        ejemplares[indice] -= cantidad;
        disponibles[indice] -= cantidad;

        System.out.println("Baja realizada correctamente.");
    }

    static int buscarIndicePorClave(String clave) {
        for (int i = 0; i < totalLibros; i++) {
            if (claves[i].equalsIgnoreCase(clave)) {
                return i;
            }
        }
        return -1;
    }
    static int buscarIndicePorTituloAutor(String titulo, String autor) {
        for (int i = 0; i < totalLibros; i++) {
            if (titulos[i].equalsIgnoreCase(titulo)
                    && autores[i].equalsIgnoreCase(autor)) {
                return i;
            }
        }
        return -1;
    }
    static String[] folios = new String[MAX_PRESTAMOS];
    static String[] lectores = new String[MAX_PRESTAMOS];
    static int[] libroPrestado = new int[MAX_PRESTAMOS];
    static LocalDate[] fechasPrestamo = new LocalDate[MAX_PRESTAMOS];
    static LocalDate[] fechasLimite = new LocalDate[MAX_PRESTAMOS];
    static boolean[] prestamosActivos = new boolean[MAX_PRESTAMOS];
    static int totalPrestamos = 0;
    static void registrarPrestamo() {
        System.out.println("REGISTRAR PRESTAMO");

        System.out.print("Nombre: ");
        String lector = sc.nextLine().trim();

        if (lector.isEmpty()) {
            System.out.println("El nombre es obligatorio.");
            return;}


        System.out.print("Clave:");
        String clave = sc.nextLine();
        int indiceLibro = -1;
        while (indiceLibro== -1){
            indiceLibro= buscarIndicePorClave(clave);
            if (indiceLibro == -1 ){
                System.out.println("el libro no existe");
                System.out.println("ingresa de nuevo la clave ");
                clave = sc.nextLine();
            }
        }
        if (indiceLibro == -1) {
            System.out.println("El libro no existe.");
            return;}

        if (contarPrestamosActivos(lector) >= 3) {
            System.out.println("El lector ya tiene tres préstamos activos.");
            return; }

        if (disponibles[indiceLibro] <= 0) {
            System.out.println("No hay ejemplares.");
            agregarAListaEspera(indiceLibro, lector);
            return; }

        int indicePrestamo = buscarEspacioPrestamo();

        if (indicePrestamo == -1) {
            System.out.println("No hay espacio para registrar más préstamos.");
            return; }

        String folio = generarFolio();

        folios[indicePrestamo] = folio;
        lectores[indicePrestamo] = lector;
        libroPrestado[indicePrestamo] = indiceLibro;
        fechasPrestamo[indicePrestamo] = LocalDate.now();
        fechasLimite[indicePrestamo] = LocalDate.now().plusDays(DIAS_PRESTAMO);
        prestamosActivos[indicePrestamo] = true;

        disponibles[indiceLibro]--;
        totalPrestamos++;
        prestamosSesion++;

        System.out.println("Prestamo registrado correctamente.");
        System.out.println("Folio: " + folio);
        System.out.println("Libro: " + titulos[indiceLibro]);
        System.out.println("Fecha de préstamo: " + fechasPrestamo[indicePrestamo]);
        System.out.println("Fecha límite de devolución: " + fechasLimite[indicePrestamo]);
    }
    static void agregarAListaEspera(int indice, String lector) {
        if (indice < 0 || indice >= totalLibros) {
            System.out.println("El libro seleccionado no es válido.");
            return; }

        if (cantidadEspera[indice] >= MAX_ESPERA) {
            System.out.println("La lista de espera está llena. Solo se permiten 3 personas.");
            return; }

        for (int i = 0; i < cantidadEspera[indice]; i++) {
            if (listaEspera[indice][i].equalsIgnoreCase(lector)) {
                System.out.println("El lector ya está registrado en la lista de espera.");
                return;
            }
        }

        listaEspera[indice][cantidadEspera[indice]] = lector;
        cantidadEspera[indice]++;

        System.out.println("Lector agregado a la lista de espera.");
        System.out.println("Su posición es: " + cantidadEspera[indice]);
    }

    static void quitarPrimeroListaEspera(int indice) {
        if (indice < 0 || indice >= totalLibros || cantidadEspera[indice] == 0) {
            return;
        }

        for (int i = 0; i < cantidadEspera[indice] - 1; i++) {
            listaEspera[indice][i] = listaEspera[indice][i + 1];
        }

        cantidadEspera[indice]--;
        listaEspera[indice][cantidadEspera[indice]] = null;
    }

    static String[][] listaEspera = new String[MAX_LIBROS][MAX_ESPERA];
    static int[] cantidadEspera = new int[MAX_LIBROS];
    static int contarPrestamosActivos(String lector) {
        int total = 0;

        for (int i = 0; i < MAX_PRESTAMOS; i++) {
            if (prestamosActivos[i]
                    && lectores[i] != null
                    && lectores[i].equalsIgnoreCase(lector)) {
                total++; }
        }
        return total;
    }

    static String generarFolio() {
        String folio = String.format("%010d", siguienteFolio);
        siguienteFolio++;
        return folio;
    }

    static int buscarEspacioPrestamo() {
        for (int i = 0; i < MAX_PRESTAMOS; i++) {
            if (folios[i] == null) {
                return i;
            }
        }
        return -1;
    }

    static void registrarDevolucion() {
        System.out.println("REGISTRAR DEVOLUCION ");
        System.out.print("Ingresa el folio del préstamo: ");
        String folio = sc.nextLine();

        int indicePrestamo = -1;

        for (int i = 0; i < totalPrestamos; i++) {
            if (folios[i] != null && folios[i].equals(folio)) {
                indicePrestamo = i;
                break;
            }
        }

        if (indicePrestamo == -1) {
            System.out.println("No se encontró un préstamo con ese folio.");
            return;
        }

        if (!prestamosActivos[indicePrestamo]) {
            System.out.println("Este préstamo ya fue devuelto.");
            return;
        }

        LocalDate fechaDevolucion = LocalDate.now();
        long diasPrestamo = ChronoUnit.DAYS.between(
                fechasPrestamo[indicePrestamo], fechaDevolucion);
        long diasRetraso = ChronoUnit.DAYS.between(
                fechasLimite[indicePrestamo], fechaDevolucion);

        if (diasRetraso < 0) {
            diasRetraso = 0;
        }

        double multa = diasRetraso * MULTA_DIARIA;
        int indiceLibro = libroPrestado[indicePrestamo];

        prestamosActivos[indicePrestamo] = false;
        disponibles[indiceLibro]++;
        devolucionesSesion++;

        if (multa > 0) {
            multasSesion++;
            dineroMultasSesion += multa;}

        System.out.println(" COMPROBANTE DE DEVOLUCIÓN");
        System.out.println("Folio: " + folios[indicePrestamo]);
        System.out.println("Lector: " + lectores[indicePrestamo]);
        System.out.println("Libro: " + titulos[indiceLibro]);
        System.out.println("Fecha de préstamo: " + fechasPrestamo[indicePrestamo]);
        System.out.println("Fecha límite: " + fechasLimite[indicePrestamo]);
        System.out.println("Fecha de devolución: " + fechaDevolucion);
        System.out.println("Días que tuvo el libro: " + diasPrestamo);
        System.out.println("Días de retraso: " + diasRetraso);
        System.out.println("Multa por día: $" + String.format("%.2f", MULTA_DIARIA));
        System.out.println("Total de multa: $" + String.format("%.2f", multa));
        System.out.println("Devolución registrada correctamente.");

        if (cantidadEspera[indiceLibro] > 0) {
            System.out.println("Siguiente persona en la lista de espera: "
                    + listaEspera[indiceLibro][0]);
            System.out.println("La persona debe acudir para registrar su préstamo.");
        }
    }


    static void mostrarPrestamosActivos() {
        boolean encontrado = false;

        System.out.println("PRESTAMOS ACTIVOS ");

        for (int i = 0; i < totalPrestamos; i++) {
            if (prestamosActivos[i]) {
                encontrado = true;
                System.out.println("Folio: " + folios[i]);
                System.out.println("Lector: " + lectores[i]);
                System.out.println("Libro: " + titulos[libroPrestado[i]]);
                System.out.println("Fecha de préstamo: " + fechasPrestamo[i]);
                System.out.println("Fecha límite: " + fechasLimite[i]);
            } }

        if (!encontrado) {
            System.out.println("No hay préstamos activos."); }
    }
    static void consultarListaEspera() {
        System.out.print("Ingresa la clave del libro: ");
        String clave = sc.nextLine().trim();

        int indice = buscarIndicePorClave(clave);

        if (indice == -1) {
            System.out.println("No existe un libro con esa clave.");
            return;}

        System.out.println(" LISTA DE ESPERA ");
        System.out.println("Libro: " + titulos[indice]);

        if (cantidadEspera[indice] == 0) {
            System.out.println("No hay personas en espera para este libro.");
            return; }

        for (int i = 0; i < cantidadEspera[indice]; i++) {
            System.out.println((i + 1) + ". " + listaEspera[indice][i]);}
    }


    static void mostrarResumenSesion() {
        System.out.println(" RESUMEN DE SESIÓN ");
        System.out.println("Préstamos realizados: " + prestamosSesion);
        System.out.println("Devoluciones realizadas: " + devolucionesSesion);
        System.out.println("Multas aplicadas: " + multasSesion);
        System.out.println("Dinero acumulado por multas: $"
                + String.format("%.2f", dineroMultasSesion));
    }

    static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String dato = sc.nextLine().trim();

            try {
                return Integer.parseInt(dato);
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número entero válido.");
            }
        }
    }
}