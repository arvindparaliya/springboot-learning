<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title> Login </title>

<link rel="stylesheet" href="css/style.css"/>

</head>
<body class="body_bg">
	
 	<h2> Login here </h2> 
	
	<c:if test= "${not empty successMsg}">
		<h3 style="color : green">${successMsg}</h3>
	</c:if>
	
	<c:if test= "${not empty errorMsg}">
		<h3 style="color : red">${errorMsg}</h3>
	</c:if>
	
	
	<form action="loginForm" method="post">
		
		Email : <input type="text" name="email"/> <br/><br/> 
		Password : <input type="password" name="password"/> <br/><br/> 
		
		<input type="submit" name="Login" /> <br/> <br/>
		
		If Not registered... <a href="regPage">Click Here</a>
		
		
	</form>
	
	

	
</body>
</html>