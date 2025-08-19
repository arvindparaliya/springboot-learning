<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title> Login </title>

<link rel="stylesheet" href="css/style.css"/>
</head>

<body class="body_bg">
	
 	<h4>Login Here</h4>
	
	<c:if test= "${not empty errorMsg}">
		<h5 style="color: red">${errorMsg}</h5>
	</c:if>
	
	<form action="loginForm" method="post">
		Email : <input type="text" name="email"/> <br/> <br/>
		Password : <input type="password" name="password"/> <br/> <br/>
		<input type="submit" value="Login" />
	</form>
	<br/> <br/>
	If not registered yet,
	<a href="regPage"> <b>Click Here!</b></a>
	
</body>
</html>