<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.mycompany.evidenciacrudproyectomedicoweb.modelo.Paciente" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Lista de Pacientes</title>
        <style>
            body {
                background-color: #0d1117;
                color: #00ff88;
                font-family: Consolas, monospace;
                margin: 0;
                padding: 30px;
            }

            h2 {
                text-align: center;
                text-shadow: 0 0 8px #00ff88;
            }

            a {
                color: #66ffcc;
                text-decoration: none;
                margin-right: 10px;
            }

            a:hover {
                text-shadow: 0 0 8px #66ffcc;
            }

            table {
                width: 100%;
                border-collapse: collapse;
                margin-top: 20px;
                background-color: #111827;
                box-shadow: 0 0 15px rgba(0, 255, 136, 0.15);
            }

            th, td {
                border: 1px solid #00ff88;
                padding: 10px;
                text-align: center;
            }

            th {
                background-color: #0b0f14;
            }

            tr:nth-child(even) {
                background-color: #161b22;
            }

            .top-link {
                display: inline-block;
                margin-bottom: 20px;
            }

            .vacio {
                margin-top: 20px;
                text-align: center;
            }
        </style>
    </head>
    <body>

        <h2>Pacientes Registrados</h2>

        <a class="top-link" href="index.jsp">Nuevo paciente</a>

        <%
            // Recuperamos la lista que el Servlet envió con request.setAttribute("listaPacientes", lista)
            List<Paciente> lista = (List<Paciente>) request.getAttribute("listaPacientes");

            // Si la lista existe y tiene datos, mostramos la tabla
            if (lista != null && !lista.isEmpty()) {
        %>

        <table>
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Correo</th>
                <th>Fecha Nacimiento</th>
                <th>Sexo</th>
                <th>Etnia</th>
                <th>País</th>
                <th>Acciones</th>
            </tr>

            <%
                // Recorremos la lista de pacientes y pintamos una fila por cada uno
                for (Paciente p : lista) {
            %>

            <tr>
                <td><%= p.getIdPaciente() %></td>
                <td><%= p.getNombre() %></td>
                <td><%= p.getCorreo() %></td>
                <td><%= p.getFechaNacimiento() %></td>
                <td><%= p.getSexo() %></td>
                <td><%= p.getEtnia() %></td>
                <td><%= p.getPais() %></td>
                <td>
                    <a href="PacienteServlet?accion=editar&id=<%= p.getIdPaciente() %>">Editar</a>
                    |
                    <a href="PacienteServlet?accion=eliminar&id=<%= p.getIdPaciente() %>"
                       onclick="return confirm('¿Desea eliminar este paciente?');">Eliminar</a>
                </td>
            </tr>

            <%
                }
            %>
        </table>

        <%
            } else {
        %>

        <p class="vacio">No hay pacientes registrados.</p>

        <%
            }
        %>

    </body>
</html>