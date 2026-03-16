<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Mastro Casa - Login</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css">
<link rel="stylesheet" href="<%=request.getContextPath()%>/risorse/css/Layout.css?v=<%=System.currentTimeMillis()%>">
<link rel="stylesheet" href="<%=request.getContextPath()%>/risorse/css/Login.css?v=<%=System.currentTimeMillis()%>">

</head>
<body>
	<div class="bg-mastro">
	
		<div class="login-container">
		
			<div class="login-card">		
		
				<div class="logo-area">
					<h2>MastroCasa</h2>
					<p>Accedi alla tua area personale</p>
				</div>
			
				<form action="login" method="POST">	
						<input id="email" type="email" name="email" placeholder="Email" required class="form-control" autocomplete="off">
						<p class="error-p" id="emailError"></p>
						<input id="pass" type="password" name="password" placeholder="Password" required class="form-control" autocomplete="new-password">
						<p class="error-p" id="passError"></p>
					<button id="submit" type="submit" class="btn-mastro">Accedi</button>	
				</form>
				
				<div class="register-link">
					Non hai un account?
					<a href="<%=request.getContextPath()%>/registrazione">Registrati</a>	
				</div>
			</div>			
		</div>
	</div>

	<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
	<script>
	    const contextPath = "<%= request.getContextPath() %>";
	</script>
	<script src="<%=request.getContextPath()%>/risorse/script/Layout.js?v=<%=System.currentTimeMillis()%>"></script>
	<script>
	       loadNavbar("Login");
	       loadFooter("Login");
    </script>
	<script src="<%=request.getContextPath()%>/risorse/script/Login.js?v=<%=System.currentTimeMillis()%>"></script>


</body>
</html>