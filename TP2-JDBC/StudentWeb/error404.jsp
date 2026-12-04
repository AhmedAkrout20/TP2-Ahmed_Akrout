<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html><head><title>404</title></head>
<body>
  <h1>Erreur 404 – Page introuvable</h1>
  <p>La ressource demandée n'existe pas : ${requestScope['javax.servlet.error.request_uri']}</p>
  <p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
</body></html>
