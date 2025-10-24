<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
 pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Editar Empleado</title>
</head>
<body>
 <h1>Editar Empleado</h1>
 <form action="empleados" method="post">
  <c:set var="empleado" value="${empleado}" />
  <input type="hidden" name="opcion" value="editar">
  <input type="hidden" name="dni" value="${empleado.dni}">
  
  <table border="1">
   <tr>
    <td>Nombre:</td>
    <td><input type="text" name="nombre" size="50" value="${empleado.nombre}"></td>
   </tr>
   <tr>
    <td>Sexo (M/F):</td>
    <td><input type="text" name="sexo" size="1" maxlength="1" value="${empleado.sexo}"></td>
   </tr>
   <tr>
    <td>Categoria:</td>
    <td><input type="number" name="categoria" min="1" max="10" value="${empleado.categoria}"></td>
   </tr>
   <tr>
    <td>Años:</td>
    <td><input type="number" name="anyos" min="0" value="${empleado.anyos}"></td>
   </tr>
  </table>
  
  <input type="submit" value="Guardar cambios">
 </form>
</body>
</html>
