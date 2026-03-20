<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="com.mycompany.evidenciacrudproyectomedicoweb.modelo.Paciente" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Editar Paciente</title>
        <style>
            body {
                background-color: #0d1117;
                color: #00ff88;
                font-family: Consolas, monospace;
                margin: 0;
                padding: 30px;
            }

            .contenedor {
                width: 500px;
                margin: 40px auto;
                padding: 30px;
                background-color: #111827;
                border: 1px solid #00ff88;
                border-radius: 10px;
                box-shadow: 0 0 20px rgba(0, 255, 136, 0.20);
            }

            h2 {
                text-align: center;
                margin-bottom: 20px;
                text-shadow: 0 0 8px #00ff88;
            }

            label {
                display: block;
                margin-top: 12px;
                margin-bottom: 5px;
            }

            input {
                width: 100%;
                padding: 10px;
                background-color: #0b0f14;
                border: 1px solid #00ff88;
                color: #00ff88;
                border-radius: 5px;
                font-family: Consolas, monospace;
                box-sizing: border-box;
            }

            input:focus {
                outline: none;
                box-shadow: 0 0 8px #00ff88;
            }

            button {
                width: 100%;
                margin-top: 20px;
                padding: 12px;
                background-color: #00ff88;
                color: #0d1117;
                border: none;
                border-radius: 5px;
                font-weight: bold;
                cursor: pointer;
                font-family: Consolas, monospace;
            }

            button:hover {
                background-color: #00cc6a;
            }

            a {
                display: block;
                margin-top: 20px;
                text-align: center;
                color: #66ffcc;
                text-decoration: none;
            }

            a:hover {
                text-shadow: 0 0 8px #66ffcc;
            }

            p {
                text-align: center;
            }
        </style>
    </head>
    <body>
        <div class="contenedor">
            <h2>Editar Paciente</h2>

            <%
                // El servlet buscó el paciente por ID y lo guardó en el request
                Paciente paciente = (Paciente) request.getAttribute("paciente");

                // Validamos que el paciente exista antes de mostrar el formulario
                if (paciente != null) {
            %>

            <form action="PacienteServlet" method="post">

                <%-- 
                    Campo oculto para decirle al servlet que esta vez no va a insertar,
                    sino a actualizar un registro existente 
                --%>
                <input type="hidden" name="accion" value="actualizar">

                <%-- 
                    Campo oculto con el ID del paciente.
                    Es clave para que el UPDATE sepa qué fila modificar 
                --%>
                <input type="hidden" name="idPaciente" value="<%= paciente.getIdPaciente() %>">

                <label>Nombre:</label>
                <input type="text" name="nombre" value="<%= paciente.getNombre() %>" required>

                <label>Correo:</label>
                <input type="email" name="correo" value="<%= paciente.getCorreo() %>" required>

                <label>Fecha de nacimiento:</label>
                <input type="date" name="fechaNacimiento" value="<%= paciente.getFechaNacimiento() %>" required>

                <label>Sexo:</label>
                <input type="text" name="sexo" value="<%= paciente.getSexo() %>" required>

                <label>Etnia:</label>
                <input type="text" name="etnia" value="<%= paciente.getEtnia() %>" required>

                <label>País:</label>
                <input type="text" name="pais" value="<%= paciente.getPais() %>" required>

                <button type="submit">Actualizar paciente</button>
            </form>

            <%
                } else {
            %>

            <p>No se encontró el paciente.</p>

            <%
                }
            %>

            <a href="PacienteServlet?accion=listar">Volver al listado</a>
        </div>
    </body>
</html>