<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title> Register </title>

<link rel="stylesheet" href="css/style.css"/>
</head>

<body class="body_bg">
	
 	<h4>Register Here</h4>
	
	<c:if test= "${not empty successMsg}">
		<h5 style="color: green">${successMsg}</h5>
	</c:if>
	
	<c:if test= "${not empty errorMsg}">
		<h5 style="color: red">${errorMsg}</h5>
	</c:if>
	
	<form action="regForm" method="post">
		Name : <input type="text" name="name"/> <br/> <br/>
		Email : <input type="text" name="email"/> <br/> <br/>
		Password : <input type="password" name="password"/> <br/> <br/>
		Phone : <input type="text" name="phone"/> <br/> <br/>
		<input type="submit" value="Register" />
	</form>
	<br/> <br/>
	If already registered...
	<a href="loginPage"> <b>Click Here!</b></a>
	
</body>
</html>