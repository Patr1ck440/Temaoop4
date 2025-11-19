<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page session="false"%>
<%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt"
uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h2>Detalii dulap</h2>
	
	<p>  ID: <c:out value="${dulap.id}" />   </p>
	<p>  Culoare: <c:out value="${dulap.culoare}" />   </p>
	<p>  Sertare: <c:out value="${dulap.sertare}" />   </p>


</body>
</html>