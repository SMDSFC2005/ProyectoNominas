<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
 pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Mostrar Sueldo</title>
</head>
<body>
<h1>Inserta el DNI del empleado para mostrar su sueldo</h1>

<form action="nominas" method="get">
    <input type="hidden" name="opcion" value="buscarSueldo">
    <table border="1">
        <tr>
            <td>DNI:</td>
            <td><input type="text" name="dni" size="9" required></td>
        </tr>
    </table>
    <input type="submit" value="Mostrar sueldo">
</form>



<%
//Controlador para comprobar que se escribe bien el DNI
    Integer sueldo = (Integer) request.getAttribute("sueldo");
    String dniEmpleado = (String) request.getAttribute("dniEmpleado");

    if (sueldo != null) {
        out.println("<h2>Resultado:</h2>");
        if (sueldo != -1) {
            out.println("<p>El sueldo del empleado con DNI " + dniEmpleado + " es: " + sueldo + "</p>");
        } else {
            out.println("<p>No se encontró ningún empleado con DNI " + dniEmpleado + ".</p>");
        }
    }
%>

</body>
</html>
