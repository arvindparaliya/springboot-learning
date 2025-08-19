<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title> Register </title>

<link rel="stylesheet" href="css/style.css"/>

</head>
<body class="body_bg">
	
 	<h2> Register here </h2> 
	
	<c:if test= "${not empty successMsg}">
		<h3 style="color : green">${successMsg}</h3>
	</c:if>
	
	<c:if test= "${not empty erroMsg}">
		<h3 style="color : red">${errorMsg}</h3>
	</c:if>
	
	
	<form action="regForm" method="post">
		
		Name : <input type="text" name="name"/> <br/> <br/>
		Email : <input type="text" name="email"/> <br/><br/> 
		Password : <input type="password" name="password"/> <br/><br/> 
		City : <input type="text" name= "city"/> <br/><br/> 
		
		<input type="submit" name="Register" /> <br/><br/> 
		
		If Already Registered... <a href="loginPage">Click here</a>
		
	</form>
	
	

	
</body>
</html>