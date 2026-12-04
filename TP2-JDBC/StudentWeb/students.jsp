<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html><head><title>Students</title></head>
<body>
  <h1>Student list</h1>

  <h2>Bonus 1 – EL</h2>
  <p>param.name = ${param.name}</p>

  <h2>Bonus 2 – c:if / c:out</h2>
  <c:if test="${empty param.name}">
    <p style="color:red">Aucun paramètre "name" fourni dans l'URL.</p>
  </c:if>
  <c:if test="${not empty param.name}">
    <p>Bonjour <c:out value="${param.name}"/> !</p>
  </c:if>

  <h2>Bonus 3 – c:forEach / c:set</h2>
  <ul>
    <c:forEach var="i" begin="1" end="5"><li>${i}</li></c:forEach>
  </ul>
  <c:set var="module" value="Advanced Web Programming"/>
  <p>Variable module = ${module}</p>

  <p><a href="./">Retour à l'accueil</a></p>
</body></html>
