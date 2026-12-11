<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <h2>넘어온 data(model)</h2>
    ${ a } <br>
    ${ vo.a } <br> 
    <p> a : ${a} </p>
    <p> b : ${b} </p>
    <hr>
    <p> a : ${vo.a} </p>
    <p> b : ${vo.b} </p>
    <hr>
    <p> a : ${attrName.a} </p>
    <p> b : ${attrName.b} </p>
    <hr>
    <p> a : ${param.a} (request.getParameter("a"))을 줄인것 </p>
    <p> b : ${param.b} </p>
    <hr>
</body>
</html>