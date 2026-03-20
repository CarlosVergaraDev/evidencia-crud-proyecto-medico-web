<!DOCTYPE html>
<html lang="es">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Registro de Pacientes</title>
        <style>
            body {
                background-color: #0d1117;
                color: #00ff88;
                font-family: Consolas, monospace;
                margin: 0;
                padding: 0;
            }

            .contenedor {
                width: 500px;
                margin: 60px auto;
                padding: 30px;
                background-color: #111827;
                border: 1px solid #00ff88;
                box-shadow: 0 0 20px rgba(0, 255, 136, 0.25);
                border-radius: 10px;
            }

            h1 {
                text-align: center;
                margin-bottom: 25px;
                color: #00ff88;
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

            .terminal-bar {
                background-color: #000;
                padding: 10px;
                border-radius: 8px 8px 0 0;
                margin: -30px -30px 25px -30px;
                border-bottom: 1px solid #00ff88;
            }

            .dots {
                display: flex;
                gap: 8px;
            }

            .dot {
                width: 12px;
                height: 12px;
                border-radius: 50%;
                display: inline-block;
            }

            .red { background-color: #ff5f56; }
            .yellow { background-color: #ffbd2e; }
            .green { background-color: #27c93f; }
        </style>
    </head>
    <body>
        <div class="contenedor">
            <div class="terminal-bar">
                <div class="dots">
                    <span class="dot red"></span>
                    <span class="dot yellow"></span>
                    <span class="dot green"></span>
                </div>
            </div>

            <h1>Registro de Pacientes</h1>

            <form action="PacienteServlet" method="post">
                <input type="hidden" name="accion" value="insertar">

                <label>Nombre:</label>
                <input type="text" name="nombre" required>

                <label>Correo:</label>
                <input type="email" name="correo" required>

                <label>Fecha de nacimiento:</label>
                <input type="date" name="fechaNacimiento" required>

                <label>Sexo:</label>
                <input type="text" name="sexo" required>

                <label>Etnia:</label>
                <input type="text" name="etnia" required>

                <label>País:</label>
                <input type="text" name="pais" required>

                <button type="submit">Guardar paciente</button>
            </form>

            <a href="PacienteServlet?accion=listar">Ver lista de pacientes</a>
        </div>
    </body>
</html>