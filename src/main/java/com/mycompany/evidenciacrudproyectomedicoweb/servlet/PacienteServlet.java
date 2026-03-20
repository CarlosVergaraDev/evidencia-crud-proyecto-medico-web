package com.mycompany.evidenciacrudproyectomedicoweb.servlet;

import com.mycompany.evidenciacrudproyectomedicoweb.dao.PacienteDAO;
import com.mycompany.evidenciacrudproyectomedicoweb.modelo.Paciente;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Esta anotación define la URL del servlet.
// Cuando desde el navegador o desde un formulario se llame "PacienteServlet",
// este archivo será el encargado de responder esa petición.
@WebServlet("/PacienteServlet")
public class PacienteServlet extends HttpServlet {

    // Se crea una instancia del DAO para reutilizar los métodos CRUD
    // que permiten insertar, listar, buscar, actualizar y eliminar pacientes.
    private final PacienteDAO dao = new PacienteDAO();

    // doGet se ejecuta cuando la petición llega por método GET.
    // Se usa normalmente para:
    // - listar registros
    // - cargar un formulario de edición
    // - eliminar un registro por enlace
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Configuración UTF-8 para que el servlet maneje correctamente
        // caracteres especiales como tildes, ñ y otros símbolos.
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // Se captura el parámetro "accion" enviado en la URL.
        // Ejemplos:
        // PacienteServlet?accion=listar
        // PacienteServlet?accion=editar&id=1
        // PacienteServlet?accion=eliminar&id=2
        String accion = request.getParameter("accion");

        // Línea de apoyo para ver en consola qué acción llegó al servlet.
        System.out.println("Entró a doGet. Acción: " + accion);

        // Si no llega ninguna acción o la acción es "listar",
        // se consulta la base de datos y se envía la lista a listar.jsp.
        if (accion == null || "listar".equals(accion)) {
            List<Paciente> lista = dao.listar();

            // Se guarda la lista en el request para que el JSP la pueda leer.
            request.setAttribute("listaPacientes", lista);

            // Se reenvía internamente a listar.jsp.
            request.getRequestDispatcher("listar.jsp").forward(request, response);

        // Si la acción es "editar", se obtiene el id enviado por URL,
        // se busca el paciente y se manda a editar.jsp.
        } else if ("editar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Paciente paciente = dao.buscarPorId(id);

            // Se guarda el paciente encontrado en el request
            // para que editar.jsp precargue sus datos en el formulario.
            request.setAttribute("paciente", paciente);
            request.getRequestDispatcher("editar.jsp").forward(request, response);

        // Si la acción es "eliminar", se toma el id de la URL
        // y se elimina el registro correspondiente.
        } else if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.eliminar(id);

            // Después de eliminar, se redirige al listado actualizado.
            response.sendRedirect("PacienteServlet?accion=listar");
        }
    }

    // doPost se ejecuta cuando un formulario envía datos por método POST.
    // Se usa principalmente para:
    // - insertar registros nuevos
    // - actualizar registros existentes
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Configuración UTF-8 para leer correctamente los datos del formulario
        // y responder en el navegador con codificación adecuada.
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // Se captura la acción enviada por el formulario.
        // Ejemplos:
        // <input type="hidden" name="accion" value="insertar">
        // <input type="hidden" name="accion" value="actualizar">
        String accion = request.getParameter("accion");

        // Línea de apoyo para saber en consola qué acción llegó.
        System.out.println("Entró a doPost. Acción: " + accion);

        // Se capturan todos los campos enviados desde el formulario.
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String fecha = request.getParameter("fechaNacimiento");
        String sexo = request.getParameter("sexo");
        String etnia = request.getParameter("etnia");
        String pais = request.getParameter("pais");

        // Estas líneas ayudan a depurar y verificar en consola
        // qué datos está recibiendo el servlet.
        System.out.println("Nombre: " + nombre);
        System.out.println("Correo: " + correo);
        System.out.println("Fecha: " + fecha);
        System.out.println("Sexo: " + sexo);
        System.out.println("Etnia: " + etnia);
        System.out.println("Pais: " + pais);

        // Se convierte la fecha recibida como texto a tipo Date de SQL,
        // para poder guardarla correctamente en la base de datos.
        Date fechaNacimiento = Date.valueOf(fecha);

        // Si la acción es "insertar", se crea un nuevo objeto Paciente
        // y se manda al DAO para guardarlo en MySQL.
        if ("insertar".equals(accion)) {
            Paciente paciente = new Paciente(nombre, correo, fechaNacimiento, sexo, etnia, pais);
            dao.insertar(paciente);

        // Si la acción es "actualizar", se recupera el id oculto del formulario,
        // se arma el objeto Paciente con los nuevos datos
        // y se envía al DAO para ejecutar el UPDATE.
        } else if ("actualizar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("idPaciente"));
            Paciente paciente = new Paciente(nombre, correo, fechaNacimiento, sexo, etnia, pais);
            paciente.setIdPaciente(id);
            dao.actualizar(paciente);
        }

        // Después de insertar o actualizar, se redirige al listado
        // para mostrar los datos actualizados en la tabla.
        response.sendRedirect("PacienteServlet?accion=listar");
    }
}