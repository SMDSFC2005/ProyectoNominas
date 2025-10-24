<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
 pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Listar Empleados</title>
</head>
<body>
 <h1>Listar Empleados</h1>
 <h2>Para editar un empleado pinche en su DNI</h2>
 <table border="1">
  <tr>
   <th>DNI</th>
   <th>Nombre</th>
   <th>Sexo</th>
   <th>Categoria</th>
   <th>Años</th>
  </tr>
  
  <c:forEach var="empleado" items="${lista}">
   <tr>
    <td>
     <a href="empleados?opcion=editar&dni=<c:out value='${empleado.dni}'/>">
      <c:out value="${empleado.dni}"/>
     </a>
    </td>
    <td><c:out value="${empleado.nombre}"/></td>
    <td><c:out value="${empleado.sexo}"/></td>
    <td><c:out value="${empleado.categoria}"/></td>
    <td><c:out value="${empleado.anyos}"/></td>
   </tr>
  </c:forEach>
 </table>
</body>
</html>
