<%-- Usamos la misma directiva JSTL de tu documento [cite: 9] --%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Resultado de la Suma</title>
</head>
<body>
    <h1>Resultado</h1>
    
    <%-- 
      Usamos <c:out> para mostrar el valor de la variable "resultado"
      que guardamos en el Servlet.
    --%>
    <h3>El resultado de la suma es: 
        <c:out value="${resultado}" />
    </h3>
    
    <br>
    <a href="index.html">Volver a sumar</a>
</body>
</html>